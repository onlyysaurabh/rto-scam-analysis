package p000a;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import kotlinx.coroutines.internal.AbstractC0196b;
import kotlinx.coroutines.internal.C0199e;
import kotlinx.coroutines.internal.C0211q;
import net.cobalt.note.app.CalendarProvider;
import net.cobalt.note.app.SecureRepository;
import net.cobalt.note.app.SimpleAdapter;
import org.json.JSONArray;
import org.json.JSONObject;
import p001a0.EnumC0010a;
import p002b.C0026p;
import p003b0.AbstractC0035b;
import p003b0.C0038e;
import p004c.EnumC0041a;
import p006d.AbstractC0056c0;
import p006d.C0052a0;
import p006d.C0055c;
import p006d.C0057d;
import p006d.C0059e;
import p006d.C0061f;
import p006d.C0063g;
import p006d.C0065h;
import p006d.C0067i;
import p006d.C0069j;
import p006d.C0070j0;
import p006d.C0071k;
import p006d.C0072k0;
import p006d.C0073l;
import p006d.C0074l0;
import p006d.C0075m;
import p006d.C0076m0;
import p006d.C0077n;
import p006d.C0078n0;
import p006d.C0080o0;
import p006d.C0081p;
import p006d.C0082p0;
import p006d.C0083q;
import p006d.C0084q0;
import p006d.C0085r;
import p006d.C0086r0;
import p006d.C0087s;
import p006d.C0088s0;
import p006d.C0089t;
import p006d.C0090t0;
import p006d.C0091u;
import p006d.C0093v;
import p006d.C0094v0;
import p006d.C0095w;
import p006d.C0096w0;
import p006d.C0097x;
import p006d.C0098y;
import p006d.C0099z;
import p006d.EnumC0053b;
import p006d.EnumC0058d0;
import p006d.InterfaceC0054b0;
import p006d.InterfaceC0092u0;
import p007d0.AbstractC0100a;
import p009e0.AbstractC0104a;
import p013g0.C0112a;
import p013g0.C0121j;
import p014h.EnumC0139q;
import p016i0.InterfaceC0146a;
import p016i0.InterfaceC0157l;
import p016i0.InterfaceC0161p;
import p017j.RunnableC0168a;
import p018j0.AbstractC0175g;
import p018j0.AbstractC0181m;
import p018j0.C0171c;
import p023n.C0246f;
import p027p.C0264a;
import p027p.C0268e;
import p027p.C0271h;
import p027p.C0272i;
import p027p.C0273j;
import p027p.EnumC0265b;
import p029q.C0280a;
import p029q.C0282c;
import p029q.EnumC0281b;
import p030q0.AbstractC0283a;
import p030q0.AbstractC0293k;
import p032r0.AbstractC0302a;
import p032r0.AbstractC0347r;
import p032r0.AbstractC0359x;
import p032r0.C0332k;
import p032r0.C0337m;
import p032r0.C0344p0;
import p032r0.InterfaceC0342o0;
import p037u.ViewOnApplyWindowInsetsListenerC0406b;
import p039v.C0424e;
import p039v.C0426g;
import p039v.C0427h;
import p039v.C0428i;
import p039v.C0429j;
import p039v.C0430k;
import p039v.C0431l;
import p039v.EnumC0422c;
import p039v.InterfaceC0421b;
import p040w.AbstractC0439h;
import p040w.AbstractC0440i;
import p040w.C0446o;
import p042z.C0460e;
import p042z.InterfaceC0459d;
import p042z.InterfaceC0463h;

