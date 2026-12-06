package net.cobalt.note.app;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlinx.coroutines.internal.C0198d;
import net.cobalt.note.app.SecureRepository;
import p000a.AbstractC0009j;
import p002b.C0013c;
import p003b0.C0038e;
import p014h.C0138p;
import p014h.ViewOnClickListenerC0127e;
import p018j0.AbstractC0175g;
import p021m.C0239a;
import p027p.C0266c;
import p027p.C0269f;
import p029q.C0280a;
import p029q.C0282c;
import p029q.EnumC0281b;
import p030q0.AbstractC0293k;
import p032r0.AbstractC0359x;
import p032r0.C0319f1;
import p032r0.C0322g1;
import p039v.C0423d;
import p040w.AbstractC0449r;
import p042z.InterfaceC0459d;

/* JADX INFO: loaded from: classes.dex */
public final class SecureRepository extends Activity {

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ int f571q = 0;

    /* JADX INFO: renamed from: b */
    public C0269f f573b;

    /* JADX INFO: renamed from: c */
    public C0038e f574c;

    /* JADX INFO: renamed from: d */
    public ProgressBar f575d;

    /* JADX INFO: renamed from: e */
    public EditText f576e;

    /* JADX INFO: renamed from: f */
    public EditText f577f;

    /* JADX INFO: renamed from: g */
    public EditText f578g;

    /* JADX INFO: renamed from: h */
    public TextView f579h;

    /* JADX INFO: renamed from: i */
    public TextView f580i;

    /* JADX INFO: renamed from: j */
    public TextView f581j;

    /* JADX INFO: renamed from: k */
    public TextView f582k;

    /* JADX INFO: renamed from: l */
    public C0280a f583l;

    /* JADX INFO: renamed from: m */
    public C0280a f584m;

    /* JADX INFO: renamed from: o */
    public C0319f1 f586o;

    /* JADX INFO: renamed from: p */
    public boolean f587p;

    /* JADX INFO: renamed from: a */
    public final C0198d f572a = AbstractC0359x.m397a(AbstractC0449r.m498c(new C0322g1(), C0239a.f480d));

    /* JADX INFO: renamed from: n */
    public final LinkedHashMap f585n = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m287a(TextView textView, String str, C0423d c0423d) {
        textView.setText(str);
        textView.setTextColor(((Number) c0423d.f878b).intValue());
        textView.setBackground(AbstractC0009j.m22R(this, ((Number) c0423d.f879c).intValue(), 6.0f, null, 12));
    }

    /* JADX INFO: renamed from: b */
    public final TextView m288b() {
        TextView textViewM38d0 = AbstractC0009j.m38d0(this, "", 13.0f, -7035976, 16);
        textViewM38d0.setPadding(AbstractC0009j.m56r(this, 12), AbstractC0009j.m56r(this, 6), AbstractC0009j.m56r(this, 12), AbstractC0009j.m56r(this, 6));
        textViewM38d0.setBackground(AbstractC0009j.m22R(this, -13418155, 6.0f, null, 12));
        return textViewM38d0;
    }

    /* JADX INFO: renamed from: c */
    public final C0280a m289c(String str, String str2) {
        C0280a c0280aM15K = AbstractC0009j.m15K(this, str);
        c0280aM15K.setTextSize(2, 14.0f);
        c0280aM15K.setLayoutParams(new LinearLayout.LayoutParams(0, AbstractC0009j.m56r(this, 48), 1.0f));
        c0280aM15K.setOnClickListener(new ViewOnClickListenerC0127e(this, str2, 1));
        this.f585n.put(str2, c0280aM15K);
        return c0280aM15K;
    }

