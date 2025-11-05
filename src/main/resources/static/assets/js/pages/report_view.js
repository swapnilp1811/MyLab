(async function(){
  const { $, toast } = UI;
  const params = new URLSearchParams(location.search);
  const id = Number(params.get("id") || 9001);

  const report = await API.getReport(id);
  const patient = await API.patientById(report.patientId);

  $("#rpName").textContent = [patient.firstName, patient.lastName||''].join(" ");
  $("#rpCode").textContent = patient.code||'';
  $("#rpNo").textContent = report.code||'';
  $("#rpStatus").textContent = report.status||'DRAFT';
  $("#rpApproved").textContent = UI.fmtDate(report.approvedAt);

  $("#rpRows").innerHTML = (report.results||[]).map(r => `
    <tr><td>${r.parameter}</td>
    <td class="text-end fw-semibold">${r.valueNumeric ?? r.valueText ?? ""}</td>
    <td>${r.units||""}</td>
    <td>${r.ref||""}</td></tr>`).join("");

  // Letterhead + margins with localStorage persistence
  const ls = (k, v) => v===undefined ? localStorage.getItem(k) : localStorage.setItem(k, v);
  const paper = $("#paper"), head = $("#letterhead");
  const padTop = $("#padTop"), padLeft = $("#padLeft"), toggle = $("#toggleLetterhead");

  function applyPads(){
    paper.style.setProperty('--pad-top', padTop.value + 'px');
    paper.style.setProperty('--pad-left', padLeft.value + 'px');
    ls('padTop', padTop.value); ls('padLeft', padLeft.value);
  }
  function applyHead(){
    head.style.display = toggle.checked ? 'block' : 'none';
    ls('showHead', toggle.checked ? '1' : '0');
  }
  padTop.value = ls('padTop') || 32; padLeft.value = ls('padLeft') || 32;
  toggle.checked = (ls('showHead') || '1') === '1';
  applyPads(); applyHead();
  padTop.addEventListener('input', applyPads);
  padLeft.addEventListener('input', applyPads);
  toggle.addEventListener('change', applyHead);

  $("#whatsBtn").addEventListener("click", async ()=>{
    const res = await API.sendWhatsAppReport(id, { patientId: patient.id });
    toast(res.message || "Sent");
  });
})();
