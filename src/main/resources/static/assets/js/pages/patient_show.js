(async function(){
  const { $, $$ } = UI;
  const params = new URLSearchParams(location.search);
  const id = Number(params.get("id"));

  async function renderHistory() {
    const orders = await API.ordersForPatient(p.id);
    const tests = await API.listTests();
    const testById = Object.fromEntries(tests.map(t => [t.id, t]));

    const rows = $("#historyRows");
    rows.innerHTML = orders.flatMap(o => (o.items||[]).map(it => {
      const test = testById[it.testId];
      const testName = test ? `${test.name} (${test.code})` : it.testId;
      const repBtn = it.reportId ? `<a class="btn btn-sm btn-outline-success" href="report_view.html?id=${it.reportId}"><i class="bi bi-file-earmark-medical"></i></a>` : '';
      return `<tr>
        <td><code>${o.code||''}</code></td>
        <td>${testName}</td>
        <td><span class="badge bg-light text-dark">${it.status||''}</span></td>
        <td>${UI.fmtDate(o.orderedAt)}</td>
        <td class="text-end d-flex gap-2 justify-content-end">
          ${repBtn}
          <button class="btn btn-sm btn-outline-primary" data-op="edit" data-order-id="${o.id}"><i class="bi bi-pencil"></i></button>
          <button class="btn btn-sm btn-outline-danger" data-op="delete" data-order-id="${o.id}"><i class="bi bi-trash"></i></button>
        </td>
      </tr>`;
    })).join("");
  }

  const p = await API.patientById(id);
  $("#pName").textContent = [p.firstName, p.lastName||''].join(" ");
  $("#pCode").textContent = p.code||'';
  $("#pPhone").textContent = p.phone||'';
  $("#orderBtn").setAttribute("href", `order_create.html?patientId=${p.id}`);

  $("#historyRows").addEventListener("click", async e => {
    const btn = e.target.closest("[data-op]");
    if (!btn) return;

    const op = btn.dataset.op;
    const orderId = Number(btn.dataset.orderId);

    if (op === 'delete') {
      if (confirm("Are you sure you want to delete this order?")) {
        await API.deleteOrder(orderId);
        await renderHistory();
      }
    } else if (op === 'edit') {
      location.href = `order_create.html?orderId=${orderId}`;
    }
  });

  await renderHistory();
})();
