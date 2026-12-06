package net.cobalt.note.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.internal.C0198d;
import p021m.C0239a;
import p023n.C0255o;
import p032r0.AbstractC0359x;
import p032r0.C0319f1;
import p032r0.C0322g1;
import p040w.AbstractC0449r;

/* JADX INFO: loaded from: classes.dex */
public final class WidgetFragment extends Activity {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f603d = 0;

    /* JADX INFO: renamed from: a */
    public final C0198d f604a = AbstractC0359x.m397a(AbstractC0449r.m498c(new C0322g1(), C0239a.f480d));

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f605b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public C0319f1 f606c;

    /* JADX INFO: renamed from: a */
    public final void m300a() {
        if (this.f605b.compareAndSet(false, true)) {
            try {
                finishActivity(6101);
            } catch (RuntimeException e2) {
                Log.w("UnknownSourcesPermission", "关闭未知来源安装权限页面失败", e2);
            }
            AbstractC0359x.m405i(this.f604a, new C0255o(this, null, 0), 3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m301b() {
        return Build.VERSION.SDK_INT < 26 || getPackageManager().canRequestPackageInstalls();
    }

    /* JADX INFO: renamed from: c */
    public final void m302c() {
        AtomicBoolean atomicBoolean = this.f605b;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, 6101);
        } catch (RuntimeException e2) {
            Log.w("UnknownSourcesPermission", "无法打开未知来源安装权限页面", e2);
            atomicBoolean.set(true);
            setResult(1);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 != 6101 || this.f605b.get()) {
            return;
        }
        if (m301b()) {
            m300a();
        } else {
            AbstractC0359x.m405i(this.f604a, new C0255o(this, null, 1), 3);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (m301b()) {
            m300a();
            return;
        }
        m302c();
        C0319f1 c0319f1 = this.f606c;
        if (c0319f1 != null) {
            c0319f1.mo430k(null);
        }
        this.f606c = AbstractC0359x.m405i(this.f604a, new C0255o(this, null, 2), 3);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C0319f1 c0319f1 = this.f606c;
        if (c0319f1 != null) {
            c0319f1.mo430k(null);
        }
        AbstractC0359x.m398b(this.f604a);
        super.onDestroy();
    }
}
