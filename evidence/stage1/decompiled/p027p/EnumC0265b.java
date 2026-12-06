package p027p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0265b {
    private static final /* synthetic */ EnumC0265b[] $VALUES;

    /* JADX INFO: renamed from: b */
    public static final EnumC0265b f614b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0265b f615c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0265b f616d;

    static {
        EnumC0265b enumC0265b = new EnumC0265b("SENT", 0);
        f614b = enumC0265b;
        EnumC0265b enumC0265b2 = new EnumC0265b("RETRYABLE", 1);
        f615c = enumC0265b2;
        EnumC0265b enumC0265b3 = new EnumC0265b("PERMANENT", 2);
        f616d = enumC0265b3;
        $VALUES = new EnumC0265b[]{enumC0265b, enumC0265b2, enumC0265b3};
    }

    public static EnumC0265b valueOf(String str) {
        return (EnumC0265b) Enum.valueOf(EnumC0265b.class, str);
    }

    public static EnumC0265b[] values() {
        return (EnumC0265b[]) $VALUES.clone();
    }
}
