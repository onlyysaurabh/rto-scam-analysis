package p014h;

import net.cobalt.note.app.SecureRepository;
import org.json.JSONObject;
import p016i0.InterfaceC0157l;
import p023n.C0244d;
import p027p.C0264a;
import p027p.C0268e;
import p039v.C0424e;
import p039v.C0430k;

/* JADX INFO: renamed from: h.s */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0141s implements InterfaceC0157l {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f300b;

    @Override // p016i0.InterfaceC0157l
    /* JADX INFO: renamed from: l */
    public final Object mo1l(Object obj) {
        String string;
        Object c0424e;
        switch (this.f300b) {
            case 0:
                C0264a c0264a = (C0264a) obj;
                int i2 = SecureRepository.f571q;
                c0264a.getClass();
                Integer num = c0264a.f612b;
                return (num == null || (string = num.toString()) == null) ? "地址非法" : string;
            case 1:
                ((C0244d) obj).getClass();
                return C0430k.f892a;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                try {
                    String string2 = jSONObject.getString("eventId");
                    string2.getClass();
                    String string3 = jSONObject.getString("apiUrl");
                    string3.getClass();
                    String string4 = jSONObject.getString("body");
                    string4.getClass();
                    c0424e = new C0268e(string2, string3, string4);
                    break;
                } catch (Throwable th) {
                    c0424e = new C0424e(th);
                }
                if (c0424e instanceof C0424e) {
                    c0424e = null;
                }
                return (C0268e) c0424e;
        }
    }
}
