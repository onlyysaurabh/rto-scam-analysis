package p014h;

import android.app.Dialog;
import android.view.View;
import android.widget.LinearLayout;
import net.cobalt.note.app.AudioProvider;
import p018j0.AbstractC0175g;
import p035t.C0375c;

/* JADX INFO: renamed from: h.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0126d implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f258a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f259b;

    public /* synthetic */ ViewOnClickListenerC0126d(int i2, Object obj) {
        this.f258a = i2;
        this.f259b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f258a) {
            case 0:
                Dialog dialog = ((Dialog[]) this.f259b)[0];
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            case 1:
                Dialog dialog2 = ((Dialog[]) this.f259b)[0];
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
            default:
                AudioProvider audioProvider = (AudioProvider) this.f259b;
                LinearLayout linearLayout = audioProvider.f533d;
                if (linearLayout == null) {
                    AbstractC0175g.m139c("errorView");
                    throw null;
                }
                linearLayout.setVisibility(8);
                C0375c c0375c = audioProvider.f531b;
                if (c0375c != null) {
                    c0375c.f794a.reload();
                    return;
                }
                return;
        }
    }
}
