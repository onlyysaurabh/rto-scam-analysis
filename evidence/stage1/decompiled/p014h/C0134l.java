package p014h;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.widget.Toast;
import net.cobalt.note.app.CalendarProvider;
import p016i0.InterfaceC0157l;
import p019l.C0229a;
import p019l.C0230b;
import p039v.C0430k;

/* JADX INFO: renamed from: h.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0134l implements InterfaceC0157l {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f276b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CalendarProvider f277c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0230b f278d;

    public /* synthetic */ C0134l(CalendarProvider calendarProvider, C0230b c0230b, int i2) {
        this.f276b = i2;
        this.f277c = calendarProvider;
        this.f278d = c0230b;
    }

    @Override // p016i0.InterfaceC0157l
    /* JADX INFO: renamed from: l */
    public final Object mo1l(Object obj) {
        int i2 = this.f276b;
        C0430k c0430k = C0430k.f892a;
        C0230b c0230b = this.f278d;
        CalendarProvider calendarProvider = this.f277c;
        C0229a c0229a = (C0229a) obj;
        switch (i2) {
            case 0:
                int i3 = CalendarProvider.f535u;
                c0229a.getClass();
                String str = c0230b.f466c + "/" + c0229a.f461a;
                Object systemService = calendarProvider.getSystemService("clipboard");
                systemService.getClass();
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Activity 启动类名", str));
                Toast.makeText(calendarProvider, "已复制：".concat(str), 0).show();
                break;
            default:
                int i4 = CalendarProvider.f535u;
                c0229a.getClass();
                if (!c0229a.f462b) {
                    calendarProvider.m281g("该 Activity 未导出，母包无法跨包启动");
                } else if (!c0229a.f463c) {
                    calendarProvider.m281g("该 Activity 已禁用");
                } else {
                    try {
                        calendarProvider.startActivity(new Intent().setClassName(c0230b.f466c, c0229a.f461a).addFlags(268435456));
                    } catch (RuntimeException unused) {
                        calendarProvider.m281g("启动失败：应用未安装、组件不存在或需要额外权限");
                    }
                }
                break;
        }
        return c0430k;
    }
}
