package p000a;

import net.cobalt.note.app.StartupModel;
import p003b0.AbstractC0035b;
import p010f.C0108d;

/* JADX INFO: renamed from: a.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0004e extends AbstractC0035b {

    /* JADX INFO: renamed from: e */
    public C0108d f19e;

    /* JADX INFO: renamed from: f */
    public C0001b f20f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f21g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ StartupModel f22h;

    /* JADX INFO: renamed from: i */
    public int f23i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0004e(StartupModel startupModel, AbstractC0035b abstractC0035b) {
        super(abstractC0035b);
        this.f22h = startupModel;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final Object mo2c(Object obj) {
        this.f21g = obj;
        this.f23i |= Integer.MIN_VALUE;
        int i2 = StartupModel.f590d;
        return this.f22h.m296c(null, this);
    }
}
