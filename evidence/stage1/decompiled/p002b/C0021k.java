package p002b;

import android.app.Activity;
import java.io.Serializable;
import p016i0.InterfaceC0161p;
import p018j0.AbstractC0175g;
import p018j0.AbstractC0179k;
import p018j0.C0180l;
import p018j0.InterfaceC0172d;
import p032r0.C0337m;
import p039v.C0430k;

/* JADX INFO: renamed from: b.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0021k implements InterfaceC0161p, InterfaceC0172d, Serializable {

    /* JADX INFO: renamed from: b */
    public final Object f77b;

    public C0021k(Object obj) {
        this.f77b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0021k) && AbstractC0175g.m137a(this.f77b, ((C0021k) obj).f77b) && C0024n.class.equals(C0024n.class);
    }

    @Override // p018j0.InterfaceC0172d
    /* JADX INFO: renamed from: f */
    public final int mo75f() {
        return 2;
    }

    public final int hashCode() {
        Object obj = this.f77b;
        return ((((((((((C0024n.class.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31) - 205839850) * 31) + 1815791100) * 31) + 1237) * 31) + 2) * 31) + 2;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [i0.l, j0.e] */
    @Override // p016i0.InterfaceC0161p
    /* JADX INFO: renamed from: k */
    public final Object mo4k(Object obj, Object obj2) {
        InterfaceC0033w interfaceC0033w = (InterfaceC0033w) obj;
        C0024n c0024n = (C0024n) this.f77b;
        c0024n.getClass();
        Activity activity = c0024n.f81a;
        if (interfaceC0033w instanceof C0032v) {
            activity.startActivityForResult(((C0032v) interfaceC0033w).f97a, 7201);
        } else if (interfaceC0033w instanceof C0030t) {
            activity.startActivityForResult(((C0030t) interfaceC0033w).f95a, 7202);
        } else if (interfaceC0033w instanceof C0031u) {
            activity.startActivityForResult(((C0031u) interfaceC0033w).f96a, 7203);
        } else if (interfaceC0033w instanceof C0029s) {
            activity.startActivityForResult(((C0029s) interfaceC0033w).f94a, 7204);
        } else if (AbstractC0175g.m137a(interfaceC0033w, C0028r.f93a)) {
            c0024n.f83c.mo0b();
        } else {
            if (!(interfaceC0033w instanceof C0027q)) {
                throw new C0337m();
            }
            c0024n.f84d.mo1l(interfaceC0033w);
        }
        return C0430k.f892a;
    }

    public final String toString() {
        AbstractC0179k.f326a.getClass();
        return C0180l.m140a(this);
    }
}