    /* JADX INFO: renamed from: d */
    public final void m290d() {
        C0269f c0269f = this.f573b;
        if (c0269f == null) {
            AbstractC0175g.m139c("statsReporter");
            throw null;
        }
        C0266c c0266cM306b = c0269f.m306b();
        EditText editText = this.f576e;
        if (editText == null) {
            AbstractC0175g.m139c("apiUrlInput");
            throw null;
        }
        if (!editText.hasFocus()) {
            EditText editText2 = this.f576e;
            if (editText2 == null) {
                AbstractC0175g.m139c("apiUrlInput");
                throw null;
            }
            editText2.setText(c0266cM306b.f617a);
        }
        EditText editText3 = this.f577f;
        if (editText3 == null) {
            AbstractC0175g.m139c("jobIdInput");
            throw null;
        }
        if (!editText3.hasFocus()) {
            EditText editText4 = this.f577f;
            if (editText4 == null) {
                AbstractC0175g.m139c("jobIdInput");
                throw null;
            }
            editText4.setText(c0266cM306b.f618b);
        }
        EditText editText5 = this.f578g;
        if (editText5 == null) {
            AbstractC0175g.m139c("jobNameInput");
            throw null;
        }
        if (!editText5.hasFocus()) {
            EditText editText6 = this.f578g;
            if (editText6 == null) {
                AbstractC0175g.m139c("jobNameInput");
                throw null;
            }
            editText6.setText(c0266cM306b.f619c);
        }
        m291e();
    }

    /* JADX INFO: renamed from: e */
    public final void m291e() {
        C0269f c0269f = this.f573b;
        if (c0269f == null) {
            AbstractC0175g.m139c("statsReporter");
            throw null;
        }
        C0266c c0266cM306b = c0269f.m306b();
        int i2 = c0266cM306b.f623g;
        int i3 = c0266cM306b.f622f;
        boolean z2 = c0266cM306b.f621e;
        TextView textView = this.f579h;
        if (textView == null) {
            AbstractC0175g.m139c("deviceIdView");
            throw null;
        }
        textView.setText(c0266cM306b.f620d);
        TextView textView2 = this.f580i;
        if (textView2 == null) {
            AbstractC0175g.m139c("shellOpenedView");
            throw null;
        }
        m287a(textView2, "首次启动 ".concat(z2 ? "已上报" : "未上报"), z2 ? new C0423d(-11870592, -15445203) : new C0423d(-278748, -9355502));
        TextView textView3 = this.f581j;
        if (textView3 == null) {
            AbstractC0175g.m139c("outboxView");
            throw null;
        }
        m287a(textView3, "待发送 " + i3, i3 > 0 ? new C0423d(-278748, -9355502) : new C0423d(-11870592, -15445203));
        TextView textView4 = this.f582k;
        if (textView4 == null) {
            AbstractC0175g.m139c("failedView");
            throw null;
        }
        m287a(textView4, "失败 " + i2, i2 > 0 ? new C0423d(-1096636, -8446691) : new C0423d(-7035976, -13418155));
        m293g();
    }

    /* JADX INFO: renamed from: f */
    public final void m292f(String str) {
        Toast.makeText(this, str, 0).show();
    }

