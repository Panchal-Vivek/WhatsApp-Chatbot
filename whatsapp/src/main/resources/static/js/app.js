let currentContact = "Bot";
const API_URL = "/api/v1/webhook";

function selectContact(event, name) {
    currentContact = name;
    document.getElementById("chatTitle").innerText = name;
    document.getElementById("chatBody").innerHTML = "";

    document.querySelectorAll(".chat-item")
        .forEach(el => el.classList.remove("active"));

    event.currentTarget.classList.add("active");
}

/* Get current time */
function getTime() {
    const now = new Date();
    return now.getHours() + ":" + String(now.getMinutes()).padStart(2, '0');
}

function sendMessage() {
    const input = document.getElementById("messageInput");
    const text = input.value.trim();

    if (!text) return;

    // user message with tick
    addMessage(text, "user", true);

    input.value = "";

    // show typing
    document.getElementById("typing").classList.remove("hidden");

    if (currentContact === "Bot") {
        setTimeout(() => {
            fetch(API_URL, {
                method: "POST",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify({ message: text, sender: "Vivek" })
            })
            .then(res => res.json())
            .then(data => {
                document.getElementById("typing").classList.add("hidden");
                addMessage(data.reply, "bot", false);
            });
        }, 800);
    } else {
        setTimeout(() => {
            document.getElementById("typing").classList.add("hidden");
            addMessage("Hey, this is " + currentContact, "bot", false);
        }, 800);
    }
}

function addMessage(text, type, showTick) {
    const chat = document.getElementById("chatBody");

    const msg = document.createElement("div");
    msg.className = "message " + type;

    let content = `<div>${text}</div>
                   <div class="time">${getTime()}`;

    if (type === "user" && showTick) {
        content += `<span class="tick">✔✔</span>`;
    }

    content += `</div>`;

    msg.innerHTML = content;

    chat.appendChild(msg);
    chat.scrollTop = chat.scrollHeight;

    // simulate read receipt
    if (type === "user") {
        setTimeout(() => {
            const tick = msg.querySelector(".tick");
            if (tick) tick.classList.add("read");
        }, 1000);
    }
}