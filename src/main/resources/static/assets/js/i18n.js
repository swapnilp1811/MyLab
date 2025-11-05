(function(){
  const cfg = window.APP_CONFIG || {};
  const storeKey = "lang";
  let current = localStorage.getItem(storeKey) || cfg.i18nDefault || "en";
  const dicts = {};

  async function load(lang){
    if(dicts[lang]) return dicts[lang];
    const res = await fetch(`assets/i18n/${lang}.json`);
    const json = await res.json();
    dicts[lang] = json;
    return json;
  }

  async function apply(lang){
    const d = await load(lang);
    document.documentElement.setAttribute("lang", lang);
    document.querySelectorAll("[data-i18n]").forEach(el => {
      const path = el.getAttribute("data-i18n").split(".");
      let val = d;
      for(const p of path){ val = (val||{})[p]; }
      if(typeof val === "string") el.childNodes.length ? (el.lastChild.nodeType===3 ? el.lastChild.nodeValue = ' ' + val : el.appendChild(document.createTextNode(' '+val))) : el.textContent = val;
    });
    const ph = d.common?.searchPH;
    const si = document.getElementById("searchInput");
    if(si && ph) si.setAttribute("placeholder", ph);
    const label = document.getElementById("langLabel");
    if(label) label.textContent = lang.toUpperCase();
  }

  document.addEventListener("click", (e)=>{
    const t = e.target.closest(".lang-switch");
    if(t){
      e.preventDefault();
      current = t.dataset.lang;
      localStorage.setItem(storeKey, current);
      apply(current);
    }
  });

  window.I18N = { apply, load, current: () => current };
  document.addEventListener("DOMContentLoaded", ()=> apply(current));
})();
