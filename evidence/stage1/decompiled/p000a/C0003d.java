package p000a;

import net.cobalt.note.app.StartupModel;
import p003b0.AbstractC0035b;

/* JADX INFO: renamed from: a.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0003d extends AbstractC0035b {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f16e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ StartupModel f17f;

    /* JADX INFO: renamed from: g */
    public int f18g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0003d(StartupModel startupModel, AbstractC0035b abstractC0035b) {
        super(abstractC0035b);
        this.f17f = startupModel;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final Object mo2c(Object obj) {
        this.f16e = obj;
        this.f18g |= Integer.MIN_VALUE;
        return StartupModel.m294a(this.f17f, null, this);
    }
}
