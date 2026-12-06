package p006d;

import p004c.C0049i;
import p005c0.C0050a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 d.a[], still in use, count: 1, list:
  (r0v1 d.a[]) from 0x0020: CONSTRUCTOR (r0v1 d.a[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: c0.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: d.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0051a {
    OPEN_TARGET("open_target"),
    STAY_ON_PAGE("stay_on_page");


    /* JADX INFO: renamed from: c */
    public static final C0049i f119c = new C0049i();

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ C0050a f122f;

    /* JADX INFO: renamed from: b */
    public final String f123b;

    static {
        f122f = new C0050a(new EnumC0051a[]{r0, r1});
    }

    public EnumC0051a(String str) {
        super(str, i);
        this.f123b = str;
    }

    public static EnumC0051a valueOf(String str) {
        return (EnumC0051a) Enum.valueOf(EnumC0051a.class, str);
    }

    public static EnumC0051a[] values() {
        return (EnumC0051a[]) $VALUES.clone();
    }
}
