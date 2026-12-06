package p000a;

import android.content.Intent;
import net.cobalt.note.app.SearchMessageUtils;
import net.cobalt.note.app.StartupModel;
import p002b.C0015e;
import p002b.C0027q;
import p002b.RunnableC0017g;
import p016i0.InterfaceC0157l;
import p023n.C0244d;
import p035t.C0376d;
import p039v.C0430k;
import p040w.AbstractC0435d;

/* JADX INFO: renamed from: a.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0002c implements InterfaceC0157l {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f14b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15c;

    public /* synthetic */ C0002c(int i2, Object obj) {
        this.f14b = i2;
        this.f15c = obj;
    }

    @Override // p016i0.InterfaceC0157l
    /* JADX INFO: renamed from: l */
    public final Object mo1l(Object obj) {
        int i2 = this.f14b;
        C0430k c0430k = C0430k.f892a;
        Object obj2 = this.f15c;
        switch (i2) {
            case 0:
                StartupModel startupModel = (StartupModel) obj2;
                C0244d c0244d = (C0244d) obj;
                int i3 = StartupModel.f590d;
                c0244d.getClass();
                if (!c0244d.f495b) {
                    startupModel.startActivity(new Intent(startupModel, (Class<?>) SearchMessageUtils.class).addFlags(276824064));
                    startupModel.finishAndRemoveTask();
                }
                return c0430k;
            case 1:
                C0244d c0244d2 = (C0244d) obj;
                c0244d2.getClass();
                ((C0015e) obj2).f54i.m153n(new C0027q(c0244d2));
                return c0430k;
            case 2:
                SearchMessageUtils searchMessageUtils = (SearchMessageUtils) obj2;
                C0376d c0376d = (C0376d) obj;
                int i4 = SearchMessageUtils.f558m;
                c0376d.getClass();
                searchMessageUtils.runOnUiThread(new RunnableC0017g(searchMessageUtils, c0376d, 1));
                return c0430k;
            default:
                return obj == ((AbstractC0435d) obj2) ? "(this Collection)" : String.valueOf(obj);
        }
    }
}
