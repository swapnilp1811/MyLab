(function(){
  const { $, toast } = UI;
  $("#patientForm").addEventListener("submit", async (e)=>{
    e.preventDefault();
    const fd = new FormData(e.target);
    const dto = Object.fromEntries(fd.entries());
    const saved = await API.createPatient(dto);
    toast("Patient created");
    location.href = `patient_show.html?id=${saved.id}`;
  });
})();
