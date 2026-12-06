package p014h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: h.q */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0139q {
    private static final /* synthetic */ EnumC0139q[] $VALUES;

    /* JADX INFO: renamed from: b */
    public static final EnumC0139q f293b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0139q f294c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0139q f295d;

    /* JADX INFO: renamed from: e */
    public static final EnumC0139q f296e;

    /* JADX INFO: renamed from: f */
    public static final EnumC0139q f297f;

    static {
        EnumC0139q enumC0139q = new EnumC0139q("NEUTRAL", 0);
        f293b = enumC0139q;
        EnumC0139q enumC0139q2 = new EnumC0139q("PROGRESS", 1);
        f294c = enumC0139q2;
        EnumC0139q enumC0139q3 = new EnumC0139q("SUCCESS", 2);
        f295d = enumC0139q3;
        EnumC0139q enumC0139q4 = new EnumC0139q("ERROR", 3);
        f296e = enumC0139q4;
        EnumC0139q enumC0139q5 = new EnumC0139q("WARNING", 4);
        f297f = enumC0139q5;
        $VALUES = new EnumC0139q[]{enumC0139q, enumC0139q2, enumC0139q3, enumC0139q4, enumC0139q5};
    }

    public static EnumC0139q valueOf(String str) {
        return (EnumC0139q) Enum.valueOf(EnumC0139q.class, str);
    }

    public static EnumC0139q[] values() {
        return (EnumC0139q[]) $VALUES.clone();
    }
}
