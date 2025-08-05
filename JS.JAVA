// app.js
function toggleLike(button) {
  if (button.textContent.includes("❤️")) {
    button.textContent = "💔 Unlike";
  } else {
    button.textContent = "❤️ Like";
  }
}
