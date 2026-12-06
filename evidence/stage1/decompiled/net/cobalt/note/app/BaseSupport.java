package net.cobalt.note.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import p000a.AbstractC0009j;
import p000a.C0001b;
import p004c.LaunchFix;
import p006d.C0060e0;
import p006d.EnumC0058d0;
import p018j0.AbstractC0175g;
import p023n.C0245e;
import p023n.C0246f;
import p023n.C0249i;
import p023n.C0250j;
import p023n.C0251k;
import p023n.C0253m;
import p023n.C0254n;

/* JADX INFO: loaded from: classes.dex */
public final class BaseSupport extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        EnumC0058d0 enumC0058d0;
        context.getClass();
        Intent intent2 = null;
        if (AbstractC0175g.m137a(intent != null ? intent.getAction() : null, "net.cobalt.note.app.install.SESSION_INSTALL_RESULT")) {
            C0001b c0001bM63y = AbstractC0009j.m63y(context);
            C0246f c0246f = c0001bM63y.f3b;
            C0246f c0246f2 = c0001bM63y.f3b;
            C0253m c0253m = c0001bM63y.f4c;
            C0060e0 c0060e0M259d = c0246f.m259d();
            if (c0060e0M259d == null) {
                Log.w("InstallResultReceiver", "收到安装回执但没有待处理任务");
                return;
            }
            String str = c0060e0M259d.f146b;
            Integer num = c0060e0M259d.f150f;
            String stringExtra = intent.getStringExtra("net.cobalt.note.app.install.OPERATION_ID");
            int intExtra = intent.getIntExtra("net.cobalt.note.app.install.SESSION_ID", -1);
            Integer numValueOf = Integer.valueOf(intExtra);
            if (intExtra == -1) {
                numValueOf = null;
            }
            if (!str.equals(stringExtra) || !AbstractC0175g.m137a(num, numValueOf)) {
                Log.w("InstallResultReceiver", "忽略不匹配的安装回执：operation=" + stringExtra + " session=" + numValueOf);
                return;
            }
            int intExtra2 = intent.getIntExtra("android.content.pm.extra.STATUS", 1);
            if (intExtra2 != -1) {
                if (intExtra2 == 0) {
                    if (c0253m.m271a(new C0251k(str, numValueOf))) {
                        return;
                    }
                    C0245e.m253b(c0001bM63y.f13l, c0060e0M259d, null, 6);
                    return;
                }
                if (intExtra2 == 2) {
                    enumC0058d0 = EnumC0058d0.INSTALLER_BLOCKED;
                } else if (intExtra2 == 3) {
                    enumC0058d0 = EnumC0058d0.USER_CANCELLED;
                } else if (intExtra2 == 5) {
                    enumC0058d0 = EnumC0058d0.SIGNATURE_CONFLICT;
                } else if (intExtra2 == 6) {
                    enumC0058d0 = EnumC0058d0.INSUFFICIENT_STORAGE;
                } else if (intExtra2 != 7) {
                    enumC0058d0 = intExtra2 != 8 ? EnumC0058d0.INSTALLER_REPORTED_FAILURE : EnumC0058d0.INSTALL_TIMEOUT;
                } else {
                    enumC0058d0 = EnumC0058d0.INCOMPATIBLE;
                }
                String stringExtra2 = intent.getStringExtra("android.content.pm.extra.STATUS_MESSAGE");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                if (c0253m.m271a(new C0249i(str, numValueOf, enumC0058d0, stringExtra2))) {
                    return;
                }
                c0246f2.m258a();
                return;
            }
            Uri uri = C0254n.f515b;
            if (Build.VERSION.SDK_INT >= 33) {
                intent2 = (Intent) intent.getParcelableExtra("android.intent.extra.INTENT", Intent.class);
            } else {
                Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.INTENT");
                if (parcelableExtra instanceof Intent) {
                    intent2 = (Intent) parcelableExtra;
                }
            }
            if (intent2 == null) {
                if (c0253m.m271a(new C0249i(str, numValueOf, EnumC0058d0.USER_ACTION_FAILED, "缺少系统安装确认页面"))) {
                    return;
                }
                c0246f2.m258a();
                return;
            }
            if (numValueOf != null && !AbstractC0175g.m137a(num, numValueOf)) {
                c0246f2.m265j(C0060e0.m103a(c0060e0M259d, numValueOf));
            }
            if (c0253m.m271a(new C0250j(str, numValueOf, intent2))) {
                return;
            }
            try {
                if (!LaunchFix.startConfirm(context, intent2)) {
                    throw new RuntimeException("confirm start failed");
                }
            } catch (RuntimeException e2) {
                Log.w("InstallResultReceiver", "拉起安装确认页面失败", e2);
                AbstractC0009j.m63y(context).f3b.m258a();
            }
        }
    }
}
