
const balanceDisplay = document.getElementById("balance");
const message = document.getElementById("message");
const historyList = document.getElementById("history");

// Display account balance
async function loadBalance() {
    try {
        const response = await fetch("/api/atm/balance");
        const data = await response.json();

        balanceDisplay.textContent = "₹" + data.balance;
    } catch (error) {
        message.textContent = "Unable to load balance!";
    }
}

// Transaction history
async function showHistory() {
    try {
        const response = await fetch("/api/atm/history");
        const data = await response.json();

        historyList.innerHTML = "";

        if (data.length === 0) {
            message.textContent = "No transactions yet.";
            return;
        }

        message.textContent = "Your transaction history:";

        data.forEach(transaction => {
            const li = document.createElement("li");
            li.textContent = transaction;
            historyList.appendChild(li);
        });

    } catch (error) {
        message.textContent = "Unable to load history!";
    }
}

// Withdraw money
async function withdrawMoney() {

    const amount = Number(prompt("Enter withdrawal amount:"));

    if (!Number.isFinite(amount) || amount <= 0) {
        message.textContent = "Enter a valid amount!";
        return;
    }

    try {
        const response = await fetch("/api/atm/withdraw", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ amount: amount })
        });

        const data = await response.json();

        message.textContent = data.message;
        historyList.innerHTML = "";

        loadBalance();

    } catch (error) {
        message.textContent = "Withdrawal failed!";
    }
}

// Deposit money
async function depositMoney() {

    const amount = Number(prompt("Enter deposit amount:"));

    if (!Number.isFinite(amount) || amount <= 0) {
        message.textContent = "Enter a valid amount!";
        return;
    }

    try {
        const response = await fetch("/api/atm/deposit", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ amount: amount })
        });

        const data = await response.json();

        message.textContent = data.message;
        historyList.innerHTML = "";

        loadBalance();

    } catch (error) {
        message.textContent = "Deposit failed!";
    }
}

// Transfer money
async function transferMoney() {

    const account = prompt("Enter receiver account number:");
    if (!account) return;

    const amount = Number(prompt("Enter transfer amount:"));

    if (!Number.isFinite(amount) || amount <= 0) {
        message.textContent = "Enter a valid amount!";
        return;
    }

    try {
        const response = await fetch("/api/atm/transfer", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                account: account,
                amount: amount
            })
        });

        const data = await response.json();

        message.textContent = data.message;
        historyList.innerHTML = "";

        loadBalance();

    } catch (error) {
        message.textContent = "Transfer failed!";
    }
}

// Quit ATM
async function quitATM() {

    const confirmQuit = confirm("Are you sure you want to quit?");

    if (!confirmQuit) return;

    try {
        const response = await fetch("/api/atm/quit", {
            method: "POST"
        });

        const data = await response.json();

        message.textContent = data.message;

        document.querySelectorAll(".menu button").forEach(button => {
            button.disabled = true;
        });

    } catch (error) {
        message.textContent = "Unable to quit ATM!";
    }
}

// Load balance when page opens
loadBalance();
