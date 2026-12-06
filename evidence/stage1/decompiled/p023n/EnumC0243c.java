package p023n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: n.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0243c {
    private static final /* synthetic */ EnumC0243c[] $VALUES;

    /* JADX INFO: renamed from: b */
    public static final EnumC0243c f491b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0243c f492c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0243c f493d;

    static {
        EnumC0243c enumC0243c = new EnumC0243c("CLAIMED", 0);
        f491b = enumC0243c;
        EnumC0243c enumC0243c2 = new EnumC0243c("ALREADY_ACTIVE", 1);
        f492c = enumC0243c2;
        EnumC0243c enumC0243c3 = new EnumC0243c("REJECTED", 2);
        f493d = enumC0243c3;
        $VALUES = new EnumC0243c[]{enumC0243c, enumC0243c2, enumC0243c3};
    }

    public static EnumC0243c valueOf(String str) {
        return (EnumC0243c) Enum.valueOf(EnumC0243c.class, str);
    }

    public static EnumC0243c[] values() {
        return (EnumC0243c[]) $VALUES.clone();
    }
}
