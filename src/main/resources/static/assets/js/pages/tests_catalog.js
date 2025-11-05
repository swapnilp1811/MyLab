(async function(){
  const { $, $$, toast } = UI;
  function paramRow(data={}){
    const row = document.createElement('div');
    row.className = "parameter-row d-flex flex-wrap align-items-end gap-2";
    row.innerHTML = `
      <div><label class="form-label small mb-1">Name</label><input class="form-control form-control-sm" name="pname" value="${data.name||''}" required></div>
      <div><label class="form-label small mb-1">Units</label>
        <select class="form-select form-select-sm" name="punits">
          <option>MG_DL</option><option>G_DL</option><option>MMOL_L</option>
          <option>IU_L</option><option>U_L</option><option>CELLS_MM3</option>
          <option>PERCENT</option><option>COUNT</option><option>OTHER</option>
        </select>
      </div>
      <div><label class="form-label small mb-1">Ref Min</label><input class="form-control form-control-sm" name="pmin" type="number" step="0.001" value="${data.refMin ?? ''}"></div>
      <div><label class="form-label small mb-1">Ref Max</label><input class="form-control form-control-sm" name="pmax" type="number" step="0.001" value="${data.refMax ?? ''}"></div>
      <button class="btn btn-sm btn-outline-danger ms-auto" type="button"><i class="bi bi-trash"></i></button>`;
    row.querySelector("button").addEventListener("click", ()=> row.remove());
    return row;
  }

  const tests = await API.listTests();
  $("#testsRows").innerHTML = tests.map(t => `<tr><td><code>${t.code}</code></td><td>${t.name}</td><td>${t.type||''}</td><td>${t.tatHours||''}</td><td>₹${t.price||0}</td></tr>`).join("");

  $("#addParam").addEventListener("click", ()=> $("#paramRows").appendChild(paramRow()));
  $("#paramRows").appendChild(paramRow());

  $("#testForm").addEventListener("submit", async (e)=>{
    e.preventDefault();
    const fd = new FormData(e.target);
    const dto = {
      code: fd.get("code"), name: fd.get("name"), type: fd.get("type"),
      tatHours: Number(fd.get("tatHours")||0), price: Number(fd.get("price")||0),
      parameters: [...UI.$$("#paramRows .parameter-row")].map(r => ({
        name: r.querySelector('[name=pname]').value,
        units: r.querySelector('[name=punits]').value,
        refMin: r.querySelector('[name=pmin]').value ? Number(r.querySelector('[name=pmin]').value) : null,
        refMax: r.querySelector('[name=pmax]').value ? Number(r.querySelector('[name=pmax]').value) : null
      }))
    };
    await API.createTest(dto);
    UI.toast("Test saved");
    location.reload();
  });
})();
