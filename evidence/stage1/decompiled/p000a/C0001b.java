package p000a;

import android.content.Context;
import p004c.C0049i;
import p014h.C0125c;
import p023n.C0245e;
import p023n.C0246f;
import p023n.C0248h;
import p023n.C0253m;
import p023n.C0254n;
import p027p.C0269f;
import p031r.C0295b;
import p031r.C0297d;
import p031r.C0299f;
import p040w.C0447p;

/* JADX INFO: renamed from: a.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0001b {

    /* JADX INFO: renamed from: a */
    public final Context f2a;

    /* JADX INFO: renamed from: b */
    public final C0246f f3b;

    /* JADX INFO: renamed from: c */
    public final C0253m f4c;

    /* JADX INFO: renamed from: d */
    public final C0049i f5d;

    /* JADX INFO: renamed from: e */
    public final C0049i f6e;

    /* JADX INFO: renamed from: f */
    public final C0269f f7f;

    /* JADX INFO: renamed from: g */
    public final C0299f f8g;

    /* JADX INFO: renamed from: h */
    public final C0125c f9h;

    /* JADX INFO: renamed from: i */
    public final C0254n f10i;

    /* JADX INFO: renamed from: j */
    public final C0049i f11j;

    /* JADX INFO: renamed from: k */
    public final C0248h f12k;

    /* JADX INFO: renamed from: l */
    public final C0245e f13l;

    public C0001b(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f2a = applicationContext;
        applicationContext.getClass();
        C0246f c0246f = new C0246f(applicationContext, 0);
        this.f3b = c0246f;
        C0253m c0253m = new C0253m();
        c0253m.f514a = C0447p.f903b;
        this.f4c = c0253m;
        this.f5d = new C0049i();
        C0049i c0049i = new C0049i();
        this.f6e = new C0049i();
        C0269f c0269f = new C0269f(applicationContext);
        this.f7f = c0269f;
        this.f8g = new C0299f(applicationContext, new C0295b(new C0295b()), new C0295b(new C0295b()), new C0297d());
        C0125c c0125c = new C0125c(6, new C0000a(this, 0));
        this.f9h = c0125c;
        this.f10i = new C0254n(new C0000a(this, 1));
        this.f11j = new C0049i();
        this.f12k = new C0248h();
        this.f13l = new C0245e(applicationContext, c0246f, c0049i, c0125c, c0269f);
    }
}
