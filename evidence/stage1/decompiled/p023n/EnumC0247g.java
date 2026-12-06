package p023n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: n.g */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0247g {
    private static final /* synthetic */ EnumC0247g[] $VALUES;

    /* JADX INFO: renamed from: b */
    public static final EnumC0247g f502b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0247g f503c;

    static {
        EnumC0247g enumC0247g = new EnumC0247g("PACKAGE_SESSION", 0);
        f502b = enumC0247g;
        EnumC0247g enumC0247g2 = new EnumC0247g("ACTION_VIEW", 1);
        f503c = enumC0247g2;
        $VALUES = new EnumC0247g[]{enumC0247g, enumC0247g2};
    }

    public static EnumC0247g valueOf(String str) {
        return (EnumC0247g) Enum.valueOf(EnumC0247g.class, str);
    }

    public static EnumC0247g[] values() {
        return (EnumC0247g[]) $VALUES.clone();
    }
}
