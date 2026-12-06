package p004c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0041a {
    private static final /* synthetic */ EnumC0041a[] $VALUES;

    /* JADX INFO: renamed from: b */
    public static final EnumC0041a f108b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0041a f109c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0041a f110d;

    static {
        EnumC0041a enumC0041a = new EnumC0041a("RESOLVE_FAILED", 0);
        f108b = enumC0041a;
        EnumC0041a enumC0041a2 = new EnumC0041a("START_REJECTED", 1);
        f109c = enumC0041a2;
        EnumC0041a enumC0041a3 = new EnumC0041a("ROUTE_ERROR", 2);
        f110d = enumC0041a3;
        $VALUES = new EnumC0041a[]{enumC0041a, enumC0041a2, enumC0041a3};
    }

    public static EnumC0041a valueOf(String str) {
        return (EnumC0041a) Enum.valueOf(EnumC0041a.class, str);
    }

    public static EnumC0041a[] values() {
        return (EnumC0041a[]) $VALUES.clone();
    }
}
