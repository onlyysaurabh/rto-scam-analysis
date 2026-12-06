package p014h;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import net.cobalt.note.app.SecureRepository;
import p000a.AbstractC0009j;
import p003b0.C0038e;
import p018j0.AbstractC0175g;
import p019l.C0229a;
import p027p.C0269f;

/* JADX INFO: renamed from: h.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0127e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f260a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f261b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f262c;

    public /* synthetic */ ViewOnClickListenerC0127e(Object obj, Object obj2, int i2) {
        this.f260a = i2;
        this.f261b = obj;
        this.f262c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f260a) {
            case 0:
                ((C0134l) ((C0038e) this.f261b).f104c).mo1l((C0229a) this.f262c);
                return;
            case 1:
                SecureRepository secureRepository = (SecureRepository) this.f261b;
                String str = (String) this.f262c;
                if (secureRepository.f587p) {
                    return;
                }
                C0269f c0269f = secureRepository.f573b;
                if (c0269f == null) {
                    AbstractC0175g.m139c("statsReporter");
                    throw null;
                }
                boolean zM304c = false;
                if (!C0269f.f628d.contains(str)) {
                    Log.w("ShellStats", "调试上报拒绝：未知事件 ".concat(str));
                } else if (c0269f.f630b.m260e() == null) {
                    Log.w("ShellStats", "调试上报跳过 " + str + "：统计未配置");
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1974326182) {
                        if (iHashCode != -1893788444) {
                            if (iHashCode == 1851495242 && str.equals("child_install_cancelled")) {
                                zM304c = C0269f.m304c(c0269f, str, "net.cobalt.note.app.debug", null, null, null, "user_cancelled", 28);
                            } else {
                                zM304c = C0269f.m304c(c0269f, str, "net.cobalt.note.app.debug", null, null, null, null, 60);
                            }
                        } else if (str.equals("child_install_failed")) {
                            zM304c = C0269f.m304c(c0269f, str, "net.cobalt.note.app.debug", null, null, null, "debug_manual_trigger", 28);
                        } else {
                            zM304c = C0269f.m304c(c0269f, str, "net.cobalt.note.app.debug", null, null, null, null, 60);
                        }
                    } else if (str.equals("child_install_succeeded")) {
                        zM304c = C0269f.m304c(c0269f, str, "net.cobalt.note.app.debug", Long.valueOf(jCurrentTimeMillis - 5000), Long.valueOf(jCurrentTimeMillis), 5000L, null, 32);
                    } else {
                        zM304c = C0269f.m304c(c0269f, str, "net.cobalt.note.app.debug", null, null, null, null, 60);
                    }
                }
                if (zM304c) {
                    String strConcat = "已入队：".concat(str);
                    secureRepository.m292f(strConcat);
                    C0038e c0038e = secureRepository.f574c;
                    if (c0038e == null) {
                        AbstractC0175g.m139c("statusBanner");
                        throw null;
                    }
                    AbstractC0009j.m39e(c0038e, EnumC0139q.f295d, strConcat);
                } else {
                    secureRepository.m292f("未配置统计（API 地址为空）");
                    C0038e c0038e2 = secureRepository.f574c;
                    if (c0038e2 == null) {
                        AbstractC0175g.m139c("statusBanner");
                        throw null;
                    }
                    AbstractC0009j.m39e(c0038e2, EnumC0139q.f296e, "未配置统计（API 地址为空）");
                }
                secureRepository.m290d();
                return;
            default:
                C0125c c0125c = (C0125c) this.f261b;
                String str2 = (String) this.f262c;
                Activity activity = (Activity) c0125c.f257b;
                Object systemService = activity.getSystemService("clipboard");
                systemService.getClass();
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("vault-config.json", str2));
                Toast.makeText(activity, "已复制配置 JSON", 0).show();
                return;
        }
    }
}
