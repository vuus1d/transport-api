const BUS_API = "/buses";
const COMMUTER_API = "/commuters";

let allBuses = [];

/* ---------- PAGE SWITCH ---------- */
function hideAll() {
    document.getElementById("buses").style.display = "none";
    document.getElementById("commuters").style.display = "none";
    document.getElementById("add").style.display = "none";
    document.getElementById("about").style.display = "none";
}

function showBuses() {
    hideAll();
    document.getElementById("buses").style.display = "block";
    loadBuses();
}

function showCommuters() {
    hideAll();
    document.getElementById("commuters").style.display = "block";
    loadCommuters();
}

function showAdd() {
    hideAll();
    document.getElementById("add").style.display = "block";
}

function showAbout() {
    hideAll();
    document.getElementById("about").style.display = "block";
}

/* ---------- BUSES ---------- */
async function loadBuses() {
    const res = await fetch(BUS_API);
    allBuses = await res.json();
    renderBusTable(allBuses);
}

function renderBusTable(data) {
    const table = document.getElementById("busTable");
    table.innerHTML = "";

    data.forEach(bus => {
        table.innerHTML += `
        <tr>
            <td>${bus.routeNumber}</td>
            <td>${bus.capacity}</td>
            <td>
                <button onclick="deleteBus(${bus.routeNumber})">🗑</button>
            </td>
        </tr>`;
    });
}

function filterBuses() {
    const value = document.getElementById("searchInput").value;
    const filtered = allBuses.filter(b =>
        b.routeNumber.toString().includes(value)
    );
    renderBusTable(filtered);
}

async function addBus() {
    const route = document.getElementById("routeInput").value;
    const capacity = document.getElementById("capacityInput").value;

    await fetch(BUS_API, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({routeNumber: route, capacity: capacity})
    });

    loadBuses();
}

async function deleteBus(route) {
    await fetch(`${BUS_API}/${route}`, {method: "DELETE"});
    loadBuses();
}

/* ---------- COMMUTERS ---------- */
async function loadCommuters() {
    const res = await fetch(COMMUTER_API);
    const commuters = await res.json();
    renderCommuterTable(commuters);
}

function renderCommuterTable(data) {
    const table = document.getElementById("commuterTable");
    table.innerHTML = "";

    data.forEach(commuter => {
        const row = table.insertRow();
        row.insertCell().textContent = commuter.id;
        row.insertCell().textContent = commuter.name;
        row.insertCell().textContent = commuter.ticketBalance;
    });
}

/* ---------- INIT ---------- */
showBuses();