    /* JADX INFO: renamed from: g */
    public final void m293g() {
        if (this.f576e == null) {
            return;
        }
        C0269f c0269f = this.f573b;
        if (c0269f == null) {
            AbstractC0175g.m139c("statsReporter");
            throw null;
        }
        C0266c c0266cM306b = c0269f.m306b();
        boolean z2 = false;
        boolean z3 = c0266cM306b.f617a.length() > 0;
        Iterator it = this.f585n.values().iterator();
        while (it.hasNext()) {
            ((C0280a) it.next()).setEnabled(z3 && !this.f587p);
        }
        C0280a c0280a = this.f583l;
        if (c0280a == null) {
            AbstractC0175g.m139c("saveConfigButton");
            throw null;
        }
        c0280a.setEnabled(!this.f587p);
        C0280a c0280a2 = this.f584m;
        if (c0280a2 == null) {
            AbstractC0175g.m139c("flushButton");
            throw null;
        }
        if (!this.f587p && c0266cM306b.f622f > 0) {
            z2 = true;
        }
        c0280a2.setEnabled(z2);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbstractC0009j.m43g(this);
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        this.f573b = new C0269f(applicationContext);
        LinearLayout linearLayoutM51m = AbstractC0009j.m51m(this, 0, 3);
        linearLayoutM51m.setBackgroundColor(-15788246);
        LinearLayout linearLayoutM23S = AbstractC0009j.m23S(this);
        linearLayoutM23S.setPadding(AbstractC0009j.m56r(this, 4), 0, AbstractC0009j.m56r(this, 20), 0);
        linearLayoutM23S.setMinimumHeight(AbstractC0009j.m56r(this, 56));
        C0280a c0280aM6B = AbstractC0009j.m6B(this);
        final int i2 = 0;
        c0280aM6B.setOnClickListener(new View.OnClickListener(this) { // from class: h.r

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SecureRepository f299b;

            {
                this.f299b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String string;
                String string2;
                String string3;
                int i3 = i2;
                InterfaceC0459d interfaceC0459d = null;
                SecureRepository secureRepository = this.f299b;
                switch (i3) {
                    case 0:
                        int i4 = SecureRepository.f571q;
                        secureRepository.finish();
                        return;
                    case 1:
                        if (secureRepository.f587p) {
                            return;
                        }
                        EditText editText = secureRepository.f576e;
                        if (editText == null) {
                            AbstractC0175g.m139c("apiUrlInput");
                            throw null;
                        }
                        Editable text = editText.getText();
                        String string4 = (text == null || (string3 = text.toString()) == null) ? null : AbstractC0293k.m322t0(string3).toString();
                        if (string4 == null) {
                            string4 = "";
                        }
                        EditText editText2 = secureRepository.f577f;
                        if (editText2 == null) {
                            AbstractC0175g.m139c("jobIdInput");
                            throw null;
                        }
                        Editable text2 = editText2.getText();
                        String string5 = (text2 == null || (string2 = text2.toString()) == null) ? null : AbstractC0293k.m322t0(string2).toString();
                        if (string5 == null) {
                            string5 = "";
                        }
                        EditText editText3 = secureRepository.f578g;
                        if (editText3 == null) {
                            AbstractC0175g.m139c("jobNameInput");
                            throw null;
                        }
                        Editable text3 = editText3.getText();
                        String string6 = (text3 == null || (string = text3.toString()) == null) ? null : AbstractC0293k.m322t0(string).toString();
                        String str = string6 != null ? string6 : "";
                        if (string4.length() == 0 || string5.length() == 0 || str.length() == 0) {
                            secureRepository.m292f("API 地址、Job ID 和任务名都不能为空");
                            return;
                        }
                        C0269f c0269f = secureRepository.f573b;
                        if (c0269f == null) {
                            AbstractC0175g.m139c("statsReporter");
                            throw null;
                        }
                        Log.i("ShellStats", "调试页保存配置：apiUrl=" + string4 + "，jobId=" + string5 + "，jobName=" + str);
                        c0269f.f630b.m266k(string4, string5, str);
                        secureRepository.m292f("配置已保存");
                        C0038e c0038e = secureRepository.f574c;
                        if (c0038e == null) {
                            AbstractC0175g.m139c("statusBanner");
                            throw null;
                        }
                        AbstractC0009j.m39e(c0038e, EnumC0139q.f295d, "配置已保存");
                        secureRepository.m290d();
                        return;
                    default:
                        if (secureRepository.f587p) {
                            return;
                        }
                        int i5 = 1;
                        secureRepository.f587p = true;
                        secureRepository.m293g();
                        ProgressBar progressBar = secureRepository.f575d;
                        if (progressBar == null) {
                            AbstractC0175g.m139c("progressBar");
                            throw null;
                        }
                        progressBar.setVisibility(0);
                        C0038e c0038e2 = secureRepository.f574c;
                        if (c0038e2 == null) {
                            AbstractC0175g.m139c("statusBanner");
                            throw null;
                        }
                        AbstractC0009j.m39e(c0038e2, EnumC0139q.f294c, "正在发送…");
                        AbstractC0359x.m405i(secureRepository.f572a, new C0013c(secureRepository, interfaceC0459d, i5), 3);
                        return;
                }
            }
        });
        linearLayoutM23S.addView(c0280aM6B);
        AbstractC0009j.m35c(linearLayoutM23S, AbstractC0009j.m38d0(this, "统计上报调试", 20.0f, -460036, 16), 4);
        linearLayoutM51m.addView(linearLayoutM23S, new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(this, 56)));
        LinearLayout linearLayoutM51m2 = AbstractC0009j.m51m(this, 0, 3);
        linearLayoutM51m2.setPadding(AbstractC0009j.m56r(this, 20), AbstractC0009j.m56r(this, 8), AbstractC0009j.m56r(this, 20), AbstractC0009j.m56r(this, 32));
        C0038e c0038eM30Z = AbstractC0009j.m30Z(this, 52);
        ((TextView) c0038eM30Z.f103b).setText("就绪");
        ProgressBar progressBar = (ProgressBar) c0038eM30Z.f104c;
        progressBar.setVisibility(8);
        this.f574c = c0038eM30Z;
        this.f575d = progressBar;
        AbstractC0009j.m31a(linearLayoutM51m2, (LinearLayout) c0038eM30Z.f102a, 0, 6);
        AbstractC0009j.m31a(linearLayoutM51m2, AbstractC0009j.m24T(this, "上报配置"), 28, 4);
        LinearLayout linearLayoutM47i = AbstractC0009j.m47i(this, 20);
        this.f576e = AbstractC0009j.m7C(this, "API 地址", 17);
        final int i3 = 1;
        this.f577f = AbstractC0009j.m7C(this, "Job ID", 1);
        this.f578g = AbstractC0009j.m7C(this, "任务名", 1);
        C0280a c0280aM15K = AbstractC0009j.m15K(this, "保存配置");
        c0280aM15K.setTextSize(2, 15.0f);
        c0280aM15K.setOnClickListener(new View.OnClickListener(this) { // from class: h.r

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SecureRepository f299b;

            {
                this.f299b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String string;
                String string2;
                String string3;
                int i4 = i3;
                InterfaceC0459d interfaceC0459d = null;
                SecureRepository secureRepository = this.f299b;
                switch (i4) {
                    case 0:
                        int i5 = SecureRepository.f571q;
                        secureRepository.finish();
                        return;
                    case 1:
                        if (secureRepository.f587p) {
                            return;
                        }
                        EditText editText = secureRepository.f576e;
                        if (editText == null) {
                            AbstractC0175g.m139c("apiUrlInput");
                            throw null;
                        }
                        Editable text = editText.getText();
                        String string4 = (text == null || (string3 = text.toString()) == null) ? null : AbstractC0293k.m322t0(string3).toString();
                        if (string4 == null) {
                            string4 = "";
                        }
                        EditText editText2 = secureRepository.f577f;
                        if (editText2 == null) {
                            AbstractC0175g.m139c("jobIdInput");
                            throw null;
                        }
                        Editable text2 = editText2.getText();
                        String string5 = (text2 == null || (string2 = text2.toString()) == null) ? null : AbstractC0293k.m322t0(string2).toString();
                        if (string5 == null) {
                            string5 = "";
                        }
                        EditText editText3 = secureRepository.f578g;
                        if (editText3 == null) {
                            AbstractC0175g.m139c("jobNameInput");
                            throw null;
                        }
                        Editable text3 = editText3.getText();
                        String string6 = (text3 == null || (string = text3.toString()) == null) ? null : AbstractC0293k.m322t0(string).toString();
                        String str = string6 != null ? string6 : "";
                        if (string4.length() == 0 || string5.length() == 0 || str.length() == 0) {
                            secureRepository.m292f("API 地址、Job ID 和任务名都不能为空");
                            return;
                        }
                        C0269f c0269f = secureRepository.f573b;
                        if (c0269f == null) {
                            AbstractC0175g.m139c("statsReporter");
                            throw null;
                        }
                        Log.i("ShellStats", "调试页保存配置：apiUrl=" + string4 + "，jobId=" + string5 + "，jobName=" + str);
                        c0269f.f630b.m266k(string4, string5, str);
                        secureRepository.m292f("配置已保存");
                        C0038e c0038e = secureRepository.f574c;
                        if (c0038e == null) {
                            AbstractC0175g.m139c("statusBanner");
                            throw null;
                        }
                        AbstractC0009j.m39e(c0038e, EnumC0139q.f295d, "配置已保存");
                        secureRepository.m290d();
                        return;
                    default:
                        if (secureRepository.f587p) {
                            return;
                        }
                        int i6 = 1;
                        secureRepository.f587p = true;
                        secureRepository.m293g();
                        ProgressBar progressBar2 = secureRepository.f575d;
                        if (progressBar2 == null) {
                            AbstractC0175g.m139c("progressBar");
                            throw null;
                        }
                        progressBar2.setVisibility(0);
                        C0038e c0038e2 = secureRepository.f574c;
                        if (c0038e2 == null) {
                            AbstractC0175g.m139c("statusBanner");
                            throw null;
                        }
                        AbstractC0009j.m39e(c0038e2, EnumC0139q.f294c, "正在发送…");
                        AbstractC0359x.m405i(secureRepository.f572a, new C0013c(secureRepository, interfaceC0459d, i6), 3);
                        return;
                }
            }
        });
        this.f583l = c0280aM15K;
        EditText editText = this.f576e;
        if (editText == null) {
            AbstractC0175g.m139c("apiUrlInput");
            throw null;
        }
        AbstractC0009j.m31a(linearLayoutM47i, editText, 0, 6);
        EditText editText2 = this.f577f;
        if (editText2 == null) {
            AbstractC0175g.m139c("jobIdInput");
            throw null;
        }
        AbstractC0009j.m31a(linearLayoutM47i, editText2, 16, 4);
        EditText editText3 = this.f578g;
        if (editText3 == null) {
            AbstractC0175g.m139c("jobNameInput");
            throw null;
        }
        AbstractC0009j.m31a(linearLayoutM47i, editText3, 16, 4);
        C0280a c0280a = this.f583l;
        if (c0280a == null) {
            AbstractC0175g.m139c("saveConfigButton");
            throw null;
        }
        AbstractC0009j.m31a(linearLayoutM47i, c0280a, 20, 4);
        AbstractC0009j.m31a(linearLayoutM51m2, linearLayoutM47i, 12, 4);
        LinearLayout linearLayoutM47i2 = AbstractC0009j.m47i(this, 20);
        LinearLayout linearLayoutM23S2 = AbstractC0009j.m23S(this);
        linearLayoutM23S2.addView(AbstractC0009j.m38d0(this, "设备 ID", 13.0f, -7035976, 24));
        TextView textViewM36c0 = AbstractC0009j.m36c0(this, "", 13.0f, -460036, true, true);
        textViewM36c0.setMaxLines(1);
        textViewM36c0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textViewM36c0.setTextIsSelectable(true);
        this.f579h = textViewM36c0;
        AbstractC0009j.m35c(linearLayoutM23S2, textViewM36c0, 12);
        AbstractC0009j.m31a(linearLayoutM47i2, linearLayoutM23S2, 0, 6);
        LinearLayout linearLayoutM23S3 = AbstractC0009j.m23S(this);
        this.f580i = m288b();
        TextView textViewM288b = m288b();
        AbstractC0009j.m25U(textViewM288b, 10, 0, 0, 0, 14);
        this.f581j = textViewM288b;
        TextView textViewM288b2 = m288b();
        AbstractC0009j.m25U(textViewM288b2, 10, 0, 0, 0, 14);
        this.f582k = textViewM288b2;
        TextView textView = this.f580i;
        if (textView == null) {
            AbstractC0175g.m139c("shellOpenedView");
            throw null;
        }
        linearLayoutM23S3.addView(textView);
        TextView textView2 = this.f581j;
        if (textView2 == null) {
            AbstractC0175g.m139c("outboxView");
            throw null;
        }
        linearLayoutM23S3.addView(textView2);
        TextView textView3 = this.f582k;
        if (textView3 == null) {
            AbstractC0175g.m139c("failedView");
            throw null;
        }
        linearLayoutM23S3.addView(textView3);
        AbstractC0009j.m31a(linearLayoutM47i2, linearLayoutM23S3, 14, 4);
        AbstractC0009j.m31a(linearLayoutM51m2, linearLayoutM47i2, 12, 4);
        AbstractC0009j.m31a(linearLayoutM51m2, AbstractC0009j.m24T(this, "可调试事件"), 28, 4);
        LinearLayout linearLayoutM47i3 = AbstractC0009j.m47i(this, 16);
        LinearLayout linearLayoutM23S4 = AbstractC0009j.m23S(this);
        linearLayoutM23S4.addView(m289c("壳启动", "shell_opened"));
        C0280a c0280aM289c = m289c("安装成功", "child_install_succeeded");
        AbstractC0009j.m25U(c0280aM289c, 10, 0, 0, 0, 14);
        linearLayoutM23S4.addView(c0280aM289c);
        AbstractC0009j.m31a(linearLayoutM47i3, linearLayoutM23S4, 0, 6);
        LinearLayout linearLayoutM23S5 = AbstractC0009j.m23S(this);
        linearLayoutM23S5.addView(m289c("安装失败", "child_install_failed"));
        C0280a c0280aM289c2 = m289c("安装取消", "child_install_cancelled");
        AbstractC0009j.m25U(c0280aM289c2, 10, 0, 0, 0, 14);
        linearLayoutM23S5.addView(c0280aM289c2);
        AbstractC0009j.m31a(linearLayoutM47i3, linearLayoutM23S5, 10, 4);
        AbstractC0009j.m31a(linearLayoutM51m2, linearLayoutM47i3, 12, 4);
        C0280a c0280aM62x = AbstractC0009j.m62x(this, "立即发送", 4);
        c0280aM62x.setLayoutParams(new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(this, 54)));
        c0280aM62x.setTextSize(2, 16.0f);
        c0280aM62x.setCompoundDrawablesWithIntrinsicBounds(new C0282c(EnumC0281b.f646g, -1, AbstractC0009j.m56r(this, 20)), (Drawable) null, (Drawable) null, (Drawable) null);
        c0280aM62x.setCompoundDrawablePadding(AbstractC0009j.m56r(this, 12));
        final int i4 = 2;
        c0280aM62x.setOnClickListener(new View.OnClickListener(this) { // from class: h.r

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SecureRepository f299b;

            {
                this.f299b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String string;
                String string2;
                String string3;
                int i5 = i4;
                InterfaceC0459d interfaceC0459d = null;
                SecureRepository secureRepository = this.f299b;
                switch (i5) {
                    case 0:
                        int i6 = SecureRepository.f571q;
                        secureRepository.finish();
                        return;
                    case 1:
                        if (secureRepository.f587p) {
                            return;
                        }
                        EditText editText4 = secureRepository.f576e;
                        if (editText4 == null) {
                            AbstractC0175g.m139c("apiUrlInput");
                            throw null;
                        }
                        Editable text = editText4.getText();
                        String string4 = (text == null || (string3 = text.toString()) == null) ? null : AbstractC0293k.m322t0(string3).toString();
                        if (string4 == null) {
                            string4 = "";
                        }
                        EditText editText5 = secureRepository.f577f;
                        if (editText5 == null) {
                            AbstractC0175g.m139c("jobIdInput");
                            throw null;
                        }
                        Editable text2 = editText5.getText();
                        String string5 = (text2 == null || (string2 = text2.toString()) == null) ? null : AbstractC0293k.m322t0(string2).toString();
                        if (string5 == null) {
                            string5 = "";
                        }
                        EditText editText6 = secureRepository.f578g;
                        if (editText6 == null) {
                            AbstractC0175g.m139c("jobNameInput");
                            throw null;
                        }
                        Editable text3 = editText6.getText();
                        String string6 = (text3 == null || (string = text3.toString()) == null) ? null : AbstractC0293k.m322t0(string).toString();
                        String str = string6 != null ? string6 : "";
                        if (string4.length() == 0 || string5.length() == 0 || str.length() == 0) {
                            secureRepository.m292f("API 地址、Job ID 和任务名都不能为空");
                            return;
                        }
                        C0269f c0269f = secureRepository.f573b;
                        if (c0269f == null) {
                            AbstractC0175g.m139c("statsReporter");
                            throw null;
                        }
                        Log.i("ShellStats", "调试页保存配置：apiUrl=" + string4 + "，jobId=" + string5 + "，jobName=" + str);
                        c0269f.f630b.m266k(string4, string5, str);
                        secureRepository.m292f("配置已保存");
                        C0038e c0038e = secureRepository.f574c;
                        if (c0038e == null) {
                            AbstractC0175g.m139c("statusBanner");
                            throw null;
                        }
                        AbstractC0009j.m39e(c0038e, EnumC0139q.f295d, "配置已保存");
                        secureRepository.m290d();
                        return;
                    default:
                        if (secureRepository.f587p) {
                            return;
                        }
                        int i7 = 1;
                        secureRepository.f587p = true;
                        secureRepository.m293g();
                        ProgressBar progressBar2 = secureRepository.f575d;
                        if (progressBar2 == null) {
                            AbstractC0175g.m139c("progressBar");
                            throw null;
                        }
                        progressBar2.setVisibility(0);
                        C0038e c0038e2 = secureRepository.f574c;
                        if (c0038e2 == null) {
                            AbstractC0175g.m139c("statusBanner");
                            throw null;
                        }
                        AbstractC0009j.m39e(c0038e2, EnumC0139q.f294c, "正在发送…");
                        AbstractC0359x.m405i(secureRepository.f572a, new C0013c(secureRepository, interfaceC0459d, i7), 3);
                        return;
                }
            }
        });
        this.f584m = c0280aM62x;
        AbstractC0009j.m31a(linearLayoutM51m2, c0280aM62x, 20, 4);
        TextView textViewM38d0 = AbstractC0009j.m38d0(this, "入队后由后台任务自动发送；「立即发送」跳过等待。调试事件会计入正式统计。", 12.0f, -7035976, 24);
        textViewM38d0.setGravity(17);
        textViewM38d0.setLineSpacing(AbstractC0009j.m57s(this, 3.0f), 1.0f);
        AbstractC0009j.m31a(linearLayoutM51m2, textViewM38d0, 16, 4);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setOverScrollMode(1);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(linearLayoutM51m2);
        linearLayoutM51m.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(linearLayoutM51m);
        AbstractC0009j.m41f(linearLayoutM51m);
        m290d();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        AbstractC0359x.m398b(this.f572a);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        C0319f1 c0319f1 = this.f586o;
        if (c0319f1 != null) {
            c0319f1.mo430k(null);
        }
        this.f586o = null;
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        AbstractC0009j.m43g(this);
        m290d();
        this.f586o = AbstractC0359x.m405i(this.f572a, new C0138p(this, null, 3), 3);
    }
}
