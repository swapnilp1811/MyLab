(async function(){
  const { $, $$, toast } = UI;
  const patients = await API.listPatients();
  const tests = await API.listTests();

  const sel = $("#patientSelect");
  for(const p of patients){
    const opt = document.createElement("option");
    opt.value = p.id; opt.textContent = `${p.code} — ${p.firstName} ${p.lastName||''}`;
    sel.appendChild(opt);
  }
  const pid = Number(new URLSearchParams(location.search).get("patientId"));
  if(pid) sel.value = pid;

  const dl = $("#testList");
  tests.forEach(t => {
    const o = document.createElement("option");
    o.value = `${t.name} (${t.code})`;
    o.dataset.id = t.id;
    dl.appendChild(o);
  });

  const selected = new Map();
  const bag = $("#selectedTests");
  function renderSelected(){
    bag.innerHTML = [...selected.values()].map(t => `
      <div class="border rounded p-2 d-flex align-items-center justify-content-between">
        <div>
          <div class="fw-semibold">${t.name} <span class="text-secondary">(${t.code})</span></div>
          <div class="small text-secondary">TAT: ${t.tatHours} hrs • ₹${t.price}</div>
        </div>
        <button class="btn btn-sm btn-outline-danger" data-id="${t.id}" type="button"><i class="bi bi-x"></i></button>
      </div>`).join("");
    bag.querySelectorAll("button").forEach(btn => btn.addEventListener("click", () => { selected.delete(Number(btn.dataset.id)); renderSelected(); }));
  }

  $("#testTypeahead").addEventListener("keydown", (e)=>{
    if(e.key === "Enter"){
      e.preventDefault();
      const val = e.target.value.trim();
      if(!val) return;
      const m = /\((.*?)\)\s*$/.exec(val);
      let test = null;
      if(m){ test = tests.find(t => t.code.toLowerCase() === m[1].toLowerCase()); }
      else{ test = tests.find(t => t.name.toLowerCase() === val.toLowerCase() || t.code.toLowerCase() === val.toLowerCase()); }
      if(test){ selected.set(test.id, test); renderSelected(); e.target.value=''; } else { toast("Test not found","danger"); }
    }
  });

  $("#orderForm").addEventListener("submit", async (e)=>{
    e.preventDefault();
    if(selected.size===0){ toast(document.querySelector("[data-i18n='order.addOne']")?.textContent || "Add at least one test", "danger"); return; }
    const dto = {
      patientId: Number($("#patientSelect").value),
      orderedAt: new Date().toISOString(),
      items: [...selected.values()].map(t => ({ testId: t.id }))
    };
    await API.createOrder(dto);
    toast("Order created");
    location.href = `patient_show.html?id=${dto.patientId}`;
  });
})();
