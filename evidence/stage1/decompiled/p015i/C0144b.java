package p015i;

import net.cobalt.note.app.SearchMessageUtils;
import org.json.JSONException;
import p002b.C0026p;
import p016i0.InterfaceC0146a;
import p018j0.AbstractC0173e;
import p039v.C0430k;

/* JADX INFO: renamed from: i.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0144b extends AbstractC0173e implements InterfaceC0146a {
    @Override // p016i0.InterfaceC0146a
    /* JADX INFO: renamed from: b */
    public final Object mo0b() throws JSONException {
        SearchMessageUtils searchMessageUtils = (SearchMessageUtils) this.f313c;
        int i2 = SearchMessageUtils.f558m;
        searchMessageUtils.getClass();
        searchMessageUtils.m285b(new C0026p("success", "none", "", false));
        return C0430k.f892a;
    }
}
