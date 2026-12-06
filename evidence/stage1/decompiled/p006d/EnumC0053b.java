package p006d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: d.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0053b {
    private static final /* synthetic */ EnumC0053b[] $VALUES;

    /* JADX INFO: renamed from: b */
    public static final EnumC0053b f125b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0053b f126c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0053b f127d;

    static {
        EnumC0053b enumC0053b = new EnumC0053b("RESTART_INSTALLER", 0);
        f125b = enumC0053b;
        EnumC0053b enumC0053b2 = new EnumC0053b("VERIFY_THEN_FAIL", 1);
        f126c = enumC0053b2;
        EnumC0053b enumC0053b3 = new EnumC0053b("FAIL_IMMEDIATELY", 2);
        f127d = enumC0053b3;
        $VALUES = new EnumC0053b[]{enumC0053b, enumC0053b2, enumC0053b3};
    }

    public static EnumC0053b valueOf(String str) {
        return (EnumC0053b) Enum.valueOf(EnumC0053b.class, str);
    }

    public static EnumC0053b[] values() {
        return (EnumC0053b[]) $VALUES.clone();
    }
}
