package p010f;

import p004c.C0049i;
import p005c0.C0050a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 f.e[], still in use, count: 1, list:
  (r0v1 f.e[]) from 0x002a: CONSTRUCTOR (r0v1 f.e[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:43) call: c0.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: f.e */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0109e {
    OFF("off"),
    GLOBAL("global"),
    /* JADX INFO: Fake field, exist only in values array */
    BLACKLIST("blacklist");


    /* JADX INFO: renamed from: c */
    public static final C0049i f226c = new C0049i();

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ C0050a f229f;

    /* JADX INFO: renamed from: b */
    public final String f230b;

    static {
        f229f = new C0050a(new EnumC0109e[]{r0, r1, new EnumC0109e("blacklist")});
    }

    public EnumC0109e(String str) {
        super(str, i);
        this.f230b = str;
    }

    public static EnumC0109e valueOf(String str) {
        return (EnumC0109e) Enum.valueOf(EnumC0109e.class, str);
    }

    public static EnumC0109e[] values() {
        return (EnumC0109e[]) $VALUES.clone();
    }
}
