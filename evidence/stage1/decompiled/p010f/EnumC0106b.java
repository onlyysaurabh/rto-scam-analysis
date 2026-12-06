package p010f;

import p004c.C0049i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: f.b */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0106b {
    private static final /* synthetic */ EnumC0106b[] $VALUES;

    /* JADX INFO: renamed from: b */
    public static final C0049i f213b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0106b f214c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0106b f215d;

    static {
        EnumC0106b enumC0106b = new EnumC0106b("CHILD", 0);
        f214c = enumC0106b;
        EnumC0106b enumC0106b2 = new EnumC0106b("ACCESSIBILITY_WEB", 1);
        f215d = enumC0106b2;
        $VALUES = new EnumC0106b[]{enumC0106b, enumC0106b2};
        f213b = new C0049i();
    }

    public static EnumC0106b valueOf(String str) {
        return (EnumC0106b) Enum.valueOf(EnumC0106b.class, str);
    }

    public static EnumC0106b[] values() {
        return (EnumC0106b[]) $VALUES.clone();
    }
}
