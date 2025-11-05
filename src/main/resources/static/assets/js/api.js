(function(){
  const cfg = window.APP_CONFIG || { mock: true };

  const delay = (ms) => new Promise(r => setTimeout(r, ms));

  // ---- Mock DB (for quick demo) ---- //
  const mock = {
    patients: [
      { id:1, code:"P2025-00001", firstName:"Dnyaneshwar", lastName:"Patil", gender:"MALE", phone:"+91 98xxxxxx01", dob:"1985-01-11" },
      { id:2, code:"P2025-00002", firstName:"Isha", lastName:"Kulkarni", gender:"FEMALE", phone:"+91 98xxxxxx02", dob:"2001-09-21" }
    ],
    tests: [
      { id:101, code:"CBC", name:"Complete Blood Count", type:"Pathology", tatHours:6, price:400.00, parameters:[
        { id:1, name:"Hemoglobin", units:"G_DL", refMin:13, refMax:17 },
        { id:2, name:"WBC", units:"CELLS_MM3", refMin:4000, refMax:11000 }
      ]},
      { id:102, code:"FBS", name:"Fasting Blood Sugar", type:"Biochemistry", tatHours:4, price:200.00, parameters:[
        { id:1, name:"Glucose", units:"MG_DL", refMin:70, refMax:100 }
      ]}
    ],
    orders: [
      { id:5001, code:"O2025-00001", patientId:1, orderedAt:"2025-09-14T10:20:00", items:[
        { id:7001, testId:101, status:"COMPLETED", reportId:9001 }
      ]}
    ],
    reports: [
      { id:9001, code:"R2025-00001", patientId:1, status:"APPROVED",
        results:[
          { parameter:"Hemoglobin", units:"G_DL", valueNumeric:14.7, ref:"13 - 17" },
          { parameter:"WBC", units:"CELLS_MM3", valueNumeric:6500, ref:"4000 - 11000" }
        ],
        approvedAt:"2025-09-14T18:12:00"
      }
    ]
  };

  async function safeFetch(path, opts){
    const res = await fetch(cfg.apiBaseUrl + path, { headers:{"Content-Type":"application/json"}, ...opts });
    if(!res.ok) throw new Error(await res.text());
    return res.json();
  }

  async function api(path, opts, fallback){
    if(!cfg.mock){
      try{
        return await safeFetch(path, opts);
      }catch(e){
        console.warn("API error, enable mock if needed:", e);
        throw e;
      }
    }else{
      await delay(200);
      return typeof fallback === "function" ? fallback() : fallback;
    }
  }

  // Patients
  function listPatients(q){
    const ep = cfg.endpoints.patients.list + (q ? `?search=${encodeURIComponent(q)}` : "");
    return api(ep, null, ()=> mock.patients);
  }
  function createPatient(dto){
    return api(cfg.endpoints.patients.create, {method:"POST", body:JSON.stringify(dto)}, ()=> {
      const id = (mock.patients.at(-1)?.id||0)+1;
      const code = "P2025-" + String(10000 + id).slice(1);
      const row = { id, code, ...dto };
      mock.patients.push(row);
      return row;
    });
  }
  function patientById(id){
    return api(cfg.endpoints.patients.show(id), null, ()=> mock.patients.find(p=>p.id==id));
  }
  function ordersForPatient(id){
    return api(cfg.endpoints.patients.orders(id), null, ()=> mock.orders.filter(o=>o.patientId==id));
  }

  // Tests
  function listTests(){ return api(cfg.endpoints.tests.list, null, ()=> mock.tests); }
  function createTest(dto){
    return api(cfg.endpoints.tests.create, {method:"POST", body:JSON.stringify(dto)}, ()=>{
      const id = (mock.tests.at(-1)?.id||100)+1;
      const row = { id, ...dto };
      mock.tests.push(row);
      return row;
    });
  }

  // Orders
  function listOrders(){ return api(cfg.endpoints.orders.list, null, ()=> mock.orders); }
  function createOrder(dto){
    return api(cfg.endpoints.orders.create, {method:"POST", body:JSON.stringify(dto)}, ()=>{
      const id = (mock.orders.at(-1)?.id||5000)+1;
      const code = "O2025-" + String(10000 + id).slice(1);
      const row = { id, code, ...dto };
      mock.orders.push(row);
      return row;
    });
  }
  function updateOrder(id, dto) {
    return api(cfg.endpoints.orders.update(id), {method: "PUT", body:JSON.stringify(dto)}, () => {
        const order = mock.orders.find(o => o.id == id);
        if (order) {
            Object.assign(order, dto);
        }
        return order;
    });
  }
  function deleteOrder(id) {
    return api(cfg.endpoints.orders.delete(id), {method: "DELETE"}, () => {
        const index = mock.orders.findIndex(o => o.id == id);
        if (index > -1) {
            mock.orders.splice(index, 1);
        }
        return { ok: true };
    });
  }

  // Reports
  function getReport(id){ return api(cfg.endpoints.reports.show(id), null, ()=> mock.reports.find(r=>r.id==id)); }
  function sendWhatsAppReport(id, payload){
    return api(cfg.endpoints.reports.whatsapp(id), {method:"POST", body:JSON.stringify(payload)}, ()=> ({ ok:true, message:"Mock: WhatsApp report sent" }));
  }

  window.API = { listPatients, createPatient, patientById, ordersForPatient, listTests, createTest, listOrders, createOrder, updateOrder, deleteOrder, getReport, sendWhatsAppReport };
})();
