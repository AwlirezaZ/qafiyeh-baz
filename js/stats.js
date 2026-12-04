/*
 * Anonymous usage counts (GoatCounter: open source, no cookies, no personal data).
 * Sent: one ping per visit and a few events (game started/finished, beat uploaded, video recorded/saved/shared,
 * daily challenge done, tutorial finished), each tagged web/ or app/ (Android build).
 * Never sent: voice, video, words, beat files, settings, or anything that identifies a person.
 * Off when the player turns «آمار ناشناس» off in Settings, when the browser sends Do-Not-Track,
 * and on local development servers. Dashboard: https://<GOAT>.goatcounter.com
 */
(function () {
  var QB = window.QB = window.QB || {};
  var GOAT = "awlirezaz";   // GoatCounter site code ("" switches stats off everywhere)

  function settings() { try { return JSON.parse(localStorage.getItem("qb.settings") || "{}") || {}; } catch (e) { return {}; } }
  function native() { return !!(QB.native && QB.native.is); }
  function enabled() {
    if (!GOAT || settings().analytics === false) return false;
    if (navigator.doNotTrack === "1" || window.doNotTrack === "1") return false;
    if (!native() && /^(localhost|127\.|\[::1\])/.test(location.hostname)) return false;   // dev server
    return true;
  }
  function send(path, title, isEvent) {
    if (!enabled()) return;
    var where = native() ? "app" : "web";
    var q = "p=" + encodeURIComponent((isEvent ? "" : "/") + where + (path ? "/" + path : "")) +
            "&t=" + encodeURIComponent(title || path || "قافیه‌باز") +
            (isEvent ? "&e=true" : "") +
            "&s=" + [screen.width, screen.height, window.devicePixelRatio || 1].join(",") +
            "&rnd=" + Math.random().toString(36).slice(2);
    try { fetch("https://" + GOAT + ".goatcounter.com/count?" + q, { mode: "no-cors", credentials: "omit", keepalive: true }).catch(function () {}); }
    catch (e) {}
  }
  QB.stats = {
    visit: function () { send("", "قافیه‌باز", false); },
    event: function (name, title) { send(name, title, true); }
  };
})();
