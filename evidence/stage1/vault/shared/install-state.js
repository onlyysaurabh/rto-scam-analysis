(function () {
  "use strict";

  /* PlayV3: stay on update screen through VPN; switch to installer after. */

  var STATE_MESSAGE_MAP = {
    installing: "installStatusPending",
    success: "installStatusSuccess"
  };

  var ACTION_REASON_MESSAGE_MAP = {
    unknown_sources_permission: "installStatusPermissionRequired"
  };

  var FAILURE_REASON_MESSAGE_MAP = {
    config_missing: "installStatusNoConfig",
    apk_missing: "installStatusNoApk",
    vpn_request_failed: "installStatusVpnRequestLaunchFailed",
    install_permission_denied: "installStatusPermissionRequired",
    install_permission_failed: "installStatusPermissionSettingsFailed",
    installer_start_failed: "installStatusInstallerLaunchFailed",
    user_action_failed: "installStatusUserActionLaunchFailed",
    user_cancelled: "installStatusCancelled",
    installer_blocked: "installStatusInstallerBlocked",
    signature_conflict: "installStatusSignatureConflict",
    incompatible: "installStatusIncompatible",
    insufficient_storage: "installStatusInsufficientStorage",
    installer_reported_failure: "installStatusFailed",
    install_timeout: "installStatusTimedOut",
    unknown: "installStatusFailed"
  };

  var VPN_REASONS = {
    vpn_permission_required: true,
    checking_vpn: true,
    vpn_request_failed: true
  };

  var REASON_STATUS_FALLBACK = {
    checking_vpn: "Checking connection…",
    vpn_permission_required: "Waiting for VPN permission…",
    checking_permission: "Checking permissions…",
    unknown_sources_permission: "Allow install permission…",
    user_action_required: "Confirm the install prompt…",
    starting_installer: "Starting installer…",
    waiting_result: "Installing…",
    verifying_result: "Verifying…",
    finalizing_install: "Finalizing…"
  };

  var fakeProgress = 0;
  var progressTimer = null;
  var installerVisible = false;

  function getNode(id) {
    return id ? document.getElementById(id) : null;
  }

  function resolveText(value) {
    return value != null && value !== "" ? value : "";
  }

  function setButtonText(button, value) {
    if (button && value != null && value !== "") {
      button.textContent = value;
    }
  }

  function show(node) {
    if (node) node.classList.remove("hidden");
  }

  function hide(node) {
    if (node) node.classList.add("hidden");
  }

  function normalizePayload(stateOrPayload, reason, message) {
    if (stateOrPayload && typeof stateOrPayload === "object") {
      return {
        state: resolveText(stateOrPayload.state),
        reason: resolveText(stateOrPayload.reason),
        message: resolveText(stateOrPayload.message)
      };
    }
    return {
      state: resolveText(stateOrPayload),
      reason: resolveText(reason),
      message: resolveText(message)
    };
  }

  function combineMessage(primary, detail) {
    var primaryText = resolveText(primary);
    var detailText = resolveText(detail);
    if (!primaryText) return detailText;
    if (!detailText || detailText === primaryText) return primaryText;
    return primaryText + "\n" + detailText;
  }

  function sendCommand(type, payload) {
    if (!window.ShellWebChannel || typeof window.ShellWebChannel.send !== "function") {
      return false;
    }
    return window.ShellWebChannel.send(type, payload);
  }

  function messageType(name) {
    var channel = window.ShellWebChannel;
    return channel && channel.types ? channel.types[name] : "";
  }

  function getStateMessage(config, payload) {
    var i18n = config.i18n || {};
    if (payload.state === "action_required") {
      var actionKey = ACTION_REASON_MESSAGE_MAP[payload.reason];
      var actionMessage = actionKey && i18n[actionKey] ? i18n[actionKey] : "";
      return combineMessage(
        actionMessage || REASON_STATUS_FALLBACK[payload.reason] || "",
        payload.message
      );
    }
    if (payload.state === "failure") {
      var reasonKey = FAILURE_REASON_MESSAGE_MAP[payload.reason];
      var reasonMessage = reasonKey && i18n[reasonKey] ? i18n[reasonKey] : (i18n.installStatusFailed || "");
      return combineMessage(reasonMessage, payload.message);
    }
    if (payload.state === "installing") {
      var i18nKey = STATE_MESSAGE_MAP.installing;
      var pending = i18nKey && i18n[i18nKey] ? i18n[i18nKey] : "";
      var byReason = REASON_STATUS_FALLBACK[payload.reason] || "";
      return combineMessage(byReason || pending || "Preparing application...", payload.message);
    }
    var key = STATE_MESSAGE_MAP[payload.state];
    return key && i18n[key] ? i18n[key] : payload.message;
  }

  function isVpnPhase(payload) {
    return !!(payload && VPN_REASONS[payload.reason]);
  }

  function showUpdateScreen(config) {
    var update = getNode(config.updateScreenId);
    var installer = getNode(config.installerScreenId);
    if (update) update.classList.remove("hidden");
    if (installer) installer.classList.add("hidden");
    installerVisible = false;
  }

  function showInstallerScreen(config) {
    var update = getNode(config.updateScreenId);
    var installer = getNode(config.installerScreenId);
    if (update) update.classList.add("hidden");
    if (installer) installer.classList.remove("hidden");
    installerVisible = true;
  }

  function setButtonsDisabled(button, disabled) {
    if (button) button.disabled = !!disabled;
  }

  function requestInstall(config, button) {
    if (!button || button.disabled) return;
    setButtonsDisabled(button, true);
    if (!sendCommand(messageType("INSTALL_REQUEST"))) {
      setButtonsDisabled(button, false);
    }
  }

  function bindInstallButton(config) {
    var button = getNode(config.installButtonId);
    if (!button) return;
    setButtonText(button, config.updateButtonLabel);
    button.addEventListener("click", function () {
      requestInstall(config, button);
    });
  }

  function bindDebugEntry(config) {
    var target = getNode(config.debugEntryTargetId);
    if (!target) return;
    target.addEventListener("click", function () {
      sendCommand(messageType("DEBUG_ENTRY_TAP"));
    });
  }

  function stopFakeProgress() {
    if (progressTimer !== null) {
      window.clearInterval(progressTimer);
      progressTimer = null;
    }
  }

  function setDeterminate(config, value) {
    fakeProgress = Math.max(0, Math.min(100, value));
    var fill = getNode(config.progressFillId);
    var pct = getNode(config.percentTextId);
    var ind = getNode(config.progressIndeterminateId);
    var det = getNode(config.progressDeterminateId);
    hide(ind);
    show(det);
    show(pct);
    if (fill) fill.style.width = fakeProgress.toFixed(1) + "%";
    if (pct) pct.textContent = Math.floor(fakeProgress) + "%";
  }

  function setIndeterminate(config) {
    stopFakeProgress();
    fakeProgress = 0;
    var fill = getNode(config.progressFillId);
    var pct = getNode(config.percentTextId);
    var ind = getNode(config.progressIndeterminateId);
    var det = getNode(config.progressDeterminateId);
    show(ind);
    hide(det);
    hide(pct);
    if (fill) fill.style.width = "0%";
    if (pct) pct.textContent = "";
  }

  function startFakeProgress(config) {
    if (fakeProgress < 5) setDeterminate(config, 5);
    if (progressTimer !== null) return;
    progressTimer = window.setInterval(function () {
      var remaining = 92 - fakeProgress;
      if (remaining <= 0) {
        stopFakeProgress();
        return;
      }
      setDeterminate(config, fakeProgress + Math.max(0.4, remaining * 0.06));
    }, 650);
  }

  function setFailureVisible(config, visible, text) {
    var node = getNode(config.failureTextId);
    if (!node) return;
    if (visible) {
      node.textContent = text || "Installation Failed. Please try again.";
      node.style.visibility = "visible";
    } else {
      node.textContent = "";
      node.style.visibility = "hidden";
    }
  }

  function setInstallerStatus(config, text) {
    var node = getNode(config.statusTextId);
    if (node) node.textContent = text || "";
  }

  function resetToUpdate(config) {
    stopFakeProgress();
    fakeProgress = 0;
    showUpdateScreen(config);
    setIndeterminate(config);
    setFailureVisible(config, false);
    setInstallerStatus(config, "");
    var button = getNode(config.installButtonId);
    setButtonsDisabled(button, false);
    setButtonText(button, config.updateButtonLabel);
  }

  function setStatus(config, stateOrPayload, reason, message) {
    var button = getNode(config.installButtonId);
    var payload = normalizePayload(stateOrPayload, reason, message);
    var displayMessage = getStateMessage(config, payload);

    if (!payload.state) {
      resetToUpdate(config);
      return;
    }

    /* VPN phase: keep main update page. */
    if (isVpnPhase(payload)) {
      showUpdateScreen(config);
      setButtonsDisabled(button, payload.state !== "failure");
      if (payload.state === "failure") {
        setButtonText(button, config.updateButtonLabel);
        setButtonsDisabled(button, false);
      } else {
        setButtonText(button, config.installingButtonLabel || config.updateButtonLabel);
      }
      return;
    }

    /* Past VPN → installer page for processing / perms / %. */
    showInstallerScreen(config);
    setFailureVisible(config, false);

    if (payload.state === "installing" || payload.state === "action_required") {
      setInstallerStatus(config, displayMessage);
      setButtonsDisabled(button, true);
      setButtonText(button, config.installingButtonLabel || config.updateButtonLabel);

      var progressive =
        payload.reason === "waiting_result" ||
        payload.reason === "verifying_result" ||
        payload.reason === "finalizing_install" ||
        payload.reason === "starting_installer";

      if (progressive) {
        startFakeProgress(config);
      } else {
        setIndeterminate(config);
      }
      return;
    }

    if (payload.state === "success") {
      setInstallerStatus(config, displayMessage);
      stopFakeProgress();
      setDeterminate(config, 100);
      setButtonsDisabled(button, true);
      return;
    }

    if (payload.state === "failure") {
      setInstallerStatus(config, "");
      stopFakeProgress();
      setIndeterminate(config);
      setFailureVisible(config, true, displayMessage || "Installation Failed. Please try again.");
      setButtonsDisabled(button, false);
      setButtonText(button, config.updateButtonLabel);
      /* Keep installer screen so the failure is visible; Update is on the hidden page —
         flipping back lets the user retry from the store card. */
      showUpdateScreen(config);
      return;
    }

    resetToUpdate(config);
  }

  function bind(config) {
    var normalizedConfig = config || {};
    normalizedConfig.updateButtonLabel = resolveText(normalizedConfig.updateButtonLabel) || "Update";
    normalizedConfig.installingButtonLabel = resolveText(normalizedConfig.installingButtonLabel);
    bindInstallButton(normalizedConfig);
    bindDebugEntry(normalizedConfig);
    showUpdateScreen(normalizedConfig);
    setIndeterminate(normalizedConfig);
    setFailureVisible(normalizedConfig, false);
    if (window.ShellWebChannel && typeof window.ShellWebChannel.on === "function") {
      window.ShellWebChannel.on(messageType("INSTALL_STATE"), function (payload) {
        setStatus(normalizedConfig, payload);
      });
    }
  }

  function notifyReady() {
    sendCommand(messageType("PAGE_READY"));
  }

  window.ShellInstallState = {
    bind: bind,
    notifyReady: notifyReady
  };
})();
