const target = new Date("2027-02-17T00:00:00+07:00");

const pad = (value, length = 2) => String(Math.max(0, value)).padStart(length, "0");

function updateCountdown() {
  const remaining = Math.max(0, target.getTime() - Date.now());
  const totalSeconds = Math.floor(remaining / 1000);
  const days = Math.floor(totalSeconds / 86400);
  const hours = Math.floor((totalSeconds % 86400) / 3600);
  const minutes = Math.floor((totalSeconds % 3600) / 60);
  const seconds = totalSeconds % 60;

  document.getElementById("days").textContent = pad(days, 3);
  document.getElementById("hours").textContent = pad(hours);
  document.getElementById("minutes").textContent = pad(minutes);
  document.getElementById("seconds").textContent = pad(seconds);
}

updateCountdown();
setInterval(updateCountdown, 1000);

const wishes = [
  "Chúc năm mới vạn sự như ý, gia đình an khang, công việc hanh thông và trọn vẹn yêu thương.",
  "Năm mới an vui, tiền vào như nước, sức khỏe dồi dào và mỗi ngày đều tràn đầy nụ cười.",
  "Chúc một năm mới bình an tới, mọi điều tốt đẹp đang trên đường đến bên gia đình bạn.",
  "Xuân sang phúc lộc đầy nhà, sự nghiệp rộng mở, tình thân bền lâu và niềm vui bừng sáng.",
];

const modal = document.getElementById("wishModal");
const wishText = document.getElementById("wishText");

document.getElementById("wishButton").addEventListener("click", () => {
  modal.classList.add("open");
  wishText.textContent = wishes[Math.floor(Math.random() * wishes.length)];
});
document.getElementById("closeModal").addEventListener("click", () => modal.classList.remove("open"));
document.getElementById("anotherWish").addEventListener("click", () => {
  const current = wishText.textContent;
  const alternatives = wishes.filter((wish) => wish !== current);
  wishText.textContent = alternatives[Math.floor(Math.random() * alternatives.length)];
});
modal.addEventListener("click", (event) => {
  if (event.target === modal) modal.classList.remove("open");
});

function createFirework() {
  const container = document.getElementById("fireworks");
  if (!container) return;
  const x = 8 + Math.random() * 84;
  const y = 12 + Math.random() * 48;
  const colors = ["#c49a55", "#b83a32", "#e5c56f", "#d9b5a1"];
  const color = colors[Math.floor(Math.random() * colors.length)];

  for (let i = 0; i < 18; i++) {
    const angle = (Math.PI * 2 * i) / 18;
    const distance = 35 + Math.random() * 55;
    const particle = document.createElement("span");
    particle.className = "particle";
    particle.style.left = `${x}%`;
    particle.style.top = `${y}%`;
    particle.style.background = color;
    particle.style.setProperty("--x", `${Math.cos(angle) * distance}px`);
    particle.style.setProperty("--y", `${Math.sin(angle) * distance}px`);
    container.appendChild(particle);
    setTimeout(() => particle.remove(), 1900);
  }
}

setInterval(createFirework, 2300);
setTimeout(createFirework, 500);
