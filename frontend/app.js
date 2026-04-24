const API_URL = "http://localhost:8080/api/order";

const stateTitle = document.getElementById("state-title");
const stateDescription = document.getElementById("state-description");
const orderId = document.getElementById("order-id");
const customerName = document.getElementById("customer-name");
const actionsContainer = document.getElementById("actions-container");
const historyList = document.getElementById("history-list");
const reloadBtn = document.getElementById("reload-btn");
const resetBtn = document.getElementById("reset-btn");

const labels = {
    pay: "Pagar",
    prepare: "Preparar",
    ship: "Enviar",
    deliver: "Entregar",
    cancel: "Cancelar"
};

async function loadOrder() {
    try {
        const response = await fetch(API_URL);
        const data = await response.json();
        renderOrder(data);
    } catch (error) {
        renderError("No fue posible conectar con el backend. Asegurate de iniciar Java en el puerto 8080.");
    }
}

async function executeAction(action) {
    try {
        const response = await fetch(`${API_URL}/${action}`, {
            method: "POST"
        });

        const data = await response.json();

        if (!response.ok) {
            renderError(data.error || "Ocurrio un error en la transicion.");
            if (data.order) {
                renderOrder(data.order);
            }
            return;
        }

        renderOrder(data);
    } catch (error) {
        renderError("Error de red al ejecutar la accion " + action + ".");
    }
}

function renderOrder(order) {
    stateTitle.textContent = order.state;
    stateDescription.textContent = order.description;
    orderId.textContent = order.orderId;
    customerName.textContent = order.customerName;

    actionsContainer.innerHTML = "";

    if (!order.availableActions.length) {
        const empty = document.createElement("p");
        empty.textContent = "No hay acciones disponibles para este estado.";
        actionsContainer.appendChild(empty);
    }

    order.availableActions.forEach((action) => {
        const button = document.createElement("button");
        button.className = "action-btn";
        button.textContent = labels[action] || action;
        button.addEventListener("click", () => executeAction(action));
        actionsContainer.appendChild(button);
    });

    historyList.innerHTML = "";
    [...order.history].reverse().forEach((item) => {
        const li = document.createElement("li");
        li.textContent = item;
        historyList.appendChild(li);
    });
}

function renderError(message) {
    stateDescription.textContent = message;
}

reloadBtn.addEventListener("click", loadOrder);
resetBtn.addEventListener("click", () => executeAction("reset"));

loadOrder();
