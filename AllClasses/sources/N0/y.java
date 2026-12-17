package N0;

import B3.C0089n;
import B3.G;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f4107a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4108b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4109c;

    /* renamed from: d, reason: collision with root package name */
    public C0089n f4110d;

    /* renamed from: e, reason: collision with root package name */
    public final Layout f4111e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4112f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f4113h;

    /* renamed from: i, reason: collision with root package name */
    public final float f4114i;
    public final float j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f4115k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint.FontMetricsInt f4116l;

    /* renamed from: m, reason: collision with root package name */
    public final int f4117m;

    /* renamed from: n, reason: collision with root package name */
    public final P0.h[] f4118n;

    /* renamed from: o, reason: collision with root package name */
    public final Rect f4119o;

    /* renamed from: p, reason: collision with root package name */
    public G f4120p;

    public y(CharSequence r33, float r34, TextPaint r35, int r36, TextUtils.TruncateAt r37, int r38, boolean r39, int r40, int r41, int r42, int r43, int r44, int r45, n r46) {
        this.f4107a = r35;
        this.f4108b = r39;
        this.f4119o = new Rect();
        int r47 = r33.length();
        TextDirectionHeuristic r20 = z.a(r38);
        Layout.Alignment r6 = w.f4104a;
        if (r36 == 0) goto L17;
        if (r36 != 1) goto L6;
        Layout.Alignment r32 = Layout.Alignment.ALIGN_OPPOSITE;
    L12:
        Layout.Alignment r8 = r32;
        if ((r33 instanceof Spanned) == true) goto L21;
    L23:
        boolean r310 = false;
    L24:
        Trace.beginSection("TextLayout:initLayout");
        BoringLayout.Metrics r9 = r46.a();     // Catch: Throwable -> L43
        double r62 = r34;
        int r12 = (int) Math.ceil(r62);
        p r11 = t.f4090a;
        boolean r18 = true;
        if (r9 != null) goto L29;
    L45:
        this.f4115k = false;     // Catch: Throwable -> L43
        p r22 = r11;
        Layout r02 = r22.a(new v(r33, r33.length(), r35, r12, r20, r8, r40, r37, (int) Math.ceil(r62), r45, r39, r41, r42, r43, r44));     // Catch: Throwable -> L43
    L46:
        this.f4111e = r02;     // Catch: Throwable -> L43
        Trace.endSection();
        int r311 = Math.min(r02.getLineCount(), r40);
        this.f4112f = r311;
        int r63 = r311 - 1;
        if (r311 >= r40) goto L51;
    L49:
        boolean r14 = false;
    L55:
        this.f4109c = r14;
        long r7 = z.f4122b;
        if (r39 == false) goto L58;
    L88:
        long r112 = r7;
    L90:
        if ((r02.getText() instanceof Spanned) == true) goto L92;
    L91:
        P0.h[] r03 = null;
    L98:
        this.f4118n = r03;
        if (r03 == null) goto L113;
        int r312 = r03.length;
        int r72 = 0;
        int r82 = 0;
        int r142 = 0;
    L101:
        if (r72 >= r312) goto L109;
        P0.h r15 = r03[r72];
        int r13 = r15.j;
        if (r13 >= 0) goto L105;
        r82 = Math.max(r82, Math.abs(r13));
    L105:
        int r132 = r15.f5555k;
        if (r132 >= 0) goto L108;
        r142 = Math.max(r82, Math.abs(r132));
    L108:
        r72 = r72 + 1;
        goto L101
    L109:
        if (r82 != 0) goto L112;
        if (r142 != 0) goto L112;
        r7 = z.f4122b;
    L112:
        r7 = (r82 << 32) | (r142 & 4294967295L);
    L113:
        this.g = Math.max((int) (r112 >> 32), (int) (r7 >> 32));
        this.f4113h = Math.max((int) (r112 & 4294967295L), (int) (r7 & 4294967295L));
        TextPaint r04 = this.f4107a;
        P0.h[] r313 = this.f4118n;
        int r48 = this.f4112f - 1;
        Layout r52 = this.f4111e;
        if (r52.getLineStart(r48) != r52.getLineEnd(r48)) goto L130;
        if (r313 == null) goto L130;
        if (r313.length == 0) goto L130;
        SpannableString r53 = new SpannableString("\u200b");
        if (r313.length == 0) goto L129;
        P0.h r314 = r313[0];
        int r73 = r53.length();
        if (r48 != 0) goto L124;
    L126:
        boolean r133 = r314.f5550d;
    L127:
        r53.setSpan(new P0.h(r314.f5547a, r73, r133, r314.f5550d, r314.f5551e), 0, r53.length(), 33);
        StaticLayout r05 = r22.a(new v(r53, r53.length(), r04, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, r20, l.f4080a, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, null, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, 0, this.f4108b, 0, 0, 0, 0));
        Paint.FontMetricsInt r134 = new Paint.FontMetricsInt();
        int r23 = 0;
        r134.ascent = r05.getLineAscent(0);
        r134.descent = r05.getLineDescent(0);
        r134.top = r05.getLineTop(0);
        r134.bottom = r05.getLineBottom(0);
    L131:
        if (r134 == null) goto L133;
        r23 = r134.bottom - ((int) (e(r63) - g(r63)));
    L133:
        this.f4117m = r23;
        this.f4116l = r134;
        Layout r06 = this.f4111e;
        this.f4114i = v0.c.M(r06, r63, r06.getPaint());
        Layout r07 = this.f4111e;
        this.j = v0.c.N(r07, r63, r07.getPaint());
        return;
    L124:
        if (r314.f5550d == false) goto L126;
        r133 = false;
        goto L127
    L129:
        throw new NoSuchElementException("Array is empty.");
    L130:
        r23 = 0;
        r134 = null;
        goto L131
    L92:
        CharSequence r315 = r02.getText();
        kotlin.jvm.internal.l.e(r315, "null cannot be cast to non-null type android.text.Spanned");
        if (t.e((Spanned) r315, P0.h.class) == false) goto L95;
    L97:
        CharSequence r316 = r02.getText();
        kotlin.jvm.internal.l.e(r316, "null cannot be cast to non-null type android.text.Spanned");
        r03 = (P0.h[]) ((Spanned) r316).getSpans(0, r02.getText().length(), P0.h.class);
        goto L98
    L95:
        if (r02.getText().length() <= 0) goto L97;
    L58:
        if (this.f4115k == false) goto L63;
        BoringLayout r113 = (BoringLayout) r02;
        if (Build.VERSION.SDK_INT < 33) goto L62;
        boolean r114 = c.c(r113);
    L71:
        if (r114 == true) goto L88;
        TextPaint r115 = r02.getPaint();
        CharSequence r122 = r02.getText();
        Rect r135 = t.a(r115, r122, r02.getLineStart(0), r02.getLineEnd(0));
        int r152 = r02.getLineAscent(0);
        int r143 = r135.top;
        if (r143 >= r152) goto L76;
        int r153 = r152 - r143;
    L77:
        if (r311 == 1) goto L80;
        r135 = t.a(r115, r122, r02.getLineStart(r63), r02.getLineEnd(r63));
    L80:
        int r317 = r02.getLineDescent(r63);
        int r116 = r135.bottom;
        if (r116 <= r317) goto L83;
        int r117 = r116 - r317;
    L84:
        if (r153 != 0) goto L87;
        if (r117 == 0) goto L88;
    L87:
        r112 = (r153 << 32) | (r117 & 4294967295L);
        goto L90
    L83:
        r117 = r02.getBottomPadding();
        goto L84
    L76:
        r153 = r02.getTopPadding();
        goto L77
    L62:
        r114 = false;
        goto L71
    L63:
        StaticLayout r118 = (StaticLayout) r02;
        int r123 = Build.VERSION.SDK_INT;
        if (r123 < 33) goto L67;
        r18 = s.a(r118);
    L70:
        r114 = r18;
        goto L71
    L67:
        if (r123 >= 28) goto L70;
        r18 = false;
        goto L70
    L51:
        if (r02.getEllipsisCount(r63) <= 0) goto L53;
    L54:
        r14 = true;
        goto L55
    L53:
        if (r02.getLineEnd(r63) == r33.length()) goto L49;
    L29:
        if (r46.b() > r34) goto L45;
        if (r310 == true) goto L45;
        this.f4115k = true;     // Catch: Throwable -> L43
        if (r12 < 0) goto L42;
        if (r12 < 0) goto L40;
        if (Build.VERSION.SDK_INT < 33) goto L37;
        p r31 = r11;
        Layout r24 = c.a(r33, r35, r12, r8, 1.0f, 0.0f, r9, r39, true, r37, r12);     // Catch: Throwable -> L43
    L38:
        r02 = r24;
        r22 = r31;
        goto L46
    L37:
        r31 = r11;
        r24 = d.a(r33, r35, r12, r8, 1.0f, 0.0f, r9, r39, r37, r12);     // Catch: Throwable -> L43
        goto L38
    L40:
        throw new IllegalArgumentException("negative ellipsized width");     // Catch: Throwable -> L43
    L42:
        throw new IllegalArgumentException("negative width");     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        Trace.endSection();
        throw th;
    L21:
        if (((Spanned) r33).nextSpanTransition(-1, r47, P0.a.class) >= r47) goto L23;
        r310 = true;
        goto L24
    L6:
        if (r36 != 2) goto L8;
        r32 = Layout.Alignment.ALIGN_CENTER;
        goto L12
    L8:
        if (r36 != 3) goto L10;
        r32 = w.f4104a;
        goto L12
    L10:
        if (r36 == 4) goto L13;
        r32 = Layout.Alignment.ALIGN_NORMAL;
        goto L12
    L13:
        r32 = w.f4105b;
        goto L12
    L17:
        r32 = Layout.Alignment.ALIGN_NORMAL;
        goto L12
    }

    public final int a() {
        boolean r02 = this.f4109c;
        Layout r12 = this.f4111e;
        if (r02 == false) goto L5;
        int r03 = r12.getLineBottom(this.f4112f - 1);
    L7:
        return ((r03 + this.g) + this.f4113h) + this.f4117m;
    L5:
        r03 = r12.getHeight();
        goto L7
    }

    public final float b(int r22) {
        if (r22 == (this.f4112f - 1)) goto L7;
        return 0.0f;
    L7:
        return this.f4114i + this.j;
    }

    public final G c() {
        G r02 = this.f4120p;
        if (r02 != null) goto L6;
        G r03 = new G(this.f4111e);
        this.f4120p = r03;
        return r03;
    L6:
        return r02;
    }

    public final float d(int r32) {
        float r02 = this.g;
        if (r32 == (this.f4112f - 1)) goto L5;
    L7:
        float r33 = this.f4111e.getLineBaseline(r32);
    L9:
        return r02 + r33;
    L5:
        if (this.f4116l == null) goto L7;
        r33 = g(r32) - r1.ascent;
        goto L9
    }

    public final float e(int r42) {
        int r02 = this.f4112f;
        int r12 = r02 - 1;
        Layout r22 = this.f4111e;
        if (r42 == r12) goto L5;
    L8:
        float r13 = this.g + r22.getLineBottom(r42);
        if (r42 != (r02 - 1)) goto L11;
        int r43 = this.f4113h;
    L13:
        return r13 + r43;
    L11:
        r43 = 0;
        goto L13
    L5:
        if (this.f4116l == null) goto L8;
        return r22.getLineBottom(r42 - 1) + r1.bottom;
    }

    public final int f(int r32) {
        Layout r02 = this.f4111e;
        if (r02.getEllipsisStart(r32) != 0) goto L6;
        return r02.getLineEnd(r32);
    L6:
        return r02.getText().length();
    }

    public final float g(int r22) {
        float r02 = this.f4111e.getLineTop(r22);
        if (r22 != 0) goto L5;
        int r23 = 0;
    L7:
        return r02 + r23;
    L5:
        r23 = this.g;
        goto L7
    }

    public final float h(int r32, boolean r42) {
        float r43 = c().n(r32, true, r42);
        return b(this.f4111e.getLineForOffset(r32)) + r43;
    }

    public final float i(int r32, boolean r42) {
        float r43 = c().n(r32, false, r42);
        return b(this.f4111e.getLineForOffset(r32)) + r43;
    }

    public final C0089n j() {
        C0089n r02 = this.f4110d;
        if (r02 == null) goto L5;
        return r02;
    L5:
        Layout r12 = this.f4111e;
        C0089n r03 = new C0089n(r12.getText(), r12.getText().length(), this.f4107a.getTextLocale());
        this.f4110d = r03;
        return r03;
    }
}
