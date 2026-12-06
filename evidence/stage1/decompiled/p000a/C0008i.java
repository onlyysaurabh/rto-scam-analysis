package p000a;

import android.content.Context;
import java.io.File;
import net.cobalt.note.app.CalendarProvider;
import net.cobalt.note.app.SearchMessageUtils;
import net.cobalt.note.app.SimpleAdapter;
import net.cobalt.note.app.UploadModel;
import p002b.C0015e;
import p002b.C0024n;
import p002b.C0028r;
import p003b0.C0038e;
import p014h.C0132j;
import p016i0.InterfaceC0146a;
import p031r.C0298e;
import p033s.C0366b;
import p039v.C0430k;

/* JADX INFO: renamed from: a.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0008i implements InterfaceC0146a {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f33b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34c;

    public /* synthetic */ C0008i(int i2, Object obj) {
        this.f33b = i2;
        this.f34c = obj;
    }

    @Override // p016i0.InterfaceC0146a
    /* JADX INFO: renamed from: b */
    public final Object mo0b() {
        switch (this.f33b) {
            case 0:
                SimpleAdapter simpleAdapter = (SimpleAdapter) this.f34c;
                int i2 = SimpleAdapter.f588b;
                return new C0001b(simpleAdapter);
            case 1:
                ((C0015e) this.f34c).f54i.m153n(C0028r.f93a);
                return C0430k.f892a;
            case 2:
                C0001b c0001bM63y = AbstractC0009j.m63y(((C0024n) this.f34c).f81a);
                Context context = c0001bM63y.f2a;
                context.getClass();
                return new C0015e(context, c0001bM63y.f3b, c0001bM63y.f4c, c0001bM63y.f5d, c0001bM63y.f9h, c0001bM63y.f10i, c0001bM63y.f11j, c0001bM63y.f12k, c0001bM63y.f13l, c0001bM63y.f7f);
            case 3:
                CalendarProvider calendarProvider = (CalendarProvider) this.f34c;
                int i3 = CalendarProvider.f535u;
                return new C0132j(new File(calendarProvider.getCacheDir(), "debug-install"));
            case 4:
                C0298e c0298e = ((SearchMessageUtils) this.f34c).f566h;
                if (c0298e != null) {
                    return c0298e.f674a;
                }
                return null;
            case 5:
                UploadModel uploadModel = (UploadModel) this.f34c;
                UploadModel uploadModel2 = UploadModel.f596f;
                return new C0366b(uploadModel);
            default:
                return (String) ((C0038e) this.f34c).f104c;
        }
    }
}
