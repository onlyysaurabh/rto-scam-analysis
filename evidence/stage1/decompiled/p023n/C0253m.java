package p023n;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000a.C0005f;
import p002b.C0011a;
import p002b.C0015e;
import p006d.C0060e0;
import p018j0.AbstractC0175g;
import p032r0.AbstractC0359x;
import p040w.AbstractC0438g;

/* JADX INFO: renamed from: n.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0253m {

    /* JADX INFO: renamed from: a */
    public volatile Map f514a;

    /* JADX INFO: renamed from: a */
    public final boolean m271a(InterfaceC0252l interfaceC0252l) {
        List listM492n0;
        synchronized (this) {
            listM492n0 = AbstractC0438g.m492n0(this.f514a.values());
        }
        Iterator it = listM492n0.iterator();
        while (it.hasNext()) {
            C0015e c0015e = ((C0011a) it.next()).f36a;
            C0060e0 c0060e0M259d = c0015e.f46a.m259d();
            if (c0060e0M259d != null) {
                String strMo270b = interfaceC0252l.mo270b();
                Integer numMo269a = interfaceC0252l.mo269a();
                if (c0060e0M259d.f146b.equals(strMo270b) && AbstractC0175g.m137a(c0060e0M259d.f150f, numMo269a) && (!(interfaceC0252l instanceof C0250j) || c0015e.f57l)) {
                    AbstractC0359x.m405i(c0015e.f52g, new C0005f(c0015e, interfaceC0252l, null, 3), 3);
                    return true;
                }
            }
        }
        return false;
    }
}
