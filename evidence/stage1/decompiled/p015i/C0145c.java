package p015i;

import net.cobalt.note.app.SearchMessageUtils;
import p000a.C0001b;
import p003b0.AbstractC0035b;
import p010f.C0108d;

/* JADX INFO: renamed from: i.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0145c extends AbstractC0035b {

    /* JADX INFO: renamed from: e */
    public C0108d f305e;

    /* JADX INFO: renamed from: f */
    public C0001b f306f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f307g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ SearchMessageUtils f308h;

    /* JADX INFO: renamed from: i */
    public int f309i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0145c(SearchMessageUtils searchMessageUtils, AbstractC0035b abstractC0035b) {
        super(abstractC0035b);
        this.f308h = searchMessageUtils;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final Object mo2c(Object obj) {
        this.f307g = obj;
        this.f309i |= Integer.MIN_VALUE;
        return SearchMessageUtils.m284a(this.f308h, this);
    }
}
