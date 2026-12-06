(function () {
  "use strict";

  var LOCALE = window.ShellI18n.detectLocale();
  var L = window.I18N[LOCALE] || window.I18N.en;
  document.documentElement.setAttribute("lang", window.ShellI18n.getHtmlLang(LOCALE));
  document.documentElement.setAttribute("dir", window.ShellI18n.getDir(LOCALE));
  document.title = L.pageTitle || "Google Play";

  var bootstrap = window.__SHELL_BOOTSTRAP__ || {};
  var app = bootstrap.app || {};
  var meta = bootstrap.store || {};

  function pickText(value, fallback) {
    return window.ShellI18n.resolveText(value, fallback, LOCALE);
  }

  function pickValue(value, fallback) {
    return window.ShellI18n.resolveValue(value, fallback);
  }

  function setText(id, value) {
    var node = document.getElementById(id);
    if (node) node.textContent = value || "";
  }

  function parseRating() {
    var r = parseFloat(meta.rating);
    return Number.isNaN(r) ? 4.7 : Math.min(5, Math.max(0, r));
  }

  function starSvg() {
    var svg = document.createElementNS("http://www.w3.org/2000/svg", "svg");
    svg.setAttribute("viewBox", "0 0 24 24");
    var path = document.createElementNS("http://www.w3.org/2000/svg", "path");
    path.setAttribute(
      "d",
      "M12 17.27L18.18 21l-1.64-7.03L22 9.24l-7.19-.61L12 2 9.19 8.63 2 9.24l5.46 4.73L5.82 21z"
    );
    svg.appendChild(path);
    return svg;
  }

  function bindSummary() {
    setText("updateTitle", L.updateAvailableTitle || "Update Available");
    setText(
      "updateSubtitle",
      L.updateAvailableSubtitle || "To use this app, download the latest version."
    );

    var name = app.name || "App";
    setText("app-name-main", name);
    setText("app-name-installer", name);

    var iconMain = document.getElementById("app-logo-main");
    var iconInst = document.getElementById("app-logo-installer");
    if (app.iconDataUri) {
      if (iconMain) iconMain.setAttribute("src", app.iconDataUri);
      if (iconInst) iconInst.setAttribute("src", app.iconDataUri);
    }

    var ratingLabel = pickText(meta.contentRating, L.contentRating || "Everyone");
    var sizeLabel = pickValue(meta.appSize, pickValue(meta.sizeLabel, ""));
    setText(
      "app-size-main",
      sizeLabel ? ratingLabel + " • " + sizeLabel : ratingLabel
    );
  }

  function bindWhatsNew() {
    setText("whatsNewTitle", pickText(meta.whatsNewTitle, L.whatsNewTitle || "What's new"));
    var dateFallback = L.lastUpdatedFallback || "";
    if (!dateFallback) {
      var months = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"];
      var now = new Date();
      dateFallback = "Last updated " + months[now.getMonth()] + " " + now.getDate() + ", " + now.getFullYear();
    }
    setText("whatsNewDate", pickText(meta.whatsNewDate, dateFallback));
    setText("whatsNewBody", pickText(meta.whatsNewBody, L.whatsNewBodyFallback || ""));
  }

  function bindMoreInfo() {
    var btn = document.getElementById("more-info-btn");
    var section = document.getElementById("more-info-section");
    if (!btn || !section) return;
    setText("more-info-btn", L.moreInfoButton || "More Info");
    btn.addEventListener("click", function () {
      var open = section.style.display === "block";
      section.style.display = open ? "none" : "block";
      btn.textContent = open
        ? (L.moreInfoButton || "More Info")
        : (L.lessInfoButton || "Less Info");
    });
  }

  function bindRatings() {
    var rating = parseRating();
    setText("ratingsTitle", L.ratingsTitle || "Ratings and reviews");
    setText(
      "ratingsSubtitle",
      L.ratingsSubtitle ||
        "Ratings and reviews are verified and are from people who use the same type of device that you use."
    );
    setText("ratingScore", rating.toFixed(1));
    setText("ratingCount", pickValue(meta.ratingCount, "3.12M reviews"));

    var stars = document.getElementById("ratingStars");
    if (stars) {
      stars.innerHTML = "";
      for (var i = 0; i < 5; i++) stars.appendChild(starSvg());
    }

    var dist =
      Array.isArray(meta.ratingDistribution) && meta.ratingDistribution.length === 5
        ? meta.ratingDistribution
        : [85, 20, 8, 4, 10];
    var bars = document.getElementById("ratingBars");
    if (!bars) return;
    bars.innerHTML = "";
    for (var star = 5; star >= 1; star--) {
      var row = document.createElement("div");
      row.className = "bar-row";
      var num = document.createElement("span");
      num.className = "number";
      num.textContent = String(star);
      var wrap = document.createElement("div");
      wrap.className = "progress-bar-wrapper";
      var fill = document.createElement("div");
      fill.className = "progress-bar";
      fill.style.width = Math.max(2, Math.min(100, dist[5 - star] || 1)) + "%";
      wrap.appendChild(fill);
      row.appendChild(num);
      row.appendChild(wrap);
      bars.appendChild(row);
    }
  }

  function bindInstall() {
    window.ShellInstallState.bind({
      i18n: L,
      updateScreenId: "update-screen",
      installerScreenId: "installer-screen",
      installButtonId: "update-btn",
      statusTextId: "install-status",
      failureTextId: "failure-message",
      progressIndeterminateId: "progress-indeterminate",
      progressDeterminateId: "progress-determinate",
      progressFillId: "progress-bar-fill",
      percentTextId: "install-percent",
      debugEntryTargetId: "app-logo-main",
      updateButtonLabel: pickText(meta.updateButtonLabel, L.updateButton || "Update"),
      installingButtonLabel: L.installingButton || "Updating…"
    });
  }

  document.addEventListener("DOMContentLoaded", function () {
    try {
      bindSummary();
      bindWhatsNew();
      bindMoreInfo();
      bindRatings();
      bindInstall();
    } finally {
      window.ShellInstallState.notifyReady();
    }
  });
})();
