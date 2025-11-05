(async function(){
  const { $, $$, fullName } = UI;
  const rows = $("#patientRows");
  const total = $("#totalCount");

  const patients = await API.listPatients();
  function render(list){
    total.textContent = list.length;
    rows.innerHTML = list.map(p => `
      <tr>
        <td><code>${p.code||''}</code></td>
        <td class="fw-semibold">${fullName(p)}</td>
        <td>${p.gender||''}</td>
        <td>${p.phone||''}</td>
        <td>${p.dob||''}</td>
        <td class="text-end"><a class="btn btn-sm btn-outline-primary" href="patient_show.html?id=${p.id}"><i class="bi bi-eye"></i></a></td>
      </tr>`).join("");
  }
  render(patients);

  $("#searchInput").addEventListener("input", (e)=>{
    const q = e.target.value.toLowerCase();
    const filtered = patients.filter(p => 
      (p.code||'').toLowerCase().includes(q) ||
      (p.phone||'').toLowerCase().includes(q) ||
      (p.firstName + ' ' + (p.lastName||'')).toLowerCase().includes(q)
    );
    render(filtered);
  });
})();
