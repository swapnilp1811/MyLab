(function(){
  const $ = (sel, root=document) => root.querySelector(sel);
  const $$ = (sel, root=document) => [...root.querySelectorAll(sel)];
  const fmtDate = (iso) => iso ? new Date(iso).toLocaleString() : "";
  const fullName = (p) => [p.firstName, p.lastName].filter(Boolean).join(" ");

  function toast(msg, type='success'){
    const box = document.createElement('div');
    box.className = `toast-box alert alert-${type} position-fixed top-0 end-0 m-3 shadow`;
    box.innerHTML = `<div class="d-flex align-items-center gap-2"><i class="bi bi-info-circle"></i><div>${msg}</div></div>`;
    document.body.appendChild(box);
    setTimeout(()=> box.remove(), 2200);
  }

  // language switch label update
  document.addEventListener("DOMContentLoaded", ()=> {
    document.querySelectorAll(".lang-switch").forEach(a => {
      a.addEventListener("click", e => {
        const lang = a.dataset.lang;
        const label = $("#langLabel"); if(label) label.textContent = lang.toUpperCase();
      });
    });
  });

  window.UI = { $, $$, fmtDate, fullName, toast };
})();
