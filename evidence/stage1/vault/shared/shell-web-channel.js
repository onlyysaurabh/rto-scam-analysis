(function (global) {
  "use strict";

  var listeners = Object.create(null);
  var TYPES = {
    INSTALL_REQUEST: "install.request",
    DEBUG_ENTRY_TAP: "debug.entry.tap",
    PAGE_READY: "page.ready",
    INSTALL_STATE: "install.state"
  };

  function send(type, payload) {
    if (typeof type !== "string" || !type) return false;
    var bridge = global.ShellNativeBridge;
    if (!bridge || typeof bridge.postMessage !== "function") {
      return false;
    }
    try {
      bridge.postMessage(JSON.stringify({
        type: type,
        payload: payload === undefined ? {} : payload
      }));
      return true;
    } catch (error) {
      warn("发送消息失败", error);
      return false;
    }
  }

  function on(type, handler) {
    if (typeof type !== "string" || !type || typeof handler !== "function") {
      return function () {};
    }
    var handlers = listeners[type] || (listeners[type] = []);
    handlers.push(handler);
    return function () {
      var index = handlers.indexOf(handler);
      if (index >= 0) handlers.splice(index, 1);
    };
  }

  function receive(message) {
    var parsed = message;
    if (typeof message === "string") {
      try {
        parsed = JSON.parse(message);
      } catch (error) {
        warn("解析事件失败", error);
        return;
      }
    }
    if (!parsed || typeof parsed.type !== "string") return;

    var handlers = (listeners[parsed.type] || []).slice();
    var payload = parsed.payload && typeof parsed.payload === "object"
      ? parsed.payload
      : {};
    handlers.forEach(function (handler) {
      try {
        handler(payload);
      } catch (error) {
        warn("处理事件失败", error);
      }
    });
  }

  function warn(message, error) {
    if (global.console && global.console.warn) {
      global.console.warn("[壳通信] " + message, error);
    }
  }

  global.ShellWebChannel = {
    types: TYPES,
    send: send,
    on: on,
    receive: receive
  };
})(window);
