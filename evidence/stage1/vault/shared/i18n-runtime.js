(function (global) {
  "use strict";

  var DEFAULT_LOCALE = "en";
  var HTML_LANG_MAP = {
    zh: "zh-CN",
    "zh-tw": "zh-TW",
    en: "en",
    hi: "hi",
    es: "es",
    "es-mx": "es-MX",
    pt: "pt",
    "pt-br": "pt-BR",
    ar: "ar",
    id: "id",
    ja: "ja",
    my: "my",
    fr: "fr",
    de: "de",
    ko: "ko",
    th: "th",
    vi: "vi",
    tr: "tr",
    ms: "ms",
    ru: "ru",
    it: "it",
    nl: "nl",
    pl: "pl",
    uk: "uk",
    sv: "sv",
    da: "da",
    fi: "fi",
    nb: "nb",
    fil: "fil",
    bn: "bn",
    fa: "fa",
    he: "he"
  };
  var LOCALE_ALIASES = {
    zh: "zh",
    "zh-cn": "zh",
    "zh-sg": "zh",
    "zh-hans": "zh",
    "zh-tw": "zh-tw",
    "zh-hk": "zh-tw",
    "zh-mo": "zh-tw",
    "zh-hant": "zh-tw",
    en: "en",
    hi: "hi",
    es: "es",
    "es-es": "es",
    "es-mx": "es-mx",
    "es-419": "es-mx",
    "es-us": "es-mx",
    pt: "pt",
    "pt-pt": "pt",
    "pt-br": "pt-br",
    ar: "ar",
    id: "id",
    in: "id",
    ja: "ja",
    my: "my",
    "my-mm": "my",
    fr: "fr",
    de: "de",
    ko: "ko",
    th: "th",
    vi: "vi",
    tr: "tr",
    ms: "ms",
    ru: "ru",
    "ru-ru": "ru",
    it: "it",
    "it-it": "it",
    "it-ch": "it",
    nl: "nl",
    "nl-nl": "nl",
    "nl-be": "nl",
    pl: "pl",
    "pl-pl": "pl",
    uk: "uk",
    "uk-ua": "uk",
    sv: "sv",
    "sv-se": "sv",
    da: "da",
    "da-dk": "da",
    fi: "fi",
    "fi-fi": "fi",
    nb: "nb",
    "nb-no": "nb",
    no: "nb",
    nn: "nb",
    "nn-no": "nb",
    fil: "fil",
    "fil-ph": "fil",
    tl: "fil",
    "tl-ph": "fil",
    bn: "bn",
    "bn-bd": "bn",
    "bn-in": "bn",
    fa: "fa",
    "fa-ir": "fa",
    "fa-af": "fa",
    he: "he",
    "he-il": "he",
    iw: "he"
  };

  var RTL_LOCALES = {
    ar: true,
    fa: true,
    he: true
  };

  function addCandidate(candidates, value) {
    if (!value) {
      return;
    }
    if (Array.isArray(value)) {
      value.forEach(function (item) {
        addCandidate(candidates, item);
      });
      return;
    }
    if (typeof value === "string" && value.trim()) {
      candidates.push(value);
    }
  }

  function normalizeLocale(value) {
    if (typeof value !== "string" || !value.trim()) {
      return "";
    }
    var raw = value.toLowerCase().replace(/_/g, "-");
    if (LOCALE_ALIASES[raw]) {
      return LOCALE_ALIASES[raw];
    }
    var parts = raw.split("-");
    var primary = parts[0];
    // 中文靠脚本区分繁简：系统标签可能是"脚本+地区"组合（如 zh-Hant-TW），
    // 必须先按脚本判定，否则会落入主语言 zh，把繁体设备误判为简体
    if (primary === "zh") {
      for (var i = 1; i < parts.length; i++) {
        if (parts[i] === "hant") {
          return "zh-tw";
        }
        if (parts[i] === "hans") {
          return "zh";
        }
      }
    }
    if (LOCALE_ALIASES[primary]) {
      return LOCALE_ALIASES[primary];
    }
    return "";
  }

  function collectLocaleCandidates() {
    var candidates = [];
    var runtime = global.__SHELL_RUNTIME__;
    if (runtime && typeof runtime === "object") {
      addCandidate(candidates, runtime.locale);
      addCandidate(candidates, runtime.locales);
    }
    addCandidate(candidates, global.__SHELL_LOCALE__);

    var nav = global.navigator || {};
    addCandidate(candidates, nav.languages);
    addCandidate(candidates, nav.language);
    addCandidate(candidates, nav.userLanguage);
    addCandidate(candidates, nav.browserLanguage);
    addCandidate(candidates, nav.systemLanguage);
    return candidates;
  }

  function detectLocale() {
    var candidates = collectLocaleCandidates();
    for (var i = 0; i < candidates.length; i++) {
      var locale = normalizeLocale(candidates[i]);
      if (locale) {
        return locale;
      }
    }
    return DEFAULT_LOCALE;
  }

  function getHtmlLang(locale) {
    return HTML_LANG_MAP[normalizeLocale(locale)] || DEFAULT_LOCALE;
  }

  function getDir(locale) {
    return RTL_LOCALES[normalizeLocale(locale)] ? "rtl" : "ltr";
  }

  function readLocalizedMapValue(map, key) {
    var value = map[key];
    return typeof value === "string" && value !== "" ? value : "";
  }

  function resolveLocalizedValue(value, locale) {
    if (typeof value === "string") {
      return value;
    }
    if (!value || typeof value !== "object" || Array.isArray(value)) {
      return "";
    }

    var normalizedLocale = normalizeLocale(locale) || DEFAULT_LOCALE;
    var directKeys = [
      normalizedLocale,
      getHtmlLang(normalizedLocale),
      DEFAULT_LOCALE,
      getHtmlLang(DEFAULT_LOCALE)
    ];
    for (var i = 0; i < directKeys.length; i++) {
      var directValue = readLocalizedMapValue(value, directKeys[i]);
      if (directValue) {
        return directValue;
      }
    }

    for (var key in value) {
      if (Object.prototype.hasOwnProperty.call(value, key)
          && normalizeLocale(key) === normalizedLocale
          && readLocalizedMapValue(value, key)) {
        return value[key];
      }
    }
    return "";
  }

  function resolveText(value, fallback, locale) {
    var localizedValue = resolveLocalizedValue(value, locale);
    return localizedValue || fallback || "";
  }

  function resolveValue(value, fallback) {
    if (value == null || value === "" || typeof value === "object") {
      return fallback;
    }
    return value;
  }

  global.ShellI18n = {
    detectLocale: detectLocale,
    getHtmlLang: getHtmlLang,
    getDir: getDir,
    normalizeLocale: normalizeLocale,
    resolveText: resolveText,
    resolveValue: resolveValue
  };
})(window);
