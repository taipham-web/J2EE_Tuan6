(function () {
  const THEME_KEY = "theme";
  const root = document.documentElement;

  function getStoredTheme() {
    const value = localStorage.getItem(THEME_KEY);
    return value === "dark" || value === "light" ? value : null;
  }

  function getPreferredTheme() {
    return window.matchMedia("(prefers-color-scheme: dark)").matches
      ? "dark"
      : "light";
  }

  function updateToggleButton(theme) {
    const toggleButton = document.getElementById("theme-toggle");
    if (!toggleButton) {
      return;
    }

    const isDark = theme === "dark";
    toggleButton.innerHTML = isDark
      ? '<i class="fas fa-sun"></i>'
      : '<i class="fas fa-moon"></i>';
    toggleButton.classList.toggle("dark-mode", isDark);
    toggleButton.title = isDark
      ? "Chuyển sang chế độ sáng"
      : "Chuyển sang chế độ tối";
    toggleButton.setAttribute("aria-label", toggleButton.title);
  }

  function applyTheme(theme, persist) {
    if (theme === "dark") {
      root.setAttribute("data-theme", "dark");
    } else {
      root.removeAttribute("data-theme");
    }

    updateToggleButton(theme);

    if (persist) {
      localStorage.setItem(THEME_KEY, theme);
    }
  }

  function toggleTheme() {
    const currentTheme =
      root.getAttribute("data-theme") === "dark" ? "dark" : "light";
    const nextTheme = currentTheme === "dark" ? "light" : "dark";
    applyTheme(nextTheme, true);
  }

  function initThemeToggle() {
    const initialTheme = getStoredTheme() || getPreferredTheme();
    applyTheme(initialTheme, false);

    const toggleButton = document.getElementById("theme-toggle");
    if (toggleButton) {
      toggleButton.addEventListener("click", toggleTheme);
    }

    const mediaQuery = window.matchMedia("(prefers-color-scheme: dark)");
    const onThemeChange = function (event) {
      if (!getStoredTheme()) {
        applyTheme(event.matches ? "dark" : "light", false);
      }
    };

    if (typeof mediaQuery.addEventListener === "function") {
      mediaQuery.addEventListener("change", onThemeChange);
    } else if (typeof mediaQuery.addListener === "function") {
      mediaQuery.addListener(onThemeChange);
    }
  }

  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", initThemeToggle);
  } else {
    initThemeToggle();
  }
})();
