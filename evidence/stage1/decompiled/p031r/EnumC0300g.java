package p031r;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: r.g */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0300g {
    private static final /* synthetic */ EnumC0300g[] $VALUES;

    /* JADX INFO: renamed from: b */
    public static final EnumC0300g f689b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0300g f690c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0300g f691d;

    static {
        EnumC0300g enumC0300g = new EnumC0300g("KEY_CONFIG", 0);
        f689b = enumC0300g;
        EnumC0300g enumC0300g2 = new EnumC0300g("DECRYPT", 1);
        f690c = enumC0300g2;
        EnumC0300g enumC0300g3 = new EnumC0300g("PAYLOAD_LAYOUT", 2);
        f691d = enumC0300g3;
        $VALUES = new EnumC0300g[]{enumC0300g, enumC0300g2, enumC0300g3};
    }

    public static EnumC0300g valueOf(String str) {
        return (EnumC0300g) Enum.valueOf(EnumC0300g.class, str);
    }

    public static EnumC0300g[] values() {
        return (EnumC0300g[]) $VALUES.clone();
    }
}
