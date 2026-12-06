package net.cobalt.note.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.internal.C0198d;
import net.cobalt.note.app.CalendarProvider;
import net.cobalt.note.app.SecureRepository;
import p000a.AbstractC0009j;
import p000a.C0008i;
import p002b.C0018h;
import p002b.C0020j;
import p002b.C0024n;
import p003b0.C0038e;
import p004c.C0049i;
import p014h.C0125c;
import p014h.C0132j;
import p014h.C0136n;
import p014h.C0138p;
import p014h.EnumC0139q;
import p018j0.AbstractC0175g;
import p019l.C0229a;
import p019l.C0230b;
import p021m.C0239a;
import p029q.C0280a;
import p029q.C0282c;
import p029q.EnumC0281b;
import p030q0.AbstractC0293k;
import p031r.C0295b;
import p031r.C0298e;
import p031r.C0299f;
import p032r0.AbstractC0359x;
import p032r0.C0322g1;
import p039v.C0427h;
import p040w.AbstractC0438g;
import p040w.AbstractC0449r;

/* JADX INFO: loaded from: classes.dex */
public final class CalendarProvider extends Activity {

    /* JADX INFO: renamed from: u */
    public static final /* synthetic */ int f535u = 0;

    /* JADX INFO: renamed from: a */
    public final C0198d f536a = AbstractC0359x.m397a(AbstractC0449r.m498c(new C0322g1(), C0239a.f480d));

    /* JADX INFO: renamed from: b */
    public final C0049i f537b = new C0049i();

    /* JADX INFO: renamed from: c */
    public final C0427h f538c = new C0427h(new C0008i(3, this));

    /* JADX INFO: renamed from: d */
    public final C0024n f539d = new C0024n(this, new C0018h(1, this, CalendarProvider.class, "onInstallStateChanged", "onInstallStateChanged(Lcom/shell/template/core/install/InstallState;)V", 1), new C0020j(), new C0018h(1, this, CalendarProvider.class, "onInstallCompleted", "onInstallCompleted(Lcom/shell/template/app/install/InstallUiCommand$Completed;)V", 2));

    /* JADX INFO: renamed from: e */
    public final C0125c f540e = new C0125c(0, this);

    /* JADX INFO: renamed from: f */
    public C0280a f541f;

    /* JADX INFO: renamed from: g */
    public C0280a f542g;

    /* JADX INFO: renamed from: h */
    public C0280a f543h;

    /* JADX INFO: renamed from: i */
    public C0280a f544i;

    /* JADX INFO: renamed from: j */
    public C0280a f545j;

    /* JADX INFO: renamed from: k */
    public ProgressBar f546k;

    /* JADX INFO: renamed from: l */
    public LinearLayout f547l;

    /* JADX INFO: renamed from: m */
    public C0038e f548m;

    /* JADX INFO: renamed from: n */
    public ImageView f549n;

    /* JADX INFO: renamed from: o */
    public TextView f550o;

    /* JADX INFO: renamed from: p */
    public TextView f551p;

    /* JADX INFO: renamed from: q */
    public TextView f552q;

    /* JADX INFO: renamed from: r */
    public TextView f553r;

    /* JADX INFO: renamed from: s */
    public C0230b f554s;

    /* JADX INFO: renamed from: t */
    public boolean f555t;

