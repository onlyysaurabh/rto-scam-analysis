package net.cobalt.note.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import java.util.Set;
import p000a.AbstractC0009j;
import p000a.C0001b;
import p006d.C0060e0;
import p018j0.AbstractC0175g;
import p023n.C0245e;
import p023n.C0251k;
import p040w.AbstractC0449r;

/* JADX INFO: loaded from: classes.dex */
public final class MainHandler extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final Set f556a = AbstractC0449r.m500e("android.intent.action.PACKAGE_ADDED", "android.intent.action.PACKAGE_REPLACED");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data;
        String schemeSpecificPart;
        context.getClass();
        String action = intent != null ? intent.getAction() : null;
        Set set = f556a;
        set.getClass();
        if (!set.contains(action) || intent == null || (data = intent.getData()) == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null) {
            return;
        }
        C0001b c0001bM63y = AbstractC0009j.m63y(context);
        C0060e0 c0060e0M259d = c0001bM63y.f3b.m259d();
        if (c0060e0M259d != null && AbstractC0175g.m137a(c0060e0M259d.f147c.f197a, schemeSpecificPart)) {
            if (!c0001bM63y.f4c.m271a(new C0251k(c0060e0M259d.f146b, c0060e0M259d.f150f))) {
                C0245e.m253b(c0001bM63y.f13l, c0060e0M259d, null, 6);
            }
            Log.i("PackageChangeReceiver", "通过包变更广播确认安装完成：".concat(schemeSpecificPart));
        }
    }
}
