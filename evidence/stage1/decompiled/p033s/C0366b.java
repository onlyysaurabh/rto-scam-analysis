package p033s;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: s.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0366b {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f784a;

    public C0366b(Context context) {
        this.f784a = context.getApplicationContext().getSharedPreferences("shell_vpn_protected_package", 0);
    }
}