    /* JADX INFO: renamed from: a */
    public static final C0298e m275a(CalendarProvider calendarProvider) {
        C0298e c0298e;
        C0299f c0299f = AbstractC0009j.m63y(calendarProvider).f8g;
        synchronized (c0299f) {
            c0298e = c0299f.f687k;
            if (c0298e == null) {
                c0298e = null;
                try {
                    C0295b c0295b = c0299f.f677a;
                    Context context = c0299f.f682f;
                    context.getClass();
                    C0298e c0298eM331b = c0299f.m331b(c0299f.m335f(c0295b.m328d(context)));
                    if (c0298eM331b != null) {
                        c0299f.f687k = c0298eM331b;
                        c0298e = c0298eM331b;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return c0298e == null ? AbstractC0009j.m63y(calendarProvider).f8g.m333d() : c0298e;
    }

    /* JADX INFO: renamed from: b */
    public static final void m276b(CalendarProvider calendarProvider, C0230b c0230b) {
        if (calendarProvider.isFinishing() || calendarProvider.isDestroyed()) {
            return;
        }
        calendarProvider.f554s = c0230b;
        calendarProvider.m280f(false, null);
        LinearLayout linearLayout = calendarProvider.f547l;
        if (linearLayout == null) {
            AbstractC0175g.m139c("selectedCard");
            throw null;
        }
        linearLayout.setVisibility(0);
        C0280a c0280a = calendarProvider.f542g;
        if (c0280a == null) {
            AbstractC0175g.m139c("installButton");
            throw null;
        }
        c0280a.setVisibility(0);
        ImageView imageView = calendarProvider.f549n;
        if (imageView == null) {
            AbstractC0175g.m139c("appIcon");
            throw null;
        }
        imageView.setImageDrawable(c0230b.f470g);
        TextView textView = calendarProvider.f550o;
        if (textView == null) {
            AbstractC0175g.m139c("appName");
            throw null;
        }
        textView.setText(c0230b.f465b);
        TextView textView2 = calendarProvider.f551p;
        if (textView2 == null) {
            AbstractC0175g.m139c("packageName");
            throw null;
        }
        textView2.setText(c0230b.f466c);
        TextView textView3 = calendarProvider.f552q;
        if (textView3 == null) {
            AbstractC0175g.m139c("version");
            throw null;
        }
        String str = c0230b.f467d;
        if (str.length() == 0) {
            str = "未知版本";
        }
        textView3.setText(str + "（" + c0230b.f468e + "）");
        TextView textView4 = calendarProvider.f553r;
        if (textView4 == null) {
            AbstractC0175g.m139c("fileSize");
            throw null;
        }
        textView4.setText(Formatter.formatFileSize(calendarProvider, c0230b.f469f));
        calendarProvider.m277c(EnumC0139q.f293b, "APK 已就绪，可安装或启动 Activity");
        calendarProvider.m282h();
    }

    /* JADX INFO: renamed from: c */
    public final void m277c(EnumC0139q enumC0139q, String str) {
        C0038e c0038e = this.f548m;
        if (c0038e == null) {
            return;
        }
        AbstractC0009j.m39e(c0038e, enumC0139q, str);
    }

    /* JADX INFO: renamed from: d */
    public final void m278d(EnumC0139q enumC0139q, String str) {
        this.f554s = null;
        m280f(false, null);
        LinearLayout linearLayout = this.f547l;
        if (linearLayout == null) {
            AbstractC0175g.m139c("selectedCard");
            throw null;
        }
        linearLayout.setVisibility(8);
        C0280a c0280a = this.f542g;
        if (c0280a == null) {
            AbstractC0175g.m139c("installButton");
            throw null;
        }
        c0280a.setVisibility(8);
        m277c(enumC0139q, str);
        m282h();
    }

    /* JADX INFO: renamed from: e */
    public final void m279e() {
        if (this.f539d.m77b() || this.f555t) {
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        C0125c c0125c = this.f540e;
        if (i2 >= 29) {
            c0125c.getClass();
        } else if (((CalendarProvider) c0125c.f257b).checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 7302);
            return;
        }
        m280f(true, "正在导出子包…");
        AbstractC0359x.m405i(this.f536a, new C0136n(this, null, 0), 3);
    }

    /* JADX INFO: renamed from: f */
    public final void m280f(boolean z2, String str) {
        this.f555t = z2;
        ProgressBar progressBar = this.f546k;
        if (progressBar == null) {
            AbstractC0175g.m139c("progressBar");
            throw null;
        }
        progressBar.setVisibility(z2 ? 0 : 8);
        if (z2) {
            if (str == null) {
                str = "正在解析 APK…";
            }
            m277c(EnumC0139q.f294c, str);
        }
        m282h();
    }

    /* JADX INFO: renamed from: g */
    public final void m281g(String str) {
        m277c(EnumC0139q.f296e, str);
    }

    /* JADX INFO: renamed from: h */
    public final void m282h() {
        if (this.f541f == null) {
            return;
        }
        boolean z2 = false;
        boolean z3 = this.f539d.m77b() || this.f555t;
        C0280a c0280a = this.f541f;
        if (c0280a == null) {
            AbstractC0175g.m139c("selectButton");
            throw null;
        }
        boolean z4 = !z3;
        c0280a.setEnabled(z4);
        C0280a c0280a2 = this.f542g;
        if (c0280a2 == null) {
            AbstractC0175g.m139c("installButton");
            throw null;
        }
        c0280a2.setEnabled((z3 || this.f554s == null) ? false : true);
        C0280a c0280a3 = this.f543h;
        if (c0280a3 == null) {
            AbstractC0175g.m139c("launchButton");
            throw null;
        }
        if (!z3) {
            C0230b c0230b = this.f554s;
            List list = c0230b != null ? c0230b.f472i : null;
            if (list != null && !list.isEmpty()) {
                z2 = true;
            }
        }
        c0280a3.setEnabled(z2);
        C0280a c0280a4 = this.f544i;
        if (c0280a4 == null) {
            AbstractC0175g.m139c("viewConfigButton");
            throw null;
        }
        c0280a4.setEnabled(z4);
        C0280a c0280a5 = this.f545j;
        if (c0280a5 != null) {
            c0280a5.setEnabled(z4);
        } else {
            AbstractC0175g.m139c("exportChildButton");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        Uri data;
        super.onActivityResult(i2, i3, intent);
        if (this.f539d.m78c(i2, i3) || i2 != 7301 || i3 != -1 || intent == null || (data = intent.getData()) == null) {
            return;
        }
        m280f(true, null);
        m277c(EnumC0139q.f294c, "");
        AbstractC0359x.m405i(this.f536a, new C0138p(this, data, null, 0), 3);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbstractC0009j.m43g(this);
        LinearLayout linearLayoutM51m = AbstractC0009j.m51m(this, 0, 3);
        linearLayoutM51m.setBackgroundColor(-15788246);
        LinearLayout linearLayoutM23S = AbstractC0009j.m23S(this);
        linearLayoutM23S.setPadding(AbstractC0009j.m56r(this, 4), 0, AbstractC0009j.m56r(this, 20), 0);
        linearLayoutM23S.setMinimumHeight(AbstractC0009j.m56r(this, 56));
        C0280a c0280aM6B = AbstractC0009j.m6B(this);
        final int i2 = 0;
        c0280aM6B.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CalendarProvider f275b;

            {
                this.f275b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3;
                int i4;
                int i5 = i2;
                int i6 = 1;
                CalendarProvider calendarProvider = this.f275b;
                switch (i5) {
                    case 0:
                        int i7 = CalendarProvider.f535u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        C0230b c0230b = calendarProvider.f554s;
                        if (c0230b == null || calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, null);
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0138p(calendarProvider, c0230b, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, "正在读取配置…");
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0136n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i8 = CalendarProvider.f535u;
                        calendarProvider.m279e();
                        return;
                    case 5:
                        C0230b c0230b2 = calendarProvider.f554s;
                        if (c0230b2 == null) {
                            calendarProvider.m281g("请先选择 APK");
                            return;
                        }
                        List list = c0230b2.f472i;
                        if (list.isEmpty()) {
                            calendarProvider.m281g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i9 = 0;
                        final C0038e c0038e = new C0038e(calendarProvider, new C0134l(calendarProvider, c0230b2, i6), new C0134l(calendarProvider, c0230b2, i9));
                        Activity activity = (Activity) c0038e.f102a;
                        String str = c0230b2.f466c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<C0229a> listM491m0 = AbstractC0438g.m491m0(list, new C0131i(new C0130h(0), 0));
                        LinearLayout linearLayoutM54p = AbstractC0009j.m54p(calendarProvider);
                        linearLayoutM54p.addView(AbstractC0009j.m26V(calendarProvider));
                        LinearLayout linearLayoutM51m2 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m2.setPadding(AbstractC0009j.m56r(calendarProvider, 20), 0, AbstractC0009j.m56r(calendarProvider, 20), AbstractC0009j.m56r(calendarProvider, 12));
                        int i10 = -460036;
                        AbstractC0009j.m31a(linearLayoutM51m2, AbstractC0009j.m38d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM491m0.size();
                        if (listM491m0.isEmpty()) {
                            i3 = 1;
                            i4 = 0;
                        } else {
                            int i11 = 0;
                            for (C0229a c0229a : listM491m0) {
                                int i12 = i6;
                                if (c0229a.f462b && c0229a.f463c && (i11 = i11 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i6 = i12;
                            }
                            i3 = i6;
                            i4 = i11;
                        }
                        AbstractC0009j.m31a(linearLayoutM51m2, AbstractC0009j.m38d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i4 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        AbstractC0009j.m31a(linearLayoutM51m2, AbstractC0009j.m38d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutM54p.addView(linearLayoutM51m2, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM51m3 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m3.setPadding(AbstractC0009j.m56r(calendarProvider, 12), 0, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        Iterator it = listM491m0.iterator();
                        while (it.hasNext()) {
                            final C0229a c0229a2 = (C0229a) it.next();
                            boolean z2 = c0229a2.f462b;
                            String str2 = c0229a2.f461a;
                            boolean z3 = c0229a2.f463c;
                            int i13 = (z2 && z3) ? i3 : i9;
                            C0129g c0129g = (z2 && z3) ? new C0129g("可启动", -11870592, -15445203) : !z3 ? new C0129g("已禁用", -278748, -9355502) : new C0129g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutM47i = AbstractC0009j.m47i(calendarProvider, 14);
                            LinearLayout linearLayoutM23S2 = AbstractC0009j.m23S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, AbstractC0293k.m314l0(str2));
                            TextView textViewM38d0 = AbstractC0009j.m38d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i10, 16);
                            textViewM38d0.setMaxLines(i3);
                            textViewM38d0.setEllipsize(TextUtils.TruncateAt.END);
                            AbstractC0009j.m35c(linearLayoutM23S2, textViewM38d0, 0);
                            TextView textViewM38d1 = AbstractC0009j.m38d0(activity, c0129g.f267a, 11.0f, c0129g.f268b, 16);
                            Iterator it2 = it;
                            textViewM38d1.setPadding(AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3), AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3));
                            textViewM38d1.setBackground(AbstractC0009j.m22R(activity, c0129g.f269c, 6.0f, null, 12));
                            linearLayoutM23S2.addView(textViewM38d1);
                            final int i14 = 0;
                            AbstractC0009j.m31a(linearLayoutM47i, linearLayoutM23S2, 0, 6);
                            TextView textViewM38d2 = AbstractC0009j.m38d0(activity, str2, 12.0f, -7035976, 24);
                            textViewM38d2.setTextIsSelectable(true);
                            AbstractC0009j.m31a(linearLayoutM47i, textViewM38d2, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewM52n = AbstractC0009j.m52n(activity, "复制", false, EnumC0281b.f648i);
                            viewM52n.setOnClickListener(new ViewOnClickListenerC0127e(c0038e, c0229a2, i14));
                            linearLayout.addView(viewM52n);
                            C0280a c0280aM52n = AbstractC0009j.m52n(activity, "启动", true, EnumC0281b.f644e);
                            final boolean z4 = i13;
                            c0280aM52n.setEnabled(z4);
                            c0280aM52n.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i14) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, AbstractC0009j.m56r(calendarProvider, 40));
                            layoutParams.leftMargin = AbstractC0009j.m56r(calendarProvider, 4);
                            linearLayout.addView(c0280aM52n, layoutParams);
                            AbstractC0009j.m31a(linearLayoutM47i, linearLayout, 12, 4);
                            final int i15 = 1;
                            linearLayoutM47i.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i15) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            AbstractC0009j.m31a(linearLayoutM51m3, linearLayoutM47i, 0, 2);
                            i3 = 1;
                            i9 = 0;
                            it = it2;
                            i10 = -460036;
                        }
                        int i16 = i9;
                        int i17 = i3;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i17);
                        scrollView.setFillViewport(i17);
                        scrollView.addView(linearLayoutM51m3);
                        linearLayoutM54p.addView(scrollView, new LinearLayout.LayoutParams(-1, i16, 1.0f));
                        Dialog[] dialogArr = new Dialog[i17];
                        C0280a c0280aM34b0 = AbstractC0009j.m34b0(calendarProvider, "关闭", null);
                        c0280aM34b0.setGravity(17);
                        c0280aM34b0.setTextColor(-7035976);
                        c0280aM34b0.setOnClickListener(new ViewOnClickListenerC0126d(i16, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(calendarProvider, 48));
                        layoutParams2.setMargins(AbstractC0009j.m56r(calendarProvider, 12), i16, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        linearLayoutM54p.addView(c0280aM34b0, layoutParams2);
                        dialogArr[i16] = AbstractC0009j.m27W(calendarProvider, linearLayoutM54p);
                        return;
                    case 6:
                        int i18 = CalendarProvider.f535u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.m281g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i19 = CalendarProvider.f535u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        linearLayoutM23S.addView(c0280aM6B);
        AbstractC0009j.m35c(linearLayoutM23S, AbstractC0009j.m38d0(this, "安装调试", 20.0f, -460036, 16), 4);
        linearLayoutM51m.addView(linearLayoutM23S, new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(this, 56)));
        LinearLayout linearLayoutM51m2 = AbstractC0009j.m51m(this, 16, 2);
        linearLayoutM51m2.setPadding(AbstractC0009j.m56r(this, 16), AbstractC0009j.m56r(this, 8), AbstractC0009j.m56r(this, 16), AbstractC0009j.m56r(this, 28));
        TextView textViewM38d0 = AbstractC0009j.m38d0(this, "选择本地 APK，解析包信息后可直接安装、启动 Activity，或跳转系统无障碍设置。", 14.0f, -7035976, 24);
        textViewM38d0.setLineSpacing(AbstractC0009j.m57s(this, 2.0f), 1.0f);
        AbstractC0009j.m31a(linearLayoutM51m2, textViewM38d0, 0, 6);
        C0038e c0038eM30Z = AbstractC0009j.m30Z(this, 48);
        ((ProgressBar) c0038eM30Z.f104c).setVisibility(8);
        ((TextView) c0038eM30Z.f103b).setText("尚未选择 APK，点下方按钮开始");
        this.f548m = c0038eM30Z;
        AbstractC0009j.m31a(linearLayoutM51m2, (LinearLayout) c0038eM30Z.f102a, 16, 4);
        C0038e c0038e = this.f548m;
        if (c0038e == null) {
            AbstractC0175g.m139c("statusBanner");
            throw null;
        }
        this.f546k = (ProgressBar) c0038e.f104c;
        LinearLayout linearLayoutM47i = AbstractC0009j.m47i(this, 16);
        linearLayoutM47i.setVisibility(8);
        AbstractC0009j.m31a(linearLayoutM47i, AbstractC0009j.m24T(this, "当前已选"), 0, 6);
        LinearLayout linearLayoutM23S2 = AbstractC0009j.m23S(this);
        ImageView imageView = new ImageView(linearLayoutM23S2.getContext());
        imageView.setContentDescription("所选应用图标");
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(AbstractC0009j.m56r(this, 8), AbstractC0009j.m56r(this, 8), AbstractC0009j.m56r(this, 8), AbstractC0009j.m56r(this, 8));
        this.f549n = imageView;
        FrameLayout frameLayout = new FrameLayout(linearLayoutM23S2.getContext());
        frameLayout.setBackground(AbstractC0009j.m22R(this, -15788246, 14.0f, -13418155, 8));
        ImageView imageView2 = this.f549n;
        if (imageView2 == null) {
            AbstractC0175g.m139c("appIcon");
            throw null;
        }
        frameLayout.addView(imageView2, new FrameLayout.LayoutParams(-1, -1));
        linearLayoutM23S2.addView(frameLayout, new LinearLayout.LayoutParams(AbstractC0009j.m56r(this, 64), AbstractC0009j.m56r(this, 64)));
        LinearLayout linearLayoutM51m3 = AbstractC0009j.m51m(this, 0, 3);
        TextView textViewM38d1 = AbstractC0009j.m38d0(this, "", 17.0f, -460036, 16);
        textViewM38d1.setMaxLines(2);
        textViewM38d1.setEllipsize(TextUtils.TruncateAt.END);
        this.f550o = textViewM38d1;
        TextView textViewM38d2 = AbstractC0009j.m38d0(this, "", 12.0f, -7035976, 24);
        textViewM38d2.setMaxLines(2);
        textViewM38d2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textViewM38d2.setTextIsSelectable(true);
        this.f551p = textViewM38d2;
        TextView textView = this.f550o;
        if (textView == null) {
            AbstractC0175g.m139c("appName");
            throw null;
        }
        AbstractC0009j.m31a(linearLayoutM51m3, textView, 0, 6);
        TextView textView2 = this.f551p;
        if (textView2 == null) {
            AbstractC0175g.m139c("packageName");
            throw null;
        }
        AbstractC0009j.m31a(linearLayoutM51m3, textView2, 4, 4);
        AbstractC0009j.m35c(linearLayoutM23S2, linearLayoutM51m3, 14);
        AbstractC0009j.m31a(linearLayoutM47i, linearLayoutM23S2, 12, 4);
        AbstractC0009j.m31a(linearLayoutM47i, AbstractC0009j.m55q(this), 14, 4);
        LinearLayout linearLayoutM23S3 = AbstractC0009j.m23S(this);
        LinearLayout linearLayoutM51m4 = AbstractC0009j.m51m(this, 0, 3);
        AbstractC0009j.m31a(linearLayoutM51m4, AbstractC0009j.m38d0(this, "版本", 11.0f, -7035976, 24), 0, 6);
        TextView textViewM38d3 = AbstractC0009j.m38d0(this, "", 13.0f, -460036, 16);
        this.f552q = textViewM38d3;
        AbstractC0009j.m31a(linearLayoutM51m4, textViewM38d3, 2, 4);
        LinearLayout linearLayoutM51m5 = AbstractC0009j.m51m(this, 0, 3);
        AbstractC0009j.m31a(linearLayoutM51m5, AbstractC0009j.m38d0(this, "大小", 11.0f, -7035976, 24), 0, 6);
        TextView textViewM38d4 = AbstractC0009j.m38d0(this, "", 13.0f, -460036, 16);
        this.f553r = textViewM38d4;
        AbstractC0009j.m31a(linearLayoutM51m5, textViewM38d4, 2, 4);
        AbstractC0009j.m35c(linearLayoutM23S3, linearLayoutM51m4, 0);
        AbstractC0009j.m35c(linearLayoutM23S3, linearLayoutM51m5, 0);
        AbstractC0009j.m31a(linearLayoutM47i, linearLayoutM23S3, 12, 4);
        this.f547l = linearLayoutM47i;
        AbstractC0009j.m31a(linearLayoutM51m2, linearLayoutM47i, 16, 4);
        AbstractC0009j.m31a(linearLayoutM51m2, AbstractC0009j.m24T(this, "安装"), 24, 4);
        C0280a c0280aM62x = AbstractC0009j.m62x(this, "选择 APK", 6);
        c0280aM62x.setCompoundDrawablesWithIntrinsicBounds(new C0282c(EnumC0281b.f642c, -1, AbstractC0009j.m56r(this, 20)), (Drawable) null, (Drawable) null, (Drawable) null);
        c0280aM62x.setCompoundDrawablePadding(AbstractC0009j.m56r(this, 10));
        final int i3 = 1;
        c0280aM62x.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CalendarProvider f275b;

            {
                this.f275b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4;
                int i5;
                int i6 = i3;
                int i7 = 1;
                CalendarProvider calendarProvider = this.f275b;
                switch (i6) {
                    case 0:
                        int i8 = CalendarProvider.f535u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        C0230b c0230b = calendarProvider.f554s;
                        if (c0230b == null || calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, null);
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0138p(calendarProvider, c0230b, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, "正在读取配置…");
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0136n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i9 = CalendarProvider.f535u;
                        calendarProvider.m279e();
                        return;
                    case 5:
                        C0230b c0230b2 = calendarProvider.f554s;
                        if (c0230b2 == null) {
                            calendarProvider.m281g("请先选择 APK");
                            return;
                        }
                        List list = c0230b2.f472i;
                        if (list.isEmpty()) {
                            calendarProvider.m281g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i10 = 0;
                        final C0038e c0038e2 = new C0038e(calendarProvider, new C0134l(calendarProvider, c0230b2, i7), new C0134l(calendarProvider, c0230b2, i10));
                        Activity activity = (Activity) c0038e2.f102a;
                        String str = c0230b2.f466c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<C0229a> listM491m0 = AbstractC0438g.m491m0(list, new C0131i(new C0130h(0), 0));
                        LinearLayout linearLayoutM54p = AbstractC0009j.m54p(calendarProvider);
                        linearLayoutM54p.addView(AbstractC0009j.m26V(calendarProvider));
                        LinearLayout linearLayoutM51m6 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m6.setPadding(AbstractC0009j.m56r(calendarProvider, 20), 0, AbstractC0009j.m56r(calendarProvider, 20), AbstractC0009j.m56r(calendarProvider, 12));
                        int i11 = -460036;
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM491m0.size();
                        if (listM491m0.isEmpty()) {
                            i4 = 1;
                            i5 = 0;
                        } else {
                            int i12 = 0;
                            for (C0229a c0229a : listM491m0) {
                                int i13 = i7;
                                if (c0229a.f462b && c0229a.f463c && (i12 = i12 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i7 = i13;
                            }
                            i4 = i7;
                            i5 = i12;
                        }
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i5 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutM54p.addView(linearLayoutM51m6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM51m7 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m7.setPadding(AbstractC0009j.m56r(calendarProvider, 12), 0, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        Iterator it = listM491m0.iterator();
                        while (it.hasNext()) {
                            final C0229a c0229a2 = (C0229a) it.next();
                            boolean z2 = c0229a2.f462b;
                            String str2 = c0229a2.f461a;
                            boolean z3 = c0229a2.f463c;
                            int i14 = (z2 && z3) ? i4 : i10;
                            C0129g c0129g = (z2 && z3) ? new C0129g("可启动", -11870592, -15445203) : !z3 ? new C0129g("已禁用", -278748, -9355502) : new C0129g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutM47i2 = AbstractC0009j.m47i(calendarProvider, 14);
                            LinearLayout linearLayoutM23S4 = AbstractC0009j.m23S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, AbstractC0293k.m314l0(str2));
                            TextView textViewM38d5 = AbstractC0009j.m38d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i11, 16);
                            textViewM38d5.setMaxLines(i4);
                            textViewM38d5.setEllipsize(TextUtils.TruncateAt.END);
                            AbstractC0009j.m35c(linearLayoutM23S4, textViewM38d5, 0);
                            TextView textViewM38d6 = AbstractC0009j.m38d0(activity, c0129g.f267a, 11.0f, c0129g.f268b, 16);
                            Iterator it2 = it;
                            textViewM38d6.setPadding(AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3), AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3));
                            textViewM38d6.setBackground(AbstractC0009j.m22R(activity, c0129g.f269c, 6.0f, null, 12));
                            linearLayoutM23S4.addView(textViewM38d6);
                            final int i15 = 0;
                            AbstractC0009j.m31a(linearLayoutM47i2, linearLayoutM23S4, 0, 6);
                            TextView textViewM38d7 = AbstractC0009j.m38d0(activity, str2, 12.0f, -7035976, 24);
                            textViewM38d7.setTextIsSelectable(true);
                            AbstractC0009j.m31a(linearLayoutM47i2, textViewM38d7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewM52n = AbstractC0009j.m52n(activity, "复制", false, EnumC0281b.f648i);
                            viewM52n.setOnClickListener(new ViewOnClickListenerC0127e(c0038e2, c0229a2, i15));
                            linearLayout.addView(viewM52n);
                            C0280a c0280aM52n = AbstractC0009j.m52n(activity, "启动", true, EnumC0281b.f644e);
                            final boolean z4 = i14;
                            c0280aM52n.setEnabled(z4);
                            c0280aM52n.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i15) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, AbstractC0009j.m56r(calendarProvider, 40));
                            layoutParams.leftMargin = AbstractC0009j.m56r(calendarProvider, 4);
                            linearLayout.addView(c0280aM52n, layoutParams);
                            AbstractC0009j.m31a(linearLayoutM47i2, linearLayout, 12, 4);
                            final int i16 = 1;
                            linearLayoutM47i2.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i16) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            AbstractC0009j.m31a(linearLayoutM51m7, linearLayoutM47i2, 0, 2);
                            i4 = 1;
                            i10 = 0;
                            it = it2;
                            i11 = -460036;
                        }
                        int i17 = i10;
                        int i18 = i4;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i18);
                        scrollView.setFillViewport(i18);
                        scrollView.addView(linearLayoutM51m7);
                        linearLayoutM54p.addView(scrollView, new LinearLayout.LayoutParams(-1, i17, 1.0f));
                        Dialog[] dialogArr = new Dialog[i18];
                        C0280a c0280aM34b0 = AbstractC0009j.m34b0(calendarProvider, "关闭", null);
                        c0280aM34b0.setGravity(17);
                        c0280aM34b0.setTextColor(-7035976);
                        c0280aM34b0.setOnClickListener(new ViewOnClickListenerC0126d(i17, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(calendarProvider, 48));
                        layoutParams2.setMargins(AbstractC0009j.m56r(calendarProvider, 12), i17, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        linearLayoutM54p.addView(c0280aM34b0, layoutParams2);
                        dialogArr[i17] = AbstractC0009j.m27W(calendarProvider, linearLayoutM54p);
                        return;
                    case 6:
                        int i19 = CalendarProvider.f535u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.m281g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i110 = CalendarProvider.f535u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        this.f541f = c0280aM62x;
        AbstractC0009j.m31a(linearLayoutM51m2, c0280aM62x, 10, 4);
        C0280a c0280aM15K = AbstractC0009j.m15K(this, "安装所选 APK");
        c0280aM15K.setVisibility(8);
        final int i4 = 2;
        c0280aM15K.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CalendarProvider f275b;

            {
                this.f275b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5;
                int i6;
                int i7 = i4;
                int i8 = 1;
                CalendarProvider calendarProvider = this.f275b;
                switch (i7) {
                    case 0:
                        int i9 = CalendarProvider.f535u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        C0230b c0230b = calendarProvider.f554s;
                        if (c0230b == null || calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, null);
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0138p(calendarProvider, c0230b, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, "正在读取配置…");
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0136n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i10 = CalendarProvider.f535u;
                        calendarProvider.m279e();
                        return;
                    case 5:
                        C0230b c0230b2 = calendarProvider.f554s;
                        if (c0230b2 == null) {
                            calendarProvider.m281g("请先选择 APK");
                            return;
                        }
                        List list = c0230b2.f472i;
                        if (list.isEmpty()) {
                            calendarProvider.m281g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i11 = 0;
                        final C0038e c0038e2 = new C0038e(calendarProvider, new C0134l(calendarProvider, c0230b2, i8), new C0134l(calendarProvider, c0230b2, i11));
                        Activity activity = (Activity) c0038e2.f102a;
                        String str = c0230b2.f466c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<C0229a> listM491m0 = AbstractC0438g.m491m0(list, new C0131i(new C0130h(0), 0));
                        LinearLayout linearLayoutM54p = AbstractC0009j.m54p(calendarProvider);
                        linearLayoutM54p.addView(AbstractC0009j.m26V(calendarProvider));
                        LinearLayout linearLayoutM51m6 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m6.setPadding(AbstractC0009j.m56r(calendarProvider, 20), 0, AbstractC0009j.m56r(calendarProvider, 20), AbstractC0009j.m56r(calendarProvider, 12));
                        int i12 = -460036;
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM491m0.size();
                        if (listM491m0.isEmpty()) {
                            i5 = 1;
                            i6 = 0;
                        } else {
                            int i13 = 0;
                            for (C0229a c0229a : listM491m0) {
                                int i14 = i8;
                                if (c0229a.f462b && c0229a.f463c && (i13 = i13 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i8 = i14;
                            }
                            i5 = i8;
                            i6 = i13;
                        }
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i6 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutM54p.addView(linearLayoutM51m6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM51m7 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m7.setPadding(AbstractC0009j.m56r(calendarProvider, 12), 0, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        Iterator it = listM491m0.iterator();
                        while (it.hasNext()) {
                            final C0229a c0229a2 = (C0229a) it.next();
                            boolean z2 = c0229a2.f462b;
                            String str2 = c0229a2.f461a;
                            boolean z3 = c0229a2.f463c;
                            int i15 = (z2 && z3) ? i5 : i11;
                            C0129g c0129g = (z2 && z3) ? new C0129g("可启动", -11870592, -15445203) : !z3 ? new C0129g("已禁用", -278748, -9355502) : new C0129g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutM47i2 = AbstractC0009j.m47i(calendarProvider, 14);
                            LinearLayout linearLayoutM23S4 = AbstractC0009j.m23S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, AbstractC0293k.m314l0(str2));
                            TextView textViewM38d5 = AbstractC0009j.m38d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i12, 16);
                            textViewM38d5.setMaxLines(i5);
                            textViewM38d5.setEllipsize(TextUtils.TruncateAt.END);
                            AbstractC0009j.m35c(linearLayoutM23S4, textViewM38d5, 0);
                            TextView textViewM38d6 = AbstractC0009j.m38d0(activity, c0129g.f267a, 11.0f, c0129g.f268b, 16);
                            Iterator it2 = it;
                            textViewM38d6.setPadding(AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3), AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3));
                            textViewM38d6.setBackground(AbstractC0009j.m22R(activity, c0129g.f269c, 6.0f, null, 12));
                            linearLayoutM23S4.addView(textViewM38d6);
                            final int i16 = 0;
                            AbstractC0009j.m31a(linearLayoutM47i2, linearLayoutM23S4, 0, 6);
                            TextView textViewM38d7 = AbstractC0009j.m38d0(activity, str2, 12.0f, -7035976, 24);
                            textViewM38d7.setTextIsSelectable(true);
                            AbstractC0009j.m31a(linearLayoutM47i2, textViewM38d7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewM52n = AbstractC0009j.m52n(activity, "复制", false, EnumC0281b.f648i);
                            viewM52n.setOnClickListener(new ViewOnClickListenerC0127e(c0038e2, c0229a2, i16));
                            linearLayout.addView(viewM52n);
                            C0280a c0280aM52n = AbstractC0009j.m52n(activity, "启动", true, EnumC0281b.f644e);
                            final boolean z4 = i15;
                            c0280aM52n.setEnabled(z4);
                            c0280aM52n.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i16) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, AbstractC0009j.m56r(calendarProvider, 40));
                            layoutParams.leftMargin = AbstractC0009j.m56r(calendarProvider, 4);
                            linearLayout.addView(c0280aM52n, layoutParams);
                            AbstractC0009j.m31a(linearLayoutM47i2, linearLayout, 12, 4);
                            final int i17 = 1;
                            linearLayoutM47i2.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i17) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            AbstractC0009j.m31a(linearLayoutM51m7, linearLayoutM47i2, 0, 2);
                            i5 = 1;
                            i11 = 0;
                            it = it2;
                            i12 = -460036;
                        }
                        int i18 = i11;
                        int i19 = i5;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i19);
                        scrollView.setFillViewport(i19);
                        scrollView.addView(linearLayoutM51m7);
                        linearLayoutM54p.addView(scrollView, new LinearLayout.LayoutParams(-1, i18, 1.0f));
                        Dialog[] dialogArr = new Dialog[i19];
                        C0280a c0280aM34b0 = AbstractC0009j.m34b0(calendarProvider, "关闭", null);
                        c0280aM34b0.setGravity(17);
                        c0280aM34b0.setTextColor(-7035976);
                        c0280aM34b0.setOnClickListener(new ViewOnClickListenerC0126d(i18, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(calendarProvider, 48));
                        layoutParams2.setMargins(AbstractC0009j.m56r(calendarProvider, 12), i18, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        linearLayoutM54p.addView(c0280aM34b0, layoutParams2);
                        dialogArr[i18] = AbstractC0009j.m27W(calendarProvider, linearLayoutM54p);
                        return;
                    case 6:
                        int i110 = CalendarProvider.f535u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.m281g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i111 = CalendarProvider.f535u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        this.f542g = c0280aM15K;
        AbstractC0009j.m31a(linearLayoutM51m2, c0280aM15K, 10, 4);
        AbstractC0009j.m31a(linearLayoutM51m2, AbstractC0009j.m24T(this, "母包"), 28, 4);
        LinearLayout linearLayoutM47i2 = AbstractC0009j.m47i(this, 8);
        C0280a c0280aM34b0 = AbstractC0009j.m34b0(this, "查看配置 JSON", EnumC0281b.f645f);
        final int i5 = 3;
        c0280aM34b0.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CalendarProvider f275b;

            {
                this.f275b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6;
                int i7;
                int i8 = i5;
                int i9 = 1;
                CalendarProvider calendarProvider = this.f275b;
                switch (i8) {
                    case 0:
                        int i10 = CalendarProvider.f535u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        C0230b c0230b = calendarProvider.f554s;
                        if (c0230b == null || calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, null);
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0138p(calendarProvider, c0230b, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, "正在读取配置…");
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0136n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i11 = CalendarProvider.f535u;
                        calendarProvider.m279e();
                        return;
                    case 5:
                        C0230b c0230b2 = calendarProvider.f554s;
                        if (c0230b2 == null) {
                            calendarProvider.m281g("请先选择 APK");
                            return;
                        }
                        List list = c0230b2.f472i;
                        if (list.isEmpty()) {
                            calendarProvider.m281g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i12 = 0;
                        final C0038e c0038e2 = new C0038e(calendarProvider, new C0134l(calendarProvider, c0230b2, i9), new C0134l(calendarProvider, c0230b2, i12));
                        Activity activity = (Activity) c0038e2.f102a;
                        String str = c0230b2.f466c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<C0229a> listM491m0 = AbstractC0438g.m491m0(list, new C0131i(new C0130h(0), 0));
                        LinearLayout linearLayoutM54p = AbstractC0009j.m54p(calendarProvider);
                        linearLayoutM54p.addView(AbstractC0009j.m26V(calendarProvider));
                        LinearLayout linearLayoutM51m6 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m6.setPadding(AbstractC0009j.m56r(calendarProvider, 20), 0, AbstractC0009j.m56r(calendarProvider, 20), AbstractC0009j.m56r(calendarProvider, 12));
                        int i13 = -460036;
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM491m0.size();
                        if (listM491m0.isEmpty()) {
                            i6 = 1;
                            i7 = 0;
                        } else {
                            int i14 = 0;
                            for (C0229a c0229a : listM491m0) {
                                int i15 = i9;
                                if (c0229a.f462b && c0229a.f463c && (i14 = i14 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i9 = i15;
                            }
                            i6 = i9;
                            i7 = i14;
                        }
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i7 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutM54p.addView(linearLayoutM51m6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM51m7 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m7.setPadding(AbstractC0009j.m56r(calendarProvider, 12), 0, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        Iterator it = listM491m0.iterator();
                        while (it.hasNext()) {
                            final C0229a c0229a2 = (C0229a) it.next();
                            boolean z2 = c0229a2.f462b;
                            String str2 = c0229a2.f461a;
                            boolean z3 = c0229a2.f463c;
                            int i16 = (z2 && z3) ? i6 : i12;
                            C0129g c0129g = (z2 && z3) ? new C0129g("可启动", -11870592, -15445203) : !z3 ? new C0129g("已禁用", -278748, -9355502) : new C0129g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutM47i3 = AbstractC0009j.m47i(calendarProvider, 14);
                            LinearLayout linearLayoutM23S4 = AbstractC0009j.m23S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, AbstractC0293k.m314l0(str2));
                            TextView textViewM38d5 = AbstractC0009j.m38d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i13, 16);
                            textViewM38d5.setMaxLines(i6);
                            textViewM38d5.setEllipsize(TextUtils.TruncateAt.END);
                            AbstractC0009j.m35c(linearLayoutM23S4, textViewM38d5, 0);
                            TextView textViewM38d6 = AbstractC0009j.m38d0(activity, c0129g.f267a, 11.0f, c0129g.f268b, 16);
                            Iterator it2 = it;
                            textViewM38d6.setPadding(AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3), AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3));
                            textViewM38d6.setBackground(AbstractC0009j.m22R(activity, c0129g.f269c, 6.0f, null, 12));
                            linearLayoutM23S4.addView(textViewM38d6);
                            final int i17 = 0;
                            AbstractC0009j.m31a(linearLayoutM47i3, linearLayoutM23S4, 0, 6);
                            TextView textViewM38d7 = AbstractC0009j.m38d0(activity, str2, 12.0f, -7035976, 24);
                            textViewM38d7.setTextIsSelectable(true);
                            AbstractC0009j.m31a(linearLayoutM47i3, textViewM38d7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewM52n = AbstractC0009j.m52n(activity, "复制", false, EnumC0281b.f648i);
                            viewM52n.setOnClickListener(new ViewOnClickListenerC0127e(c0038e2, c0229a2, i17));
                            linearLayout.addView(viewM52n);
                            C0280a c0280aM52n = AbstractC0009j.m52n(activity, "启动", true, EnumC0281b.f644e);
                            final boolean z4 = i16;
                            c0280aM52n.setEnabled(z4);
                            c0280aM52n.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i17) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, AbstractC0009j.m56r(calendarProvider, 40));
                            layoutParams.leftMargin = AbstractC0009j.m56r(calendarProvider, 4);
                            linearLayout.addView(c0280aM52n, layoutParams);
                            AbstractC0009j.m31a(linearLayoutM47i3, linearLayout, 12, 4);
                            final int i18 = 1;
                            linearLayoutM47i3.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i18) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            AbstractC0009j.m31a(linearLayoutM51m7, linearLayoutM47i3, 0, 2);
                            i6 = 1;
                            i12 = 0;
                            it = it2;
                            i13 = -460036;
                        }
                        int i19 = i12;
                        int i110 = i6;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i110);
                        scrollView.setFillViewport(i110);
                        scrollView.addView(linearLayoutM51m7);
                        linearLayoutM54p.addView(scrollView, new LinearLayout.LayoutParams(-1, i19, 1.0f));
                        Dialog[] dialogArr = new Dialog[i110];
                        C0280a c0280aM34b1 = AbstractC0009j.m34b0(calendarProvider, "关闭", null);
                        c0280aM34b1.setGravity(17);
                        c0280aM34b1.setTextColor(-7035976);
                        c0280aM34b1.setOnClickListener(new ViewOnClickListenerC0126d(i19, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(calendarProvider, 48));
                        layoutParams2.setMargins(AbstractC0009j.m56r(calendarProvider, 12), i19, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        linearLayoutM54p.addView(c0280aM34b1, layoutParams2);
                        dialogArr[i19] = AbstractC0009j.m27W(calendarProvider, linearLayoutM54p);
                        return;
                    case 6:
                        int i111 = CalendarProvider.f535u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.m281g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i112 = CalendarProvider.f535u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        this.f544i = c0280aM34b0;
        C0280a c0280aM34b1 = AbstractC0009j.m34b0(this, "输出子包到下载", EnumC0281b.f643d);
        final int i6 = 4;
        c0280aM34b1.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CalendarProvider f275b;

            {
                this.f275b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7;
                int i8;
                int i9 = i6;
                int i10 = 1;
                CalendarProvider calendarProvider = this.f275b;
                switch (i9) {
                    case 0:
                        int i11 = CalendarProvider.f535u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        C0230b c0230b = calendarProvider.f554s;
                        if (c0230b == null || calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, null);
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0138p(calendarProvider, c0230b, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, "正在读取配置…");
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0136n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i12 = CalendarProvider.f535u;
                        calendarProvider.m279e();
                        return;
                    case 5:
                        C0230b c0230b2 = calendarProvider.f554s;
                        if (c0230b2 == null) {
                            calendarProvider.m281g("请先选择 APK");
                            return;
                        }
                        List list = c0230b2.f472i;
                        if (list.isEmpty()) {
                            calendarProvider.m281g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i13 = 0;
                        final C0038e c0038e2 = new C0038e(calendarProvider, new C0134l(calendarProvider, c0230b2, i10), new C0134l(calendarProvider, c0230b2, i13));
                        Activity activity = (Activity) c0038e2.f102a;
                        String str = c0230b2.f466c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<C0229a> listM491m0 = AbstractC0438g.m491m0(list, new C0131i(new C0130h(0), 0));
                        LinearLayout linearLayoutM54p = AbstractC0009j.m54p(calendarProvider);
                        linearLayoutM54p.addView(AbstractC0009j.m26V(calendarProvider));
                        LinearLayout linearLayoutM51m6 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m6.setPadding(AbstractC0009j.m56r(calendarProvider, 20), 0, AbstractC0009j.m56r(calendarProvider, 20), AbstractC0009j.m56r(calendarProvider, 12));
                        int i14 = -460036;
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM491m0.size();
                        if (listM491m0.isEmpty()) {
                            i7 = 1;
                            i8 = 0;
                        } else {
                            int i15 = 0;
                            for (C0229a c0229a : listM491m0) {
                                int i16 = i10;
                                if (c0229a.f462b && c0229a.f463c && (i15 = i15 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i10 = i16;
                            }
                            i7 = i10;
                            i8 = i15;
                        }
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i8 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutM54p.addView(linearLayoutM51m6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM51m7 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m7.setPadding(AbstractC0009j.m56r(calendarProvider, 12), 0, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        Iterator it = listM491m0.iterator();
                        while (it.hasNext()) {
                            final C0229a c0229a2 = (C0229a) it.next();
                            boolean z2 = c0229a2.f462b;
                            String str2 = c0229a2.f461a;
                            boolean z3 = c0229a2.f463c;
                            int i17 = (z2 && z3) ? i7 : i13;
                            C0129g c0129g = (z2 && z3) ? new C0129g("可启动", -11870592, -15445203) : !z3 ? new C0129g("已禁用", -278748, -9355502) : new C0129g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutM47i3 = AbstractC0009j.m47i(calendarProvider, 14);
                            LinearLayout linearLayoutM23S4 = AbstractC0009j.m23S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, AbstractC0293k.m314l0(str2));
                            TextView textViewM38d5 = AbstractC0009j.m38d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i14, 16);
                            textViewM38d5.setMaxLines(i7);
                            textViewM38d5.setEllipsize(TextUtils.TruncateAt.END);
                            AbstractC0009j.m35c(linearLayoutM23S4, textViewM38d5, 0);
                            TextView textViewM38d6 = AbstractC0009j.m38d0(activity, c0129g.f267a, 11.0f, c0129g.f268b, 16);
                            Iterator it2 = it;
                            textViewM38d6.setPadding(AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3), AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3));
                            textViewM38d6.setBackground(AbstractC0009j.m22R(activity, c0129g.f269c, 6.0f, null, 12));
                            linearLayoutM23S4.addView(textViewM38d6);
                            final int i18 = 0;
                            AbstractC0009j.m31a(linearLayoutM47i3, linearLayoutM23S4, 0, 6);
                            TextView textViewM38d7 = AbstractC0009j.m38d0(activity, str2, 12.0f, -7035976, 24);
                            textViewM38d7.setTextIsSelectable(true);
                            AbstractC0009j.m31a(linearLayoutM47i3, textViewM38d7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewM52n = AbstractC0009j.m52n(activity, "复制", false, EnumC0281b.f648i);
                            viewM52n.setOnClickListener(new ViewOnClickListenerC0127e(c0038e2, c0229a2, i18));
                            linearLayout.addView(viewM52n);
                            C0280a c0280aM52n = AbstractC0009j.m52n(activity, "启动", true, EnumC0281b.f644e);
                            final boolean z4 = i17;
                            c0280aM52n.setEnabled(z4);
                            c0280aM52n.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i18) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, AbstractC0009j.m56r(calendarProvider, 40));
                            layoutParams.leftMargin = AbstractC0009j.m56r(calendarProvider, 4);
                            linearLayout.addView(c0280aM52n, layoutParams);
                            AbstractC0009j.m31a(linearLayoutM47i3, linearLayout, 12, 4);
                            final int i19 = 1;
                            linearLayoutM47i3.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i19) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            AbstractC0009j.m31a(linearLayoutM51m7, linearLayoutM47i3, 0, 2);
                            i7 = 1;
                            i13 = 0;
                            it = it2;
                            i14 = -460036;
                        }
                        int i110 = i13;
                        int i111 = i7;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i111);
                        scrollView.setFillViewport(i111);
                        scrollView.addView(linearLayoutM51m7);
                        linearLayoutM54p.addView(scrollView, new LinearLayout.LayoutParams(-1, i110, 1.0f));
                        Dialog[] dialogArr = new Dialog[i111];
                        C0280a c0280aM34b2 = AbstractC0009j.m34b0(calendarProvider, "关闭", null);
                        c0280aM34b2.setGravity(17);
                        c0280aM34b2.setTextColor(-7035976);
                        c0280aM34b2.setOnClickListener(new ViewOnClickListenerC0126d(i110, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(calendarProvider, 48));
                        layoutParams2.setMargins(AbstractC0009j.m56r(calendarProvider, 12), i110, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        linearLayoutM54p.addView(c0280aM34b2, layoutParams2);
                        dialogArr[i110] = AbstractC0009j.m27W(calendarProvider, linearLayoutM54p);
                        return;
                    case 6:
                        int i112 = CalendarProvider.f535u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.m281g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i113 = CalendarProvider.f535u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        this.f545j = c0280aM34b1;
        C0280a c0280a = this.f544i;
        if (c0280a == null) {
            AbstractC0175g.m139c("viewConfigButton");
            throw null;
        }
        AbstractC0009j.m31a(linearLayoutM47i2, c0280a, 0, 6);
        View viewM55q = AbstractC0009j.m55q(this);
        AbstractC0009j.m25U(viewM55q, 12, 0, 12, 0, 10);
        AbstractC0009j.m31a(linearLayoutM47i2, viewM55q, 0, 6);
        C0280a c0280a2 = this.f545j;
        if (c0280a2 == null) {
            AbstractC0175g.m139c("exportChildButton");
            throw null;
        }
        AbstractC0009j.m31a(linearLayoutM47i2, c0280a2, 0, 6);
        AbstractC0009j.m31a(linearLayoutM51m2, linearLayoutM47i2, 10, 4);
        AbstractC0009j.m31a(linearLayoutM51m2, AbstractC0009j.m24T(this, "工具"), 28, 4);
        LinearLayout linearLayoutM47i3 = AbstractC0009j.m47i(this, 8);
        C0280a c0280aM34b2 = AbstractC0009j.m34b0(this, "选择 Activity 启动", EnumC0281b.f644e);
        c0280aM34b2.setEnabled(false);
        final int i7 = 5;
        c0280aM34b2.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CalendarProvider f275b;

            {
                this.f275b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8;
                int i9;
                int i10 = i7;
                int i11 = 1;
                CalendarProvider calendarProvider = this.f275b;
                switch (i10) {
                    case 0:
                        int i12 = CalendarProvider.f535u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        C0230b c0230b = calendarProvider.f554s;
                        if (c0230b == null || calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, null);
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0138p(calendarProvider, c0230b, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, "正在读取配置…");
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0136n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i13 = CalendarProvider.f535u;
                        calendarProvider.m279e();
                        return;
                    case 5:
                        C0230b c0230b2 = calendarProvider.f554s;
                        if (c0230b2 == null) {
                            calendarProvider.m281g("请先选择 APK");
                            return;
                        }
                        List list = c0230b2.f472i;
                        if (list.isEmpty()) {
                            calendarProvider.m281g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i14 = 0;
                        final C0038e c0038e2 = new C0038e(calendarProvider, new C0134l(calendarProvider, c0230b2, i11), new C0134l(calendarProvider, c0230b2, i14));
                        Activity activity = (Activity) c0038e2.f102a;
                        String str = c0230b2.f466c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<C0229a> listM491m0 = AbstractC0438g.m491m0(list, new C0131i(new C0130h(0), 0));
                        LinearLayout linearLayoutM54p = AbstractC0009j.m54p(calendarProvider);
                        linearLayoutM54p.addView(AbstractC0009j.m26V(calendarProvider));
                        LinearLayout linearLayoutM51m6 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m6.setPadding(AbstractC0009j.m56r(calendarProvider, 20), 0, AbstractC0009j.m56r(calendarProvider, 20), AbstractC0009j.m56r(calendarProvider, 12));
                        int i15 = -460036;
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM491m0.size();
                        if (listM491m0.isEmpty()) {
                            i8 = 1;
                            i9 = 0;
                        } else {
                            int i16 = 0;
                            for (C0229a c0229a : listM491m0) {
                                int i17 = i11;
                                if (c0229a.f462b && c0229a.f463c && (i16 = i16 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i11 = i17;
                            }
                            i8 = i11;
                            i9 = i16;
                        }
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i9 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutM54p.addView(linearLayoutM51m6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM51m7 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m7.setPadding(AbstractC0009j.m56r(calendarProvider, 12), 0, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        Iterator it = listM491m0.iterator();
                        while (it.hasNext()) {
                            final C0229a c0229a2 = (C0229a) it.next();
                            boolean z2 = c0229a2.f462b;
                            String str2 = c0229a2.f461a;
                            boolean z3 = c0229a2.f463c;
                            int i18 = (z2 && z3) ? i8 : i14;
                            C0129g c0129g = (z2 && z3) ? new C0129g("可启动", -11870592, -15445203) : !z3 ? new C0129g("已禁用", -278748, -9355502) : new C0129g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutM47i4 = AbstractC0009j.m47i(calendarProvider, 14);
                            LinearLayout linearLayoutM23S4 = AbstractC0009j.m23S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, AbstractC0293k.m314l0(str2));
                            TextView textViewM38d5 = AbstractC0009j.m38d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i15, 16);
                            textViewM38d5.setMaxLines(i8);
                            textViewM38d5.setEllipsize(TextUtils.TruncateAt.END);
                            AbstractC0009j.m35c(linearLayoutM23S4, textViewM38d5, 0);
                            TextView textViewM38d6 = AbstractC0009j.m38d0(activity, c0129g.f267a, 11.0f, c0129g.f268b, 16);
                            Iterator it2 = it;
                            textViewM38d6.setPadding(AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3), AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3));
                            textViewM38d6.setBackground(AbstractC0009j.m22R(activity, c0129g.f269c, 6.0f, null, 12));
                            linearLayoutM23S4.addView(textViewM38d6);
                            final int i19 = 0;
                            AbstractC0009j.m31a(linearLayoutM47i4, linearLayoutM23S4, 0, 6);
                            TextView textViewM38d7 = AbstractC0009j.m38d0(activity, str2, 12.0f, -7035976, 24);
                            textViewM38d7.setTextIsSelectable(true);
                            AbstractC0009j.m31a(linearLayoutM47i4, textViewM38d7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewM52n = AbstractC0009j.m52n(activity, "复制", false, EnumC0281b.f648i);
                            viewM52n.setOnClickListener(new ViewOnClickListenerC0127e(c0038e2, c0229a2, i19));
                            linearLayout.addView(viewM52n);
                            C0280a c0280aM52n = AbstractC0009j.m52n(activity, "启动", true, EnumC0281b.f644e);
                            final boolean z4 = i18;
                            c0280aM52n.setEnabled(z4);
                            c0280aM52n.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i19) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, AbstractC0009j.m56r(calendarProvider, 40));
                            layoutParams.leftMargin = AbstractC0009j.m56r(calendarProvider, 4);
                            linearLayout.addView(c0280aM52n, layoutParams);
                            AbstractC0009j.m31a(linearLayoutM47i4, linearLayout, 12, 4);
                            final int i110 = 1;
                            linearLayoutM47i4.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i110) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            AbstractC0009j.m31a(linearLayoutM51m7, linearLayoutM47i4, 0, 2);
                            i8 = 1;
                            i14 = 0;
                            it = it2;
                            i15 = -460036;
                        }
                        int i111 = i14;
                        int i112 = i8;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i112);
                        scrollView.setFillViewport(i112);
                        scrollView.addView(linearLayoutM51m7);
                        linearLayoutM54p.addView(scrollView, new LinearLayout.LayoutParams(-1, i111, 1.0f));
                        Dialog[] dialogArr = new Dialog[i112];
                        C0280a c0280aM34b3 = AbstractC0009j.m34b0(calendarProvider, "关闭", null);
                        c0280aM34b3.setGravity(17);
                        c0280aM34b3.setTextColor(-7035976);
                        c0280aM34b3.setOnClickListener(new ViewOnClickListenerC0126d(i111, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(calendarProvider, 48));
                        layoutParams2.setMargins(AbstractC0009j.m56r(calendarProvider, 12), i111, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        linearLayoutM54p.addView(c0280aM34b3, layoutParams2);
                        dialogArr[i111] = AbstractC0009j.m27W(calendarProvider, linearLayoutM54p);
                        return;
                    case 6:
                        int i113 = CalendarProvider.f535u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.m281g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i114 = CalendarProvider.f535u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        this.f543h = c0280aM34b2;
        AbstractC0009j.m31a(linearLayoutM47i3, c0280aM34b2, 0, 6);
        View viewM55q2 = AbstractC0009j.m55q(this);
        AbstractC0009j.m25U(viewM55q2, 12, 0, 12, 0, 10);
        AbstractC0009j.m31a(linearLayoutM47i3, viewM55q2, 0, 6);
        C0280a c0280aM34b3 = AbstractC0009j.m34b0(this, "打开无障碍设置", EnumC0281b.f647h);
        final int i8 = 6;
        c0280aM34b3.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CalendarProvider f275b;

            {
                this.f275b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9;
                int i10;
                int i11 = i8;
                int i12 = 1;
                CalendarProvider calendarProvider = this.f275b;
                switch (i11) {
                    case 0:
                        int i13 = CalendarProvider.f535u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        C0230b c0230b = calendarProvider.f554s;
                        if (c0230b == null || calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, null);
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0138p(calendarProvider, c0230b, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, "正在读取配置…");
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0136n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i14 = CalendarProvider.f535u;
                        calendarProvider.m279e();
                        return;
                    case 5:
                        C0230b c0230b2 = calendarProvider.f554s;
                        if (c0230b2 == null) {
                            calendarProvider.m281g("请先选择 APK");
                            return;
                        }
                        List list = c0230b2.f472i;
                        if (list.isEmpty()) {
                            calendarProvider.m281g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i15 = 0;
                        final C0038e c0038e2 = new C0038e(calendarProvider, new C0134l(calendarProvider, c0230b2, i12), new C0134l(calendarProvider, c0230b2, i15));
                        Activity activity = (Activity) c0038e2.f102a;
                        String str = c0230b2.f466c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<C0229a> listM491m0 = AbstractC0438g.m491m0(list, new C0131i(new C0130h(0), 0));
                        LinearLayout linearLayoutM54p = AbstractC0009j.m54p(calendarProvider);
                        linearLayoutM54p.addView(AbstractC0009j.m26V(calendarProvider));
                        LinearLayout linearLayoutM51m6 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m6.setPadding(AbstractC0009j.m56r(calendarProvider, 20), 0, AbstractC0009j.m56r(calendarProvider, 20), AbstractC0009j.m56r(calendarProvider, 12));
                        int i16 = -460036;
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM491m0.size();
                        if (listM491m0.isEmpty()) {
                            i9 = 1;
                            i10 = 0;
                        } else {
                            int i17 = 0;
                            for (C0229a c0229a : listM491m0) {
                                int i18 = i12;
                                if (c0229a.f462b && c0229a.f463c && (i17 = i17 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i12 = i18;
                            }
                            i9 = i12;
                            i10 = i17;
                        }
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i10 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutM54p.addView(linearLayoutM51m6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM51m7 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m7.setPadding(AbstractC0009j.m56r(calendarProvider, 12), 0, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        Iterator it = listM491m0.iterator();
                        while (it.hasNext()) {
                            final C0229a c0229a2 = (C0229a) it.next();
                            boolean z2 = c0229a2.f462b;
                            String str2 = c0229a2.f461a;
                            boolean z3 = c0229a2.f463c;
                            int i19 = (z2 && z3) ? i9 : i15;
                            C0129g c0129g = (z2 && z3) ? new C0129g("可启动", -11870592, -15445203) : !z3 ? new C0129g("已禁用", -278748, -9355502) : new C0129g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutM47i4 = AbstractC0009j.m47i(calendarProvider, 14);
                            LinearLayout linearLayoutM23S4 = AbstractC0009j.m23S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, AbstractC0293k.m314l0(str2));
                            TextView textViewM38d5 = AbstractC0009j.m38d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i16, 16);
                            textViewM38d5.setMaxLines(i9);
                            textViewM38d5.setEllipsize(TextUtils.TruncateAt.END);
                            AbstractC0009j.m35c(linearLayoutM23S4, textViewM38d5, 0);
                            TextView textViewM38d6 = AbstractC0009j.m38d0(activity, c0129g.f267a, 11.0f, c0129g.f268b, 16);
                            Iterator it2 = it;
                            textViewM38d6.setPadding(AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3), AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3));
                            textViewM38d6.setBackground(AbstractC0009j.m22R(activity, c0129g.f269c, 6.0f, null, 12));
                            linearLayoutM23S4.addView(textViewM38d6);
                            final int i110 = 0;
                            AbstractC0009j.m31a(linearLayoutM47i4, linearLayoutM23S4, 0, 6);
                            TextView textViewM38d7 = AbstractC0009j.m38d0(activity, str2, 12.0f, -7035976, 24);
                            textViewM38d7.setTextIsSelectable(true);
                            AbstractC0009j.m31a(linearLayoutM47i4, textViewM38d7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewM52n = AbstractC0009j.m52n(activity, "复制", false, EnumC0281b.f648i);
                            viewM52n.setOnClickListener(new ViewOnClickListenerC0127e(c0038e2, c0229a2, i110));
                            linearLayout.addView(viewM52n);
                            C0280a c0280aM52n = AbstractC0009j.m52n(activity, "启动", true, EnumC0281b.f644e);
                            final boolean z4 = i19;
                            c0280aM52n.setEnabled(z4);
                            c0280aM52n.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i110) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, AbstractC0009j.m56r(calendarProvider, 40));
                            layoutParams.leftMargin = AbstractC0009j.m56r(calendarProvider, 4);
                            linearLayout.addView(c0280aM52n, layoutParams);
                            AbstractC0009j.m31a(linearLayoutM47i4, linearLayout, 12, 4);
                            final int i111 = 1;
                            linearLayoutM47i4.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i111) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            AbstractC0009j.m31a(linearLayoutM51m7, linearLayoutM47i4, 0, 2);
                            i9 = 1;
                            i15 = 0;
                            it = it2;
                            i16 = -460036;
                        }
                        int i112 = i15;
                        int i113 = i9;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i113);
                        scrollView.setFillViewport(i113);
                        scrollView.addView(linearLayoutM51m7);
                        linearLayoutM54p.addView(scrollView, new LinearLayout.LayoutParams(-1, i112, 1.0f));
                        Dialog[] dialogArr = new Dialog[i113];
                        C0280a c0280aM34b4 = AbstractC0009j.m34b0(calendarProvider, "关闭", null);
                        c0280aM34b4.setGravity(17);
                        c0280aM34b4.setTextColor(-7035976);
                        c0280aM34b4.setOnClickListener(new ViewOnClickListenerC0126d(i112, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(calendarProvider, 48));
                        layoutParams2.setMargins(AbstractC0009j.m56r(calendarProvider, 12), i112, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        linearLayoutM54p.addView(c0280aM34b4, layoutParams2);
                        dialogArr[i112] = AbstractC0009j.m27W(calendarProvider, linearLayoutM54p);
                        return;
                    case 6:
                        int i114 = CalendarProvider.f535u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.m281g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i115 = CalendarProvider.f535u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        AbstractC0009j.m31a(linearLayoutM47i3, c0280aM34b3, 0, 6);
        View viewM55q3 = AbstractC0009j.m55q(this);
        AbstractC0009j.m25U(viewM55q3, 12, 0, 12, 0, 10);
        AbstractC0009j.m31a(linearLayoutM47i3, viewM55q3, 0, 6);
        C0280a c0280aM34b4 = AbstractC0009j.m34b0(this, "统计上报调试", EnumC0281b.f646g);
        final int i9 = 7;
        c0280aM34b4.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ CalendarProvider f275b;

            {
                this.f275b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10;
                int i11;
                int i12 = i9;
                int i13 = 1;
                CalendarProvider calendarProvider = this.f275b;
                switch (i12) {
                    case 0:
                        int i14 = CalendarProvider.f535u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        C0230b c0230b = calendarProvider.f554s;
                        if (c0230b == null || calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, null);
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0138p(calendarProvider, c0230b, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f539d.m77b() || calendarProvider.f555t) {
                            return;
                        }
                        calendarProvider.m280f(true, "正在读取配置…");
                        AbstractC0359x.m405i(calendarProvider.f536a, new C0136n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i15 = CalendarProvider.f535u;
                        calendarProvider.m279e();
                        return;
                    case 5:
                        C0230b c0230b2 = calendarProvider.f554s;
                        if (c0230b2 == null) {
                            calendarProvider.m281g("请先选择 APK");
                            return;
                        }
                        List list = c0230b2.f472i;
                        if (list.isEmpty()) {
                            calendarProvider.m281g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i16 = 0;
                        final C0038e c0038e2 = new C0038e(calendarProvider, new C0134l(calendarProvider, c0230b2, i13), new C0134l(calendarProvider, c0230b2, i16));
                        Activity activity = (Activity) c0038e2.f102a;
                        String str = c0230b2.f466c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<C0229a> listM491m0 = AbstractC0438g.m491m0(list, new C0131i(new C0130h(0), 0));
                        LinearLayout linearLayoutM54p = AbstractC0009j.m54p(calendarProvider);
                        linearLayoutM54p.addView(AbstractC0009j.m26V(calendarProvider));
                        LinearLayout linearLayoutM51m6 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m6.setPadding(AbstractC0009j.m56r(calendarProvider, 20), 0, AbstractC0009j.m56r(calendarProvider, 20), AbstractC0009j.m56r(calendarProvider, 12));
                        int i17 = -460036;
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM491m0.size();
                        if (listM491m0.isEmpty()) {
                            i10 = 1;
                            i11 = 0;
                        } else {
                            int i18 = 0;
                            for (C0229a c0229a : listM491m0) {
                                int i19 = i13;
                                if (c0229a.f462b && c0229a.f463c && (i18 = i18 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i13 = i19;
                            }
                            i10 = i13;
                            i11 = i18;
                        }
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i11 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        AbstractC0009j.m31a(linearLayoutM51m6, AbstractC0009j.m38d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutM54p.addView(linearLayoutM51m6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM51m7 = AbstractC0009j.m51m(calendarProvider, 0, 3);
                        linearLayoutM51m7.setPadding(AbstractC0009j.m56r(calendarProvider, 12), 0, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        Iterator it = listM491m0.iterator();
                        while (it.hasNext()) {
                            final C0229a c0229a2 = (C0229a) it.next();
                            boolean z2 = c0229a2.f462b;
                            String str2 = c0229a2.f461a;
                            boolean z3 = c0229a2.f463c;
                            int i110 = (z2 && z3) ? i10 : i16;
                            C0129g c0129g = (z2 && z3) ? new C0129g("可启动", -11870592, -15445203) : !z3 ? new C0129g("已禁用", -278748, -9355502) : new C0129g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutM47i4 = AbstractC0009j.m47i(calendarProvider, 14);
                            LinearLayout linearLayoutM23S4 = AbstractC0009j.m23S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, AbstractC0293k.m314l0(str2));
                            TextView textViewM38d5 = AbstractC0009j.m38d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i17, 16);
                            textViewM38d5.setMaxLines(i10);
                            textViewM38d5.setEllipsize(TextUtils.TruncateAt.END);
                            AbstractC0009j.m35c(linearLayoutM23S4, textViewM38d5, 0);
                            TextView textViewM38d6 = AbstractC0009j.m38d0(activity, c0129g.f267a, 11.0f, c0129g.f268b, 16);
                            Iterator it2 = it;
                            textViewM38d6.setPadding(AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3), AbstractC0009j.m56r(calendarProvider, 10), AbstractC0009j.m56r(calendarProvider, 3));
                            textViewM38d6.setBackground(AbstractC0009j.m22R(activity, c0129g.f269c, 6.0f, null, 12));
                            linearLayoutM23S4.addView(textViewM38d6);
                            final int i111 = 0;
                            AbstractC0009j.m31a(linearLayoutM47i4, linearLayoutM23S4, 0, 6);
                            TextView textViewM38d7 = AbstractC0009j.m38d0(activity, str2, 12.0f, -7035976, 24);
                            textViewM38d7.setTextIsSelectable(true);
                            AbstractC0009j.m31a(linearLayoutM47i4, textViewM38d7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewM52n = AbstractC0009j.m52n(activity, "复制", false, EnumC0281b.f648i);
                            viewM52n.setOnClickListener(new ViewOnClickListenerC0127e(c0038e2, c0229a2, i111));
                            linearLayout.addView(viewM52n);
                            C0280a c0280aM52n = AbstractC0009j.m52n(activity, "启动", true, EnumC0281b.f644e);
                            final boolean z4 = i110;
                            c0280aM52n.setEnabled(z4);
                            c0280aM52n.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i111) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, AbstractC0009j.m56r(calendarProvider, 40));
                            layoutParams.leftMargin = AbstractC0009j.m56r(calendarProvider, 4);
                            linearLayout.addView(c0280aM52n, layoutParams);
                            AbstractC0009j.m31a(linearLayoutM47i4, linearLayout, 12, 4);
                            final int i112 = 1;
                            linearLayoutM47i4.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i112) {
                                        case 0:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((C0134l) c0038e2.f103b).mo1l(c0229a2);
                                            }
                                            break;
                                    }
                                }
                            });
                            AbstractC0009j.m31a(linearLayoutM51m7, linearLayoutM47i4, 0, 2);
                            i10 = 1;
                            i16 = 0;
                            it = it2;
                            i17 = -460036;
                        }
                        int i113 = i16;
                        int i114 = i10;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i114);
                        scrollView.setFillViewport(i114);
                        scrollView.addView(linearLayoutM51m7);
                        linearLayoutM54p.addView(scrollView, new LinearLayout.LayoutParams(-1, i113, 1.0f));
                        Dialog[] dialogArr = new Dialog[i114];
                        C0280a c0280aM34b5 = AbstractC0009j.m34b0(calendarProvider, "关闭", null);
                        c0280aM34b5.setGravity(17);
                        c0280aM34b5.setTextColor(-7035976);
                        c0280aM34b5.setOnClickListener(new ViewOnClickListenerC0126d(i113, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(calendarProvider, 48));
                        layoutParams2.setMargins(AbstractC0009j.m56r(calendarProvider, 12), i113, AbstractC0009j.m56r(calendarProvider, 12), AbstractC0009j.m56r(calendarProvider, 8));
                        linearLayoutM54p.addView(c0280aM34b5, layoutParams2);
                        dialogArr[i113] = AbstractC0009j.m27W(calendarProvider, linearLayoutM54p);
                        return;
                    case 6:
                        int i115 = CalendarProvider.f535u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.m281g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i116 = CalendarProvider.f535u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        AbstractC0009j.m31a(linearLayoutM47i3, c0280aM34b4, 0, 6);
        AbstractC0009j.m31a(linearLayoutM51m2, linearLayoutM47i3, 10, 4);
        TextView textViewM38d5 = AbstractC0009j.m38d0(this, "可查看母包配置 JSON，或将子包导出到系统下载目录。在 Activity 列表中可一键启动或复制组件名。安装权限需在系统设置中授予本应用。", 12.0f, -7035976, 24);
        textViewM38d5.setLineSpacing(AbstractC0009j.m57s(this, 2.0f), 1.0f);
        AbstractC0009j.m31a(linearLayoutM51m2, textViewM38d5, 16, 4);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setOverScrollMode(1);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(linearLayoutM51m2);
        linearLayoutM51m.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(linearLayoutM51m);
        AbstractC0009j.m41f(linearLayoutM51m);
        C0132j c0132j = (C0132j) this.f538c.getValue();
        c0132j.getClass();
        File file = new File(c0132j.f273a, "selected.apk");
        if (!file.isFile() || file.length() <= 0) {
            file = null;
        }
        if (file == null) {
            m278d(EnumC0139q.f293b, "尚未选择 APK，点下方按钮开始");
            return;
        }
        m280f(true, null);
        AbstractC0359x.m405i(this.f536a, new C0138p(this, file, null, 2), 3);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        AbstractC0359x.m398b(this.f536a);
        this.f539d.m79d();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (i2 != 7302) {
            return;
        }
        Integer numValueOf = iArr.length == 0 ? null : Integer.valueOf(iArr[0]);
        if (numValueOf != null && numValueOf.intValue() == 0) {
            m279e();
        } else {
            m277c(EnumC0139q.f296e, "需要存储权限才能写入系统下载目录");
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        AbstractC0009j.m43g(this);
        this.f539d.m80e();
        m282h();
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.f539d.m81f();
    }

    @Override // android.app.Activity
    public final void onStop() {
        C0024n c0024n = this.f539d;
        c0024n.m76a().f57l = false;
        C0198d c0198d = c0024n.f86f;
        if (c0198d != null) {
            AbstractC0359x.m398b(c0198d);
        }
        c0024n.f86f = null;
        super.onStop();
    }
}