/* JADX INFO: renamed from: a.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0009j {
    /* JADX INFO: renamed from: A */
    public static final String m5A(EnumC0041a enumC0041a) {
        enumC0041a.getClass();
        int iOrdinal = enumC0041a.ordinal();
        if (iOrdinal == 0) {
            return "目标应用不可用，可能已卸载";
        }
        if (iOrdinal == 1) {
            return "系统拒绝了启动请求，请重试";
        }
        if (iOrdinal == 2) {
            return "启动流程中断，请重试";
        }
        throw new C0337m();
    }

    /* JADX INFO: renamed from: B */
    public static C0280a m6B(Activity activity) {
        C0280a c0280a = new C0280a(activity);
        c0280a.setContentDescription("返回");
        c0280a.setBackground(m19O(activity, 0, 24.0f, null, -15971730, 12));
        c0280a.setCompoundDrawablesWithIntrinsicBounds(new C0282c(EnumC0281b.f641b, -460036, m56r(activity, 22)), (Drawable) null, (Drawable) null, (Drawable) null);
        c0280a.setMinWidth(0);
        c0280a.setMinimumWidth(0);
        c0280a.setMinHeight(0);
        c0280a.setMinimumHeight(0);
        c0280a.setStateListAnimator(null);
        c0280a.setPadding(0, 0, 0, 0);
        c0280a.setLayoutParams(new LinearLayout.LayoutParams(m56r(activity, 48), m56r(activity, 48)));
        return c0280a;
    }

    /* JADX INFO: renamed from: C */
    public static final EditText m7C(SecureRepository secureRepository, String str, int i2) {
        EditText editText = new EditText(secureRepository);
        editText.setHint(str);
        editText.setHintTextColor(-7035976);
        editText.setTextColor(-460036);
        editText.setTextSize(2, 14.0f);
        editText.setTypeface(Typeface.MONOSPACE);
        editText.setInputType(i2);
        editText.setSingleLine(true);
        editText.setBackground(m22R(secureRepository, -15788246, 10.0f, -13418155, 8));
        editText.setPadding(m56r(secureRepository, 12), m56r(secureRepository, 10), m56r(secureRepository, 12), m56r(secureRepository, 10));
        editText.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return editText;
    }

    /* JADX INFO: renamed from: D */
    public static C0096w0 m8D(C0094v0 c0094v0, Integer num, int i2, C0087s c0087s) {
        EnumC0053b enumC0053b;
        String str = c0087s.f187b;
        Set set = AbstractC0056c0.f128a;
        EnumC0058d0 enumC0058d0 = c0087s.f186a;
        EnumC0058d0 enumC0058d1 = EnumC0058d0.USER_CANCELLED;
        if (enumC0058d0 == enumC0058d1) {
            enumC0053b = EnumC0053b.f125b;
        } else {
            enumC0053b = AbstractC0056c0.f128a.contains(enumC0058d0) ? EnumC0053b.f127d : EnumC0053b.f126c;
        }
        int iOrdinal = enumC0053b.ordinal();
        if (iOrdinal == 0) {
            int i3 = i2 + 1;
            return i3 > 3 ? m61w(c0094v0, enumC0058d1, "") : new C0096w0(new C0086r0(c0094v0, i3), m12H(C0071k.f163a));
        }
        if (iOrdinal == 1) {
            return new C0096w0(new C0090t0(c0094v0, num, enumC0058d0, str, 0), m12H(C0077n.f174a));
        }
        if (iOrdinal == 2) {
            return m61w(c0094v0, enumC0058d0, str);
        }
        throw new C0337m();
    }

    /* JADX INFO: renamed from: E */
    public static final C0026p m9E(String str) {
        return new C0026p("installing", str, "", true);
    }

    /* JADX INFO: renamed from: F */
    public static InterfaceC0459d m10F(InterfaceC0459d interfaceC0459d) {
        interfaceC0459d.getClass();
        AbstractC0035b abstractC0035b = interfaceC0459d instanceof AbstractC0035b ? (AbstractC0035b) interfaceC0459d : null;
        if (abstractC0035b == null || (interfaceC0459d = abstractC0035b.f101d) != null) {
            return interfaceC0459d;
        }
        InterfaceC0463h interfaceC0463h = abstractC0035b.f100c;
        interfaceC0463h.getClass();
        AbstractC0347r abstractC0347r = (AbstractC0347r) interfaceC0463h.mo380f(C0460e.f936b);
        InterfaceC0459d c0199e = abstractC0347r != null ? new C0199e(abstractC0347r, abstractC0035b) : abstractC0035b;
        abstractC0035b.f101d = c0199e;
        return c0199e;
    }

    /* JADX INFO: renamed from: G */
    public static InterfaceC0421b m11G(EnumC0422c enumC0422c, InterfaceC0146a interfaceC0146a) {
        C0429j c0429j = C0429j.f891a;
        int iOrdinal = enumC0422c.ordinal();
        if (iOrdinal == 0) {
            return new C0427h(interfaceC0146a);
        }
        if (iOrdinal == 1) {
            C0426g c0426g = new C0426g();
            c0426g.f883b = interfaceC0146a;
            c0426g.f884c = c0429j;
            return c0426g;
        }
        if (iOrdinal != 2) {
            throw new C0337m();
        }
        C0431l c0431l = new C0431l();
        c0431l.f893b = interfaceC0146a;
        c0431l.f894c = c0429j;
        return c0431l;
    }

    /* JADX INFO: renamed from: H */
    public static List m12H(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    /* JADX INFO: renamed from: I */
    public static final LinearLayout m13I(Activity activity) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundColor(-15788246);
        ImageView imageView = new ImageView(linearLayout.getContext());
        imageView.setImageResource(2130771968);
        imageView.setContentDescription(null);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(m56r(activity, 84), m56r(activity, 84)));
        linearLayout.addView(imageView);
        ProgressBar progressBarM16L = m16L(activity, 28);
        m25U(progressBarM16L, 0, 18, 0, 0, 13);
        linearLayout.addView(progressBarM16L);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return linearLayout;
    }

    /* JADX INFO: renamed from: J */
    public static final int m14J(int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: K */
    public static C0280a m15K(Activity activity, String str) {
        C0280a c0280aM45h = m45h(activity, str);
        c0280aM45h.setBackground(m19O(activity, 0, 12.0f, -13058568, 0, 16));
        c0280aM45h.setTextColor(-13058568);
        c0280aM45h.setTypeface(c0280aM45h.getTypeface(), 1);
        return c0280aM45h;
    }

    /* JADX INFO: renamed from: L */
    public static ProgressBar m16L(Activity activity, int i2) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleSmall);
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(-13058568));
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(m56r(activity, i2), m56r(activity, i2)));
        return progressBar;
    }

    /* JADX INFO: renamed from: M */
    public static C0096w0 m17M(InterfaceC0092u0 interfaceC0092u0, InterfaceC0054b0 interfaceC0054b0) {
        interfaceC0092u0.getClass();
        boolean z2 = interfaceC0092u0 instanceof C0084q0;
        if (z2 && (interfaceC0054b0 instanceof C0093v)) {
            return new C0096w0(new C0080o0(((C0093v) interfaceC0054b0).f196a), m12H(C0057d.f129a));
        }
        boolean z3 = interfaceC0092u0 instanceof C0080o0;
        C0073l c0073l = C0073l.f168a;
        C0067i c0067i = C0067i.f159a;
        if (z3 && (interfaceC0054b0 instanceof C0099z)) {
            return ((C0099z) interfaceC0054b0).f206a ? new C0096w0(new C0076m0(((C0080o0) interfaceC0092u0).f176a), m12H(c0067i)) : new C0096w0(new C0078n0(((C0080o0) interfaceC0092u0).f176a), AbstractC0439h.m494i0(c0073l, new C0055c()));
        }
        if ((interfaceC0092u0 instanceof C0076m0) && (interfaceC0054b0 instanceof C0052a0)) {
            return ((C0052a0) interfaceC0054b0).f124a ? new C0096w0(new C0078n0(((C0076m0) interfaceC0092u0).f173a), AbstractC0439h.m494i0(c0073l, new C0055c())) : new C0096w0(interfaceC0092u0, m12H(c0067i));
        }
        if ((interfaceC0092u0 instanceof C0078n0) && (interfaceC0054b0 instanceof C0083q)) {
            return ((C0083q) interfaceC0054b0).f181a ? new C0096w0(new C0086r0(((C0078n0) interfaceC0092u0).f175a, 0), m12H(C0071k.f163a)) : new C0096w0(new C0070j0(((C0078n0) interfaceC0092u0).f175a), m12H(C0063g.f155a));
        }
        if ((interfaceC0092u0 instanceof C0070j0) && (interfaceC0054b0 instanceof C0085r)) {
            return new C0096w0(new C0078n0(((C0070j0) interfaceC0092u0).f162a), m12H(new C0055c()));
        }
        boolean z4 = interfaceC0092u0 instanceof C0086r0;
        C0069j c0069j = C0069j.f161a;
        if (z4 && (interfaceC0054b0 instanceof C0091u)) {
            C0086r0 c0086r0 = (C0086r0) interfaceC0092u0;
            return new C0096w0(new C0072k0(c0086r0.f184a, Integer.valueOf(((C0091u) interfaceC0054b0).f195a), 0, c0086r0.f185b), m12H(c0069j));
        }
        if (z4 && (interfaceC0054b0 instanceof C0081p)) {
            C0086r0 c0086r1 = (C0086r0) interfaceC0092u0;
            return new C0096w0(new C0072k0(c0086r1.f184a, null, 0, c0086r1.f185b), m12H(c0069j));
        }
        boolean z5 = interfaceC0092u0 instanceof C0072k0;
        if (z5 && (interfaceC0054b0 instanceof C0095w)) {
            C0072k0 c0072k0 = (C0072k0) interfaceC0092u0;
            C0094v0 c0094v0 = c0072k0.f164a;
            Integer num = ((C0095w) interfaceC0054b0).f201a;
            if (num == null) {
                num = c0072k0.f165b;
            }
            return new C0096w0(new C0074l0(c0094v0, num, c0072k0.f167d), m12H(C0065h.f157a));
        }
        boolean z6 = interfaceC0092u0 instanceof C0074l0;
        if (z6 && (interfaceC0054b0 instanceof C0097x)) {
            C0074l0 c0074l0 = (C0074l0) interfaceC0092u0;
            return new C0096w0(new C0072k0(c0074l0.f169a, c0074l0.f170b, 0, c0074l0.f171c), m12H(c0069j));
        }
        if (z5 && (interfaceC0054b0 instanceof C0087s)) {
            C0072k0 c0072k1 = (C0072k0) interfaceC0092u0;
            return m8D(c0072k1.f164a, c0072k1.f165b, c0072k1.f167d, (C0087s) interfaceC0054b0);
        }
        if (z6 && (interfaceC0054b0 instanceof C0087s)) {
            C0074l0 c0074l1 = (C0074l0) interfaceC0092u0;
            return m8D(c0074l1.f169a, c0074l1.f170b, c0074l1.f171c, (C0087s) interfaceC0054b0);
        }
        if (z5 && (interfaceC0054b0 instanceof C0098y)) {
            C0072k0 c0072k2 = (C0072k0) interfaceC0092u0;
            int i2 = c0072k2.f166c + 1;
            C0094v0 c0094v1 = c0072k2.f164a;
            if (i2 >= 180) {
                return m61w(c0094v1, EnumC0058d0.INSTALL_TIMEOUT, "");
            }
            Integer num2 = c0072k2.f165b;
            int i3 = c0072k2.f167d;
            c0094v1.getClass();
            return new C0096w0(new C0072k0(c0094v1, num2, i2, i3), m12H(c0069j));
        }
        if (!z2 && !(interfaceC0092u0 instanceof C0088s0) && !(interfaceC0092u0 instanceof C0082p0) && (interfaceC0054b0 instanceof C0089t)) {
            C0094v0 c0094v0M32a0 = m32a0(interfaceC0092u0);
            if (c0094v0M32a0 != null) {
                return new C0096w0(new C0088s0(c0094v0M32a0), m12H(C0061f.f153a));
            }
            C0121j.m112e("Required value was null.");
            return null;
        }
        if ((interfaceC0092u0 instanceof C0090t0) && (interfaceC0054b0 instanceof C0098y)) {
            C0090t0 c0090t0 = (C0090t0) interfaceC0092u0;
            String str = c0090t0.f193d;
            EnumC0058d0 enumC0058d0 = c0090t0.f192c;
            int i4 = c0090t0.f194e + 1;
            C0094v0 c0094v2 = c0090t0.f190a;
            if (i4 >= 8) {
                return m61w(c0094v2, enumC0058d0, str);
            }
            Integer num3 = c0090t0.f191b;
            c0094v2.getClass();
            return new C0096w0(new C0090t0(c0094v2, num3, enumC0058d0, str, i4), m12H(c0069j));
        }
        if (z2 || (interfaceC0092u0 instanceof C0088s0) || (interfaceC0092u0 instanceof C0082p0) || !(interfaceC0054b0 instanceof C0087s)) {
            return new C0096w0(interfaceC0092u0, C0446o.f902b);
        }
        C0094v0 c0094v0M32a1 = m32a0(interfaceC0092u0);
        if (c0094v0M32a1 != null) {
            C0087s c0087s = (C0087s) interfaceC0054b0;
            return m61w(c0094v0M32a1, c0087s.f186a, c0087s.f187b);
        }
        C0121j.m112e("Required value was null.");
        return null;
    }

    /* JADX INFO: renamed from: N */
    public static File m18N(File file, String str) throws IOException {
        if (AbstractC0293k.m318p0(str) || AbstractC0293k.m311i0(str, (char) 0) || str.length() > 512 || new File(str).isAbsolute()) {
            throw new IOException("Vault entry 路径无效");
        }
        File canonicalFile = file.getCanonicalFile();
        File canonicalFile2 = new File(canonicalFile, str).getCanonicalFile();
        String path = canonicalFile2.getPath();
        path.getClass();
        if (path.startsWith(canonicalFile.getPath() + File.separator)) {
            return canonicalFile2;
        }
        throw new IOException("Vault entry 路径越界：".concat(str));
    }

    /* JADX INFO: renamed from: O */
    public static RippleDrawable m19O(Context context, int i2, float f2, Integer num, int i3, int i4) {
        if ((i4 & 4) != 0) {
            num = null;
        }
        float f3 = (i4 & 8) != 0 ? 1.0f : 1.5f;
        if ((i4 & 16) != 0) {
            i3 = -15971730;
        }
        return new RippleDrawable(ColorStateList.valueOf(i3), m21Q(context, i2, f2, num, f3), null);
    }

    /* JADX INFO: renamed from: P */
    public static int m20P(float f2) {
        if (!Float.isNaN(f2)) {
            return Math.round(f2);
        }
        C0121j.m112e("Cannot round NaN value.");
        return 0;
    }

    /* JADX INFO: renamed from: Q */
    public static final GradientDrawable m21Q(Context context, int i2, float f2, Integer num, float f3) {
        context.getClass();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(m57s(context, f2));
        if (num != null) {
            int iM20P = m20P(m57s(context, f3));
            if (iM20P < 1) {
                iM20P = 1;
            }
            gradientDrawable.setStroke(iM20P, num.intValue());
        }
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ GradientDrawable m22R(Context context, int i2, float f2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        return m21Q(context, i2, f2, num, 1.0f);
    }

    /* JADX INFO: renamed from: S */
    public static LinearLayout m23S(Context context) {
        context.getClass();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        return linearLayout;
    }

    /* JADX INFO: renamed from: T */
    public static final TextView m24T(Activity activity, String str) {
        TextView textViewM38d0 = m38d0(activity, str, 11.0f, -7035976, 16);
        textViewM38d0.setLetterSpacing(0.06f);
        return textViewM38d0;
    }

    /* JADX INFO: renamed from: U */
    public static void m25U(View view, int i2, int i3, int i4, int i5, int i6) {
        if ((i6 & 1) != 0) {
            i2 = 0;
        }
        if ((i6 & 2) != 0) {
            i3 = 0;
        }
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = 0;
        }
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        float f2 = view.getResources().getDisplayMetrics().density;
        marginLayoutParams.setMargins(m20P(i2 * f2), m20P(i3 * f2), m20P(i4 * f2), m20P(i5 * f2));
        view.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: V */
    public static final View m26V(Activity activity) {
        View view = new View(activity);
        view.setBackground(m22R(activity, -13418155, 999.0f, null, 12));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(m56r(activity, 36), m56r(activity, 4));
        layoutParams.gravity = 1;
        layoutParams.topMargin = m56r(activity, 4);
        layoutParams.bottomMargin = m56r(activity, 12);
        view.setLayoutParams(layoutParams);
        return view;
    }

    /* JADX INFO: renamed from: W */
    public static Dialog m27W(Activity activity, LinearLayout linearLayout) {
        Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(1);
        dialog.setContentView(linearLayout);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window == null) {
            return dialog;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.addFlags(2);
        window.setDimAmount(0.45f);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = (int) (activity.getResources().getDisplayMetrics().heightPixels * 0.85f);
        attributes.gravity = 80;
        window.setAttributes(attributes);
        dialog.show();
        return dialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X */
    public static void m28X(InterfaceC0161p interfaceC0161p, AbstractC0302a abstractC0302a, AbstractC0302a abstractC0302a2) {
        try {
            AbstractC0196b.m167b(C0430k.f892a, m10F(((AbstractC0035b) interfaceC0161p).mo3a(abstractC0302a, abstractC0302a2)));
        } catch (Throwable th) {
            abstractC0302a2.mo85j(new C0424e(th));
            throw th;
        }
    }

    /* JADX INFO: renamed from: Y */
    public static final Object m29Y(C0211q c0211q, C0211q c0211q2, InterfaceC0161p interfaceC0161p) throws Throwable {
        Object c0332k;
        Object objM425H;
        InterfaceC0342o0 interfaceC0342o0;
        try {
            AbstractC0181m.m141a(2, interfaceC0161p);
            c0332k = interfaceC0161p.mo4k(c0211q2, c0211q);
        } catch (Throwable th) {
            c0332k = new C0332k(th, false);
        }
        EnumC0010a enumC0010a = EnumC0010a.f35b;
        if (c0332k == enumC0010a || (objM425H = c0211q.m425H(c0332k)) == AbstractC0359x.f768e) {
            return enumC0010a;
        }
        if (objM425H instanceof C0332k) {
            throw ((C0332k) objM425H).f729a;
        }
        C0344p0 c0344p0 = objM425H instanceof C0344p0 ? (C0344p0) objM425H : null;
        return (c0344p0 == null || (interfaceC0342o0 = c0344p0.f742a) == null) ? objM425H : interfaceC0342o0;
    }

    /* JADX INFO: renamed from: Z */
    public static final C0038e m30Z(Activity activity, int i2) {
        ProgressBar progressBarM16L = m16L(activity, 18);
        TextView textViewM38d0 = m38d0(activity, "", 13.0f, -7035976, 24);
        textViewM38d0.setMaxLines(6);
        textViewM38d0.setEllipsize(TextUtils.TruncateAt.END);
        textViewM38d0.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        textViewM38d0.setLineSpacing(m57s(activity, 2.0f), 1.0f);
        LinearLayout linearLayoutM23S = m23S(activity);
        linearLayoutM23S.setPadding(m56r(activity, 14), m56r(activity, 12), m56r(activity, 14), m56r(activity, 12));
        linearLayoutM23S.setMinimumHeight(m56r(activity, i2));
        linearLayoutM23S.setBackground(m22R(activity, -14800581, 10.0f, -13418155, 8));
        progressBarM16L.setVisibility(8);
        linearLayoutM23S.addView(progressBarM16L);
        m25U(progressBarM16L, 0, 0, 10, 0, 11);
        linearLayoutM23S.addView(textViewM38d0);
        linearLayoutM23S.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return new C0038e(linearLayoutM23S, textViewM38d0, progressBarM16L);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX INFO: renamed from: a */
    public static void m31a(LinearLayout linearLayout, View view, int i2, int i3) {
        int iIntValue;
        int i4 = (i3 & 2) != 0 ? 0 : i2;
        int i5 = (i3 & 4) == 0 ? 8 : 0;
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            int i6 = layoutParams.height;
            Integer numValueOf = Integer.valueOf(i6);
            if (i6 < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -2;
            }
        } else {
            iIntValue = -2;
        }
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, iIntValue));
        m25U(view, 0, i4, 0, i5, 5);
    }

    /* JADX INFO: renamed from: a0 */
    public static C0094v0 m32a0(InterfaceC0092u0 interfaceC0092u0) {
        if (AbstractC0175g.m137a(interfaceC0092u0, C0084q0.f182a)) {
            return null;
        }
        if (interfaceC0092u0 instanceof C0070j0) {
            return ((C0070j0) interfaceC0092u0).f162a;
        }
        if (interfaceC0092u0 instanceof C0072k0) {
            return ((C0072k0) interfaceC0092u0).f164a;
        }
        if (interfaceC0092u0 instanceof C0074l0) {
            return ((C0074l0) interfaceC0092u0).f169a;
        }
        if (interfaceC0092u0 instanceof C0076m0) {
            return ((C0076m0) interfaceC0092u0).f173a;
        }
        if (interfaceC0092u0 instanceof C0078n0) {
            return ((C0078n0) interfaceC0092u0).f175a;
        }
        if (interfaceC0092u0 instanceof C0080o0) {
            return ((C0080o0) interfaceC0092u0).f176a;
        }
        if (interfaceC0092u0 instanceof C0082p0) {
            return ((C0082p0) interfaceC0092u0).f178a;
        }
        if (interfaceC0092u0 instanceof C0086r0) {
            return ((C0086r0) interfaceC0092u0).f184a;
        }
        if (interfaceC0092u0 instanceof C0088s0) {
            return ((C0088s0) interfaceC0092u0).f188a;
        }
        if (interfaceC0092u0 instanceof C0090t0) {
            return ((C0090t0) interfaceC0092u0).f190a;
        }
        throw new C0337m();
    }

    /* JADX INFO: renamed from: b */
    public static void m33b(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = AbstractC0104a.f211a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = AbstractC0100a.f207a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static final C0280a m34b0(Context context, String str, EnumC0281b enumC0281b) {
        C0280a c0280aM45h = m45h(context, str);
        c0280aM45h.setBackground(m19O(context, 0, 12.0f, null, -15971730, 12));
        c0280aM45h.setTextColor(-460036);
        c0280aM45h.setGravity(8388627);
        c0280aM45h.setTextSize(2, 14.0f);
        c0280aM45h.setPadding(m56r(context, 12), 0, m56r(context, 12), 0);
        if (enumC0281b != null) {
            c0280aM45h.setCompoundDrawablesWithIntrinsicBounds(new C0282c(enumC0281b, -460036, m56r(context, 20)), (Drawable) null, (Drawable) null, (Drawable) null);
            c0280aM45h.setCompoundDrawablePadding(m56r(context, 14));
        }
        return c0280aM45h;
    }

    /* JADX INFO: renamed from: c */
    public static final void m35c(LinearLayout linearLayout, View view, int i2) {
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2, 1.0f));
        m25U(view, i2, 0, 0, 0, 14);
    }

    /* JADX INFO: renamed from: c0 */
    public static final TextView m36c0(Context context, String str, float f2, int i2, boolean z2, boolean z3) {
        context.getClass();
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(2, f2);
        textView.setTextColor(i2);
        textView.setIncludeFontPadding(false);
        if (z2) {
            textView.setTypeface(textView.getTypeface(), 1);
        }
        if (z3) {
            textView.setTypeface(Typeface.MONOSPACE);
        }
        return textView;
    }

    /* JADX INFO: renamed from: d */
    public static void m37d(StringBuilder sb, Object obj, InterfaceC0157l interfaceC0157l) {
        if (interfaceC0157l != null) {
            sb.append((CharSequence) interfaceC0157l.mo1l(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    /* JADX INFO: renamed from: d0 */
    public static /* synthetic */ TextView m38d0(Context context, String str, float f2, int i2, int i3) {
        return m36c0(context, str, f2, i2, (i3 & 8) == 0, (i3 & 16) == 0);
    }

    /* JADX INFO: renamed from: e */
    public static void m39e(C0038e c0038e, EnumC0139q enumC0139q, String str) {
        C0428i c0428i;
        c0038e.getClass();
        TextView textView = (TextView) c0038e.f103b;
        if (str.length() > 0) {
            textView.setText(str);
        }
        int iOrdinal = enumC0139q.ordinal();
        if (iOrdinal == 0) {
            c0428i = new C0428i(-14800581, -13418155, -7035976);
        } else if (iOrdinal == 1) {
            c0428i = new C0428i(-15971730, -13058568, -13058568);
        } else if (iOrdinal == 2) {
            c0428i = new C0428i(-15445203, -11870592, -11870592);
        } else if (iOrdinal == 3) {
            c0428i = new C0428i(-8446691, -1096636, -1096636);
        } else {
            if (iOrdinal != 4) {
                throw new C0337m();
            }
            c0428i = new C0428i(-9355502, -278748, -278748);
        }
        int iIntValue = c0428i.f888b.intValue();
        int iIntValue2 = c0428i.f889c.intValue();
        int iIntValue3 = c0428i.f890d.intValue();
        LinearLayout linearLayout = (LinearLayout) c0038e.f102a;
        Context context = linearLayout.getContext();
        context.getClass();
        linearLayout.setBackground(m22R(context, iIntValue, 10.0f, Integer.valueOf(iIntValue2), 8));
        textView.setTextColor(iIntValue3);
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m40e0(Object obj) throws Throwable {
        if (obj instanceof C0424e) {
            throw ((C0424e) obj).f880b;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m41f(ViewGroup viewGroup) {
        viewGroup.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0406b());
        viewGroup.requestApplyInsets();
    }

    /* JADX INFO: renamed from: f0 */
    public static String m42f0(long j2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date(j2));
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: g */
    public static void m43g(Activity activity) {
        Window window = activity.getWindow();
        window.setBackgroundDrawable(new ColorDrawable(-15788246));
        View decorView = window.getDecorView();
        decorView.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            window.setDecorFitsSystemWindows(false);
        } else {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
        window.setStatusBarColor(-15788246);
        window.setNavigationBarColor(-15788246);
        if (i2 >= 29) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }
        if (i2 < 30) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            return;
        }
        WindowInsetsController windowInsetsController = decorView.getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.setSystemBarsAppearance(0, 24);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public static final C0112a m44g0(File file) {
        int length;
        List list;
        int iM316n0;
        String path = file.getPath();
        path.getClass();
        char c2 = File.separatorChar;
        int iM316n1 = AbstractC0293k.m316n0(path, c2, 0, 4);
        if (iM316n1 == 0) {
            if (path.length() <= 1 || path.charAt(1) != c2 || (iM316n0 = AbstractC0293k.m316n0(path, c2, 2, 4)) < 0) {
                length = 1;
            } else {
                int iM316n2 = AbstractC0293k.m316n0(path, c2, iM316n0 + 1, 4);
                length = iM316n2 >= 0 ? iM316n2 + 1 : path.length();
            }
        } else if (iM316n1 <= 0 || path.charAt(iM316n1 - 1) != ':') {
            length = (iM316n1 == -1 && path.length() > 0 && m59u(path.charAt(path.length() - 1), ':', false)) ? path.length() : 0;
        } else {
            length = iM316n1 + 1;
        }
        String strSubstring = path.substring(0, length);
        String strSubstring2 = path.substring(length);
        if (strSubstring2.length() == 0) {
            list = C0446o.f902b;
        } else {
            List listM320r0 = AbstractC0293k.m320r0(strSubstring2, new char[]{c2});
            ArrayList arrayList = new ArrayList(AbstractC0440i.m495j0(listM320r0));
            Iterator it = listM320r0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new C0112a(new File(strSubstring), list);
    }

    /* JADX INFO: renamed from: h */
    public static final C0280a m45h(Context context, String str) {
        C0280a c0280a = new C0280a(context);
        c0280a.setText(str);
        c0280a.setAllCaps(false);
        c0280a.setMinHeight(0);
        c0280a.setMinWidth(0);
        c0280a.setMinimumHeight(0);
        c0280a.setMinimumWidth(0);
        c0280a.setStateListAnimator(null);
        c0280a.setIncludeFontPadding(false);
        c0280a.setTextSize(2, 15.0f);
        c0280a.setPadding(m56r(context, 14), 0, m56r(context, 14), 0);
        c0280a.setGravity(17);
        c0280a.setLayoutParams(new LinearLayout.LayoutParams(-1, m56r(context, 52)));
        return c0280a;
    }

    /* JADX INFO: renamed from: h0 */
    public static final C0026p m46h0(InterfaceC0092u0 interfaceC0092u0) {
        interfaceC0092u0.getClass();
        if (interfaceC0092u0.equals(C0084q0.f182a)) {
            return new C0026p("idle", "none", "", false);
        }
        if (interfaceC0092u0 instanceof C0070j0) {
            return new C0026p("action_required", "unknown_sources_permission", "", true);
        }
        if (interfaceC0092u0 instanceof C0072k0) {
            return m9E("waiting_result");
        }
        if (interfaceC0092u0 instanceof C0074l0) {
            return m9E("user_action_required");
        }
        if (interfaceC0092u0 instanceof C0076m0) {
            return m9E("vpn_permission_required");
        }
        if (interfaceC0092u0 instanceof C0078n0) {
            return m9E("checking_permission");
        }
        if (interfaceC0092u0 instanceof C0080o0) {
            return m9E("checking_vpn");
        }
        if (interfaceC0092u0 instanceof C0086r0) {
            return m9E("starting_installer");
        }
        if (interfaceC0092u0 instanceof C0090t0) {
            return m9E("verifying_result");
        }
        if (interfaceC0092u0 instanceof C0088s0) {
            return m9E("finalizing_install");
        }
        if (!(interfaceC0092u0 instanceof C0082p0)) {
            throw new C0337m();
        }
        C0082p0 c0082p0 = (C0082p0) interfaceC0092u0;
        return new C0026p("failure", c0082p0.f179b.f143b, c0082p0.f180c, false);
    }

    /* JADX INFO: renamed from: i */
    public static final LinearLayout m47i(Context context, int i2) {
        context.getClass();
        LinearLayout linearLayoutM51m = m51m(context, 0, 3);
        linearLayoutM51m.setBackground(m22R(context, -14800581, 16.0f, -13418155, 8));
        linearLayoutM51m.setPadding(m56r(context, i2), m56r(context, i2), m56r(context, i2), m56r(context, i2));
        linearLayoutM51m.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return linearLayoutM51m;
    }

    /* JADX INFO: renamed from: j */
    public static void m48j(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException("fromIndex: " + i2 + ", toIndex: " + i3 + ", size: " + i4);
        }
        if (i2 <= i3) {
            return;
        }
        throw new IllegalArgumentException("fromIndex: " + i2 + " > toIndex: " + i3);
    }

    /* JADX INFO: renamed from: k */
    public static final void m49k(Closeable closeable, Throwable th) throws IllegalAccessException, IOException, InvocationTargetException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                m33b(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m50l(int i2, int i3) {
        if (i3 >= 0) {
            if (i2 < 0) {
                return 0;
            }
            return i2 > i3 ? i3 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum 0.");
    }

    /* JADX INFO: renamed from: m */
    public static LinearLayout m51m(Context context, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        context.getClass();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(m56r(context, i2), m56r(context, 0), m56r(context, i2), m56r(context, 0));
        return linearLayout;
    }

    /* JADX INFO: renamed from: n */
    public static C0280a m52n(Context context, String str, boolean z2, EnumC0281b enumC0281b) {
        C0280a c0280a = new C0280a(context);
        c0280a.setText(str);
        c0280a.setAllCaps(false);
        c0280a.setMinWidth(0);
        c0280a.setMinimumWidth(0);
        c0280a.setMinHeight(0);
        c0280a.setMinimumHeight(0);
        c0280a.setStateListAnimator(null);
        c0280a.setIncludeFontPadding(false);
        c0280a.setTextSize(2, 13.0f);
        c0280a.setPadding(m56r(context, 12), 0, m56r(context, 12), 0);
        c0280a.setGravity(17);
        if (z2) {
            c0280a.setBackground(m19O(context, -13058568, 10.0f, null, Color.argb(m50l(40, 255), Color.red(-1), Color.green(-1), Color.blue(-1)), 12));
            c0280a.setTextColor(-1);
            c0280a.setTypeface(c0280a.getTypeface(), 1);
        } else {
            c0280a.setBackground(m19O(context, 0, 10.0f, null, -15971730, 12));
            c0280a.setTextColor(-7035976);
        }
        c0280a.setCompoundDrawablesWithIntrinsicBounds(new C0282c(enumC0281b, z2 ? -1 : -7035976, m56r(context, 16)), (Drawable) null, (Drawable) null, (Drawable) null);
        c0280a.setCompoundDrawablePadding(m56r(context, 6));
        c0280a.setLayoutParams(new LinearLayout.LayoutParams(-2, m56r(context, 40)));
        return c0280a;
    }

    /* JADX INFO: renamed from: o */
    public static final void m53o(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[65536];
        int i2 = inputStream.read(bArr);
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            i2 = inputStream.read(bArr);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final LinearLayout m54p(Context context) {
        LinearLayout linearLayoutM51m = m51m(context, 0, 3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-14800581);
        gradientDrawable.setCornerRadii(new float[]{m57s(context, 20.0f), m57s(context, 20.0f), m57s(context, 20.0f), m57s(context, 20.0f), 0.0f, 0.0f, 0.0f, 0.0f});
        linearLayoutM51m.setBackground(gradientDrawable);
        return linearLayoutM51m;
    }

    /* JADX INFO: renamed from: q */
    public static final View m55q(CalendarProvider calendarProvider) {
        View view = new View(calendarProvider);
        view.setBackgroundColor(-13418155);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, m56r(calendarProvider, 1)));
        return view;
    }

    /* JADX INFO: renamed from: r */
    public static final int m56r(Context context, int i2) {
        context.getClass();
        return m20P(i2 * context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: s */
    public static final float m57s(Context context, float f2) {
        context.getClass();
        return f2 * context.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0327 A[Catch: all -> 0x02ec, TryCatch #7 {all -> 0x02ec, blocks: (B:88:0x02ce, B:90:0x02d9, B:95:0x02ef, B:99:0x02f6, B:101:0x0327, B:103:0x0338, B:104:0x033c, B:106:0x0348, B:107:0x0371), top: B:123:0x02ce }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0348 A[Catch: all -> 0x02ec, LOOP:5: B:105:0x0346->B:106:0x0348, LOOP_END, TryCatch #7 {all -> 0x02ec, blocks: (B:88:0x02ce, B:90:0x02d9, B:95:0x02ef, B:99:0x02f6, B:101:0x0327, B:103:0x0338, B:104:0x033c, B:106:0x0348, B:107:0x0371), top: B:123:0x02ce }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:? A[LOOP:3: B:89:0x02d7->B:148:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0338 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x0325 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0195  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f9 A[Catch: all -> 0x025c, TryCatch #8 {, blocks: (B:60:0x01e7, B:62:0x01f9, B:64:0x020a, B:65:0x020e, B:67:0x021a, B:68:0x0243), top: B:125:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x021a A[Catch: all -> 0x025c, LOOP:2: B:66:0x0218->B:67:0x021a, LOOP_END, TryCatch #8 {, blocks: (B:60:0x01e7, B:62:0x01f9, B:64:0x020a, B:65:0x020e, B:67:0x021a, B:68:0x0243), top: B:125:0x01e7 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x025f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0264  */
    /* JADX WARN: Code duplicated, block: B:79:0x026e  */
    /* JADX WARN: Code duplicated, block: B:81:0x029d  */
    /* JADX WARN: Code duplicated, block: B:83:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:85:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x02d9 A[Catch: all -> 0x02ec, TryCatch #7 {all -> 0x02ec, blocks: (B:88:0x02ce, B:90:0x02d9, B:95:0x02ef, B:99:0x02f6, B:101:0x0327, B:103:0x0338, B:104:0x033c, B:106:0x0348, B:107:0x0371), top: B:123:0x02ce }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02f3 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:99:0x02f6 A[Catch: all -> 0x02ec, TRY_ENTER, TryCatch #7 {all -> 0x02ec, blocks: (B:88:0x02ce, B:90:0x02d9, B:95:0x02ef, B:99:0x02f6, B:101:0x0327, B:103:0x0338, B:104:0x033c, B:106:0x0348, B:107:0x0371), top: B:123:0x02ce }] */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x01ca, please report this as an issue */
    /* JADX INFO: renamed from: t */
    public static ArrayList m58t(Context context) {
        int i2;
        int i3;
        Object c0271h;
        String message;
        Object obj;
        Object obj2;
        String str;
        ArrayList arrayListM262g;
        int size;
        int i4;
        C0268e c0268e;
        ArrayList arrayList;
        int size2;
        int i5;
        JSONArray jSONArray;
        int size3;
        int i6;
        Object obj3;
        Object obj4;
        Object obj5;
        String str2;
        ArrayList arrayListM262g2;
        ArrayList arrayList2;
        int size4;
        int i7;
        JSONArray jSONArray2;
        int size5;
        int i8;
        Object obj6;
        Object c0272i;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        C0246f c0246f = new C0246f(applicationContext, 2);
        ArrayList arrayListM262g3 = c0246f.m262g();
        Log.i("ShellStats", "开始发送：待发送事件 " + arrayListM262g3.size() + " 个");
        ArrayList arrayList3 = new ArrayList();
        int size6 = arrayListM262g3.size();
        for (int i9 = 0; i9 < size6; i9 = i3) {
            int i10 = i9 + 1;
            C0268e c0268e2 = (C0268e) arrayListM262g3.get(i9);
            String str3 = c0268e2.f626b;
            String str4 = c0268e2.f627c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList4 = arrayListM262g3;
            Log.i("ShellStats", "发起上报请求：".concat(str3));
            try {
                URLConnection uRLConnectionOpenConnection = new URL(str3).openConnection();
                uRLConnectionOpenConnection.getClass();
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                i2 = size6;
                try {
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(15000);
                    i3 = i10;
                    try {
                        httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                        httpURLConnection.setRequestProperty("Accept", "application/json");
                        try {
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            try {
                                byte[] bytes = str4.getBytes(AbstractC0283a.f652a);
                                bytes.getClass();
                                outputStream.write(bytes);
                                outputStream.close();
                                int responseCode = httpURLConnection.getResponseCode();
                                if (200 > responseCode || responseCode >= 300) {
                                    if (responseCode == 408 || responseCode == 429) {
                                        Log.w("ShellStats", "上报可重试：status=" + responseCode + "，耗时 " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                                        c0272i = new C0272i(Integer.valueOf(responseCode));
                                    } else if (500 > responseCode || responseCode >= 600) {
                                        Log.w("ShellStats", "上报永久失败：status=" + responseCode + "，耗时 " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                                        c0272i = new C0271h(Integer.valueOf(responseCode));
                                    } else {
                                        Log.w("ShellStats", "上报可重试（服务端错误）：status=" + responseCode + "，耗时 " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                                        c0272i = new C0272i(Integer.valueOf(responseCode));
                                    }
                                    c0271h = c0272i;
                                } else {
                                    Log.i("ShellStats", "上报成功：status=" + responseCode + "，耗时 " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                                    c0271h = C0273j.f637a;
                                }
                                httpURLConnection.disconnect();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    m49k(outputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            httpURLConnection.disconnect();
                            throw th3;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        Log.w("ShellStats", "上报网络异常：" + message + "，耗时 " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                        c0271h = new C0272i(null);
                    } catch (IllegalArgumentException unused) {
                        Log.w("ShellStats", "上报地址非法，永久失败：".concat(str3));
                        c0271h = new C0271h(null);
                    }
                } catch (IOException e3) {
                    e = e3;
                    i3 = i10;
                    message = e.getMessage();
                    if (message == null) {
                        message = e.getClass().getSimpleName();
                    }
                    Log.w("ShellStats", "上报网络异常：" + message + "，耗时 " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                    c0271h = new C0272i(null);
                    if (c0271h.equals(C0273j.f637a)) {
                        Log.i("ShellStats", "事件 " + c0268e2.f625a + " 上报成功，从 outbox 移除");
                        str2 = c0268e2.f625a;
                        synchronized (c0246f) {
                            arrayListM262g2 = c0246f.m262g();
                            arrayList2 = new ArrayList();
                            size4 = arrayListM262g2.size();
                            i7 = 0;
                            while (i7 < size4) {
                                obj6 = arrayListM262g2.get(i7);
                                i7++;
                                if (!((C0268e) obj6).f625a.equals(str2)) {
                                    arrayList2.add(obj6);
                                }
                            }
                            jSONArray2 = new JSONArray();
                            size5 = arrayList2.size();
                            i8 = 0;
                            while (i8 < size5) {
                                Object obj7 = arrayList2.get(i8);
                                i8++;
                                C0268e c0268e3 = (C0268e) obj7;
                                c0268e3.getClass();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("eventId", c0268e3.f625a);
                                jSONObject.put("apiUrl", c0268e3.f626b);
                                jSONObject.put("body", c0268e3.f627c);
                                jSONArray2.put(jSONObject);
                            }
                            c0246f.m267l("pending", jSONArray2);
                            arrayList3.add(new C0264a(c0268e2.f625a, null, EnumC0265b.f614b));
                        }
                    } else {
                        obj = null;
                        if (c0271h instanceof C0272i) {
                            String str5 = c0268e2.f625a;
                            C0272i c0272i2 = (C0272i) c0271h;
                            obj5 = c0272i2.f636a;
                            if (obj5 == null) {
                                obj5 = "网络异常";
                            }
                            Log.w("ShellStats", "事件 " + str5 + " 上报失败（可重试，status=" + obj5 + "），保留待下次重试");
                            arrayList3.add(new C0264a(c0268e2.f625a, c0272i2.f636a, EnumC0265b.f615c));
                        } else {
                            if (!(c0271h instanceof C0271h)) {
                                throw new C0337m();
                            }
                            String str6 = c0268e2.f625a;
                            C0271h c0271h2 = (C0271h) c0271h;
                            obj2 = c0271h2.f635a;
                            if (obj2 == null) {
                                obj2 = "地址非法";
                            }
                            Log.w("ShellStats", "事件 " + str6 + " 上报永久失败（status=" + obj2 + "），移入失败区不再重试");
                            str = c0268e2.f625a;
                            synchronized (c0246f) {
                                try {
                                    arrayListM262g = c0246f.m262g();
                                    size = arrayListM262g.size();
                                    i4 = 0;
                                    while (i4 < size) {
                                        obj4 = arrayListM262g.get(i4);
                                        i4++;
                                        if (((C0268e) obj4).f625a.equals(str)) {
                                            obj = obj4;
                                            break;
                                        }
                                    }
                                    c0268e = (C0268e) obj;
                                    if (c0268e != null) {
                                        JSONArray jSONArrayM261f = c0246f.m261f("failed");
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("eventId", c0268e.f625a);
                                        jSONObject2.put("apiUrl", c0268e.f626b);
                                        jSONObject2.put("body", c0268e.f627c);
                                        jSONArrayM261f.put(jSONObject2);
                                        arrayList = new ArrayList();
                                        size2 = arrayListM262g.size();
                                        i5 = 0;
                                        while (i5 < size2) {
                                            obj3 = arrayListM262g.get(i5);
                                            i5++;
                                            if (!((C0268e) obj3).f625a.equals(str)) {
                                                arrayList.add(obj3);
                                            }
                                        }
                                        jSONArray = new JSONArray();
                                        size3 = arrayList.size();
                                        i6 = 0;
                                        while (i6 < size3) {
                                            Object obj8 = arrayList.get(i6);
                                            i6++;
                                            C0268e c0268e4 = (C0268e) obj8;
                                            c0268e4.getClass();
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put("eventId", c0268e4.f625a);
                                            jSONObject3.put("apiUrl", c0268e4.f626b);
                                            jSONObject3.put("body", c0268e4.f627c);
                                            jSONArray.put(jSONObject3);
                                        }
                                        c0246f.m267l("pending", jSONArray);
                                        c0246f.m267l("failed", jSONArrayM261f);
                                    }
                                    arrayList3.add(new C0264a(c0268e2.f625a, c0271h2.f635a, EnumC0265b.f616d));
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                            }
                        }
                    }
                    arrayListM262g3 = arrayList4;
                    size6 = i2;
                } catch (IllegalArgumentException unused2) {
                    i3 = i10;
                    Log.w("ShellStats", "上报地址非法，永久失败：".concat(str3));
                    c0271h = new C0271h(null);
                    if (c0271h.equals(C0273j.f637a)) {
                        Log.i("ShellStats", "事件 " + c0268e2.f625a + " 上报成功，从 outbox 移除");
                        str2 = c0268e2.f625a;
                        synchronized (c0246f) {
                            arrayListM262g2 = c0246f.m262g();
                            arrayList2 = new ArrayList();
                            size4 = arrayListM262g2.size();
                            i7 = 0;
                            while (i7 < size4) {
                                obj6 = arrayListM262g2.get(i7);
                                i7++;
                                if (!((C0268e) obj6).f625a.equals(str2)) {
                                    arrayList2.add(obj6);
                                }
                            }
                            jSONArray2 = new JSONArray();
                            size5 = arrayList2.size();
                            i8 = 0;
                            while (i8 < size5) {
                                Object obj9 = arrayList2.get(i8);
                                i8++;
                                C0268e c0268e5 = (C0268e) obj9;
                                c0268e5.getClass();
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("eventId", c0268e5.f625a);
                                jSONObject4.put("apiUrl", c0268e5.f626b);
                                jSONObject4.put("body", c0268e5.f627c);
                                jSONArray2.put(jSONObject4);
                            }
                            c0246f.m267l("pending", jSONArray2);
                            arrayList3.add(new C0264a(c0268e2.f625a, null, EnumC0265b.f614b));
                        }
                    } else {
                        obj = null;
                        if (c0271h instanceof C0272i) {
                            String str7 = c0268e2.f625a;
                            C0272i c0272i3 = (C0272i) c0271h;
                            obj5 = c0272i3.f636a;
                            if (obj5 == null) {
                                obj5 = "网络异常";
                            }
                            Log.w("ShellStats", "事件 " + str7 + " 上报失败（可重试，status=" + obj5 + "），保留待下次重试");
                            arrayList3.add(new C0264a(c0268e2.f625a, c0272i3.f636a, EnumC0265b.f615c));
                        } else {
                            if (!(c0271h instanceof C0271h)) {
                                throw new C0337m();
                            }
                            String str8 = c0268e2.f625a;
                            C0271h c0271h3 = (C0271h) c0271h;
                            obj2 = c0271h3.f635a;
                            if (obj2 == null) {
                                obj2 = "地址非法";
                            }
                            Log.w("ShellStats", "事件 " + str8 + " 上报永久失败（status=" + obj2 + "），移入失败区不再重试");
                            str = c0268e2.f625a;
                            synchronized (c0246f) {
                                arrayListM262g = c0246f.m262g();
                                size = arrayListM262g.size();
                                i4 = 0;
                                while (i4 < size) {
                                    obj4 = arrayListM262g.get(i4);
                                    i4++;
                                    if (((C0268e) obj4).f625a.equals(str)) {
                                        obj = obj4;
                                        break;
                                    }
                                }
                                c0268e = (C0268e) obj;
                                if (c0268e != null) {
                                    JSONArray jSONArrayM261f2 = c0246f.m261f("failed");
                                    JSONObject jSONObject5 = new JSONObject();
                                    jSONObject5.put("eventId", c0268e.f625a);
                                    jSONObject5.put("apiUrl", c0268e.f626b);
                                    jSONObject5.put("body", c0268e.f627c);
                                    jSONArrayM261f2.put(jSONObject5);
                                    arrayList = new ArrayList();
                                    size2 = arrayListM262g.size();
                                    i5 = 0;
                                    while (i5 < size2) {
                                        obj3 = arrayListM262g.get(i5);
                                        i5++;
                                        if (!((C0268e) obj3).f625a.equals(str)) {
                                            arrayList.add(obj3);
                                        }
                                    }
                                    jSONArray = new JSONArray();
                                    size3 = arrayList.size();
                                    i6 = 0;
                                    while (i6 < size3) {
                                        Object obj10 = arrayList.get(i6);
                                        i6++;
                                        C0268e c0268e6 = (C0268e) obj10;
                                        c0268e6.getClass();
                                        JSONObject jSONObject6 = new JSONObject();
                                        jSONObject6.put("eventId", c0268e6.f625a);
                                        jSONObject6.put("apiUrl", c0268e6.f626b);
                                        jSONObject6.put("body", c0268e6.f627c);
                                        jSONArray.put(jSONObject6);
                                    }
                                    c0246f.m267l("pending", jSONArray);
                                    c0246f.m267l("failed", jSONArrayM261f2);
                                }
                                arrayList3.add(new C0264a(c0268e2.f625a, c0271h3.f635a, EnumC0265b.f616d));
                            }
                        }
                    }
                    arrayListM262g3 = arrayList4;
                    size6 = i2;
                }
            } catch (IOException e4) {
                e = e4;
                i2 = size6;
            } catch (IllegalArgumentException unused3) {
                i2 = size6;
            }
            if (c0271h.equals(C0273j.f637a)) {
                Log.i("ShellStats", "事件 " + c0268e2.f625a + " 上报成功，从 outbox 移除");
                str2 = c0268e2.f625a;
                synchronized (c0246f) {
                    arrayListM262g2 = c0246f.m262g();
                    arrayList2 = new ArrayList();
                    size4 = arrayListM262g2.size();
                    i7 = 0;
                    while (i7 < size4) {
                        obj6 = arrayListM262g2.get(i7);
                        i7++;
                        if (!((C0268e) obj6).f625a.equals(str2)) {
                            arrayList2.add(obj6);
                        }
                    }
                    jSONArray2 = new JSONArray();
                    size5 = arrayList2.size();
                    i8 = 0;
                    while (i8 < size5) {
                        Object obj11 = arrayList2.get(i8);
                        i8++;
                        C0268e c0268e7 = (C0268e) obj11;
                        c0268e7.getClass();
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("eventId", c0268e7.f625a);
                        jSONObject7.put("apiUrl", c0268e7.f626b);
                        jSONObject7.put("body", c0268e7.f627c);
                        jSONArray2.put(jSONObject7);
                    }
                    c0246f.m267l("pending", jSONArray2);
                }
                arrayList3.add(new C0264a(c0268e2.f625a, null, EnumC0265b.f614b));
            } else {
                obj = null;
                if (c0271h instanceof C0272i) {
                    String str9 = c0268e2.f625a;
                    C0272i c0272i4 = (C0272i) c0271h;
                    obj5 = c0272i4.f636a;
                    if (obj5 == null) {
                        obj5 = "网络异常";
                    }
                    Log.w("ShellStats", "事件 " + str9 + " 上报失败（可重试，status=" + obj5 + "），保留待下次重试");
                    arrayList3.add(new C0264a(c0268e2.f625a, c0272i4.f636a, EnumC0265b.f615c));
                } else {
                    if (!(c0271h instanceof C0271h)) {
                        throw new C0337m();
                    }
                    String str10 = c0268e2.f625a;
                    C0271h c0271h4 = (C0271h) c0271h;
                    obj2 = c0271h4.f635a;
                    if (obj2 == null) {
                        obj2 = "地址非法";
                    }
                    Log.w("ShellStats", "事件 " + str10 + " 上报永久失败（status=" + obj2 + "），移入失败区不再重试");
                    str = c0268e2.f625a;
                    synchronized (c0246f) {
                        arrayListM262g = c0246f.m262g();
                        size = arrayListM262g.size();
                        i4 = 0;
                        while (i4 < size) {
                            obj4 = arrayListM262g.get(i4);
                            i4++;
                            if (((C0268e) obj4).f625a.equals(str)) {
                                obj = obj4;
                                break;
                            }
                        }
                        c0268e = (C0268e) obj;
                        if (c0268e != null) {
                            JSONArray jSONArrayM261f3 = c0246f.m261f("failed");
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("eventId", c0268e.f625a);
                            jSONObject8.put("apiUrl", c0268e.f626b);
                            jSONObject8.put("body", c0268e.f627c);
                            jSONArrayM261f3.put(jSONObject8);
                            arrayList = new ArrayList();
                            size2 = arrayListM262g.size();
                            i5 = 0;
                            while (i5 < size2) {
                                obj3 = arrayListM262g.get(i5);
                                i5++;
                                if (!((C0268e) obj3).f625a.equals(str)) {
                                    arrayList.add(obj3);
                                }
                            }
                            jSONArray = new JSONArray();
                            size3 = arrayList.size();
                            i6 = 0;
                            while (i6 < size3) {
                                Object obj12 = arrayList.get(i6);
                                i6++;
                                C0268e c0268e8 = (C0268e) obj12;
                                c0268e8.getClass();
                                JSONObject jSONObject9 = new JSONObject();
                                jSONObject9.put("eventId", c0268e8.f625a);
                                jSONObject9.put("apiUrl", c0268e8.f626b);
                                jSONObject9.put("body", c0268e8.f627c);
                                jSONArray.put(jSONObject9);
                            }
                            c0246f.m267l("pending", jSONArray);
                            c0246f.m267l("failed", jSONArrayM261f3);
                        }
                    }
                    arrayList3.add(new C0264a(c0268e2.f625a, c0271h4.f635a, EnumC0265b.f616d));
                }
            }
            arrayListM262g3 = arrayList4;
            size6 = i2;
        }
        Log.i("ShellStats", "发送结束：共处理 " + arrayList3.size() + " 个事件");
        return arrayList3;
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m59u(char c2, char c3, boolean z2) {
        if (c2 == c3) {
            return true;
        }
        if (!z2) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX INFO: renamed from: v */
    public static void m60v(LinearLayout linearLayout) {
        linearLayout.getClass();
        linearLayout.animate().cancel();
        linearLayout.animate().alpha(0.0f).setDuration(180L).withEndAction(new RunnableC0168a(linearLayout, 1)).start();
    }

    /* JADX INFO: renamed from: w */
    public static C0096w0 m61w(C0094v0 c0094v0, EnumC0058d0 enumC0058d0, String str) {
        return new C0096w0(new C0082p0(c0094v0, enumC0058d0, str), AbstractC0439h.m494i0(C0075m.f172a, C0059e.f144a));
    }

    /* JADX INFO: renamed from: x */
    public static C0280a m62x(Activity activity, String str, int i2) {
        int i3 = (i2 & 2) != 0 ? -13058568 : -429290;
        C0280a c0280aM45h = m45h(activity, str);
        c0280aM45h.setBackground(m19O(activity, i3, 12.0f, null, Color.argb(m50l(40, 255), Color.red(-1), Color.green(-1), Color.blue(-1)), 12));
        c0280aM45h.setTextColor(-1);
        c0280aM45h.setTypeface(c0280aM45h.getTypeface(), 1);
        return c0280aM45h;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, v.b] */
    /* JADX INFO: renamed from: y */
    public static final C0001b m63y(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        return (C0001b) ((SimpleAdapter) applicationContext).f589a.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: z */
    public static final Class m64z(C0171c c0171c) {
        c0171c.getClass();
        Class cls = c0171c.f318a;
        if (cls.isPrimitive()) {
            String name = cls.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return cls;
    }
}
