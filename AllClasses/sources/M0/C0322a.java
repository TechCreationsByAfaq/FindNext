package M0;

import A.C0016j;
import B3.C0098x;
import a.AbstractC0552a;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import k0.C1244d;
import k0.C1246f;
import l0.AbstractC1276d;
import l0.AbstractC1288p;
import l0.M;
import l0.Q;
import n0.AbstractC1390e;
import p5.C1553s;

/* renamed from: M0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0322a {

    /* renamed from: a, reason: collision with root package name */
    public final U0.d f3721a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3722b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3723c;

    /* renamed from: d, reason: collision with root package name */
    public final N0.y f3724d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f3725e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f3726f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [android.text.Spannable] */
    public C0322a(U0.d r25, int r26, boolean r27, long r28) {
        this.f3721a = r25;
        this.f3722b = r26;
        this.f3723c = r28;
        if (Y0.a.i(r28) != 0) goto L164;
        if (Y0.a.j(r28) != 0) goto L164;
        if (r26 < 1) goto L162;
        J r15 = r25.f6971b;
        CharSequence r02 = r25.f6977m;
        CharSequence r03 = r02;
        if (r27 == false) goto L28;
        r03 = r02;
        if (Y0.m.a(r15.f3716a.f3679h, K2.h.B(0)) == true) goto L28;
        r03 = r02;
        if (Y0.m.a(r15.f3716a.f3679h, Y0.m.f7365c) == true) goto L28;
        s r32 = r15.f3717b;
        r03 = r02;
        if (X0.i.a(r32.f3779a, Integer.MIN_VALUE) == true) goto L28;
        int r33 = r32.f3779a;
        r03 = r02;
        if (X0.i.a(r33, 5) == true) goto L28;
        r03 = r02;
        if (X0.i.a(r33, 4) == true) goto L28;
        int r34 = r02.length();
        r03 = r02;
        if (r34 == 0) goto L28;
        if ((r02 instanceof Spannable) == false) goto L26;
        SpannableString r04 = (Spannable) r02;
    L27:
        r04.setSpan(new P0.c(), r04.length() - 1, r04.length() - 1, 33);
        r03 = r04;
        goto L28
    L26:
        r04 = new SpannableString(r02);
    L28:
        this.f3725e = r03;
        int r05 = r15.f3717b.f3779a;
        if (X0.i.a(r05, 1) == false) goto L32;
        int r16 = 3;
    L43:
        s r06 = r15.f3717b;
        boolean r17 = X0.i.a(r06.f3779a, 4);
        if (X0.d.a(r06.f3785h, 2) == true) goto L46;
        int r18 = 0;
    L50:
        int r07 = r06.g;
        int r12 = r07 & 255;
        if (D5.b.p(r12, 1) == false) goto L54;
    L52:
        int r19 = 0;
    L59:
        int r13 = (r07 >> 8) & 255;
        if (I2.b.B(r13, 1) == false) goto L63;
    L61:
        int r20 = 0;
    L71:
        int r08 = (r07 >> 16) & 255;
        if (r08 != 1) goto L74;
    L73:
        int r21 = 0;
    L77:
        if (r27 == false) goto L79;
        TextUtils.TruncateAt r23 = TextUtils.TruncateAt.END;
    L80:
        N0.y r09 = a(r16, r17 ? 1 : 0, r23, r26, r18, r19, r20, r21);
        if (r27 == true) goto L83;
    L101:
        this.f3724d = r09;
    L102:
        U0.d r010 = this.f3721a;
        B r14 = r15.f3716a;
        r010.f6976l.c(r14.f3673a.d(), AbstractC0552a.r(d(), b()), r14.f3673a.a());
        N0.y r011 = this.f3724d;
        if ((r011.f4111e.getText() instanceof Spanned) == true) goto L105;
    L104:
        W0.b[] r012 = null;
    L108:
        if (r012 == null) goto L113;
        J5.b r013 = kotlin.jvm.internal.l.i(r012);
    L111:
        if (r013.hasNext() == false) goto L113;
        ((W0.b) r013.next()).f7171c.setValue(new C1246f(AbstractC0552a.r(d(), b())));
    L113:
        CharSequence r014 = this.f3725e;
        if ((r014 instanceof Spanned) == true) goto L116;
        Object r015 = C1553s.f14914a;
    L159:
        this.f3726f = r015;
        return;
    L116:
        Spanned r110 = (Spanned) r014;
        Object[] r016 = r110.getSpans(0, r014.length(), P0.i.class);
        ArrayList r22 = new ArrayList(r016.length);
        int r35 = r016.length;
        int r42 = 0;
    L117:
        if (r42 >= r35) goto L158;
        P0.i r52 = (P0.i) r016[r42];
        int r6 = r110.getSpanStart(r52);
        int r7 = r110.getSpanEnd(r52);
        int r8 = this.f3724d.f4111e.getLineForOffset(r6);
        if (r8 < this.f3722b) goto L121;
        boolean r10 = true;
    L123:
        if (this.f3724d.f4111e.getEllipsisCount(r8) > 0) goto L125;
    L127:
        boolean r11 = false;
    L129:
        if (r7 <= this.f3724d.f(r8)) goto L131;
        boolean r72 = true;
    L132:
        if (r11 == true) goto L156;
        if (r72 == true) goto L156;
        if (r10 == true) goto L156;
        if (this.f3724d.f4111e.isRtlCharAt(r6) == false) goto L139;
        X0.h r73 = X0.h.f7270b;
    L140:
        int r74 = r73.ordinal();
        if (r74 == 0) goto L150;
        if (r74 != 1) goto L149;
        float r62 = this.f3724d.h(r6, false);
        if (r52.f5559d == false) goto L147;
        float r63 = r62 - r52.f5557b;
    L152:
        if (r52.f5559d == false) goto L155;
        float r82 = this.f3724d.d(r8) - r52.b();
        C1244d r102 = new C1244d(r63, r82, r52.f5557b + r63, r52.b() + r82);
    L157:
        r22.add(r102);
        r42 = r42 + 1;
        goto L117
    L155:
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    L147:
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    L149:
        throw new I0.f();
    L150:
        r63 = this.f3724d.h(r6, false);
        goto L152
    L139:
        r73 = X0.h.f7269a;
    L156:
        r102 = null;
        goto L157
    L131:
        r72 = false;
        goto L132
    L125:
        if (r7 <= this.f3724d.f4111e.getEllipsisStart(r8)) goto L127;
        r11 = true;
        goto L129
    L121:
        r10 = false;
        goto L123
    L158:
        r015 = r22;
        goto L159
    L105:
        Layout r017 = r011.f4111e;
        CharSequence r111 = r017.getText();
        kotlin.jvm.internal.l.e(r111, "null cannot be cast to non-null type android.text.Spanned");
        Spanned r112 = (Spanned) r111;
        if (r112.nextSpanTransition(-1, r112.length(), W0.b.class) == r112.length()) goto L104;
        CharSequence r113 = r017.getText();
        kotlin.jvm.internal.l.e(r113, "null cannot be cast to non-null type android.text.Spanned");
        r012 = (W0.b[]) ((Spanned) r113).getSpans(0, r017.getText().length(), W0.b.class);
        goto L108
    L83:
        if (r09.a() <= Y0.a.g(r28)) goto L101;
        if (r26 <= 1) goto L101;
        int r114 = Y0.a.g(r28);
        int r24 = 0;
    L86:
        int r36 = r09.f4112f;
        if (r24 >= r36) goto L92;
        if (r09.e(r24) > r114) goto L93;
        r24 = r24 + 1;
    L93:
        if (r24 >= 0) goto L95;
    L100:
        this.f3724d = r09;
        goto L102
    L95:
        if (r24 == this.f3722b) goto L100;
        if (r24 >= 1) goto L98;
        int r43 = 1;
    L99:
        r09 = a(r16, r17 ? 1 : 0, r23, r43, r18, r19, r20, r21);
        goto L100
    L98:
        r43 = r24;
        goto L99
    L92:
        r24 = r36;
        goto L93
    L79:
        r23 = null;
        goto L80
    L74:
        if (r08 != 2) goto L73;
        r21 = 1;
        goto L77
    L63:
        if (I2.b.B(r13, 2) == false) goto L66;
        r20 = 1;
        goto L71
    L66:
        if (I2.b.B(r13, 3) == false) goto L69;
        r20 = 2;
        goto L71
    L69:
        if (I2.b.B(r13, 4) == false) goto L61;
        r20 = 3;
        goto L71
    L54:
        if (D5.b.p(r12, 2) == false) goto L57;
        r19 = 1;
        goto L59
    L57:
        if (D5.b.p(r12, 3) == false) goto L52;
        r19 = 2;
        goto L59
    L46:
        if (Build.VERSION.SDK_INT > 32) goto L48;
        r18 = 2;
        goto L50
    L48:
        r18 = 4;
        goto L50
    L32:
        if (X0.i.a(r05, 2) == false) goto L35;
        r16 = 4;
        goto L43
    L35:
        if (X0.i.a(r05, 3) == false) goto L38;
        r16 = 2;
        goto L43
    L38:
        if (X0.i.a(r05, 5) == false) goto L41;
    L39:
        r16 = 0;
        goto L43
    L41:
        if (X0.i.a(r05, 6) == false) goto L39;
        r16 = 1;
        goto L43
    L162:
        throw new IllegalArgumentException("maxLines should be greater than 0");
    L164:
        throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
    }

    public final N0.y a(int r18, int r19, TextUtils.TruncateAt r20, int r21, int r22, int r23, int r24, int r25) {
        float r32 = d();
        U0.d r12 = this.f3721a;
        U0.a r26 = U0.b.f6968a;
        w r27 = r12.f6971b.f3718c;
        if (r27 == null) goto L8;
        u r28 = r27.f3793b;
        if (r28 == null) goto L8;
        boolean r29 = r28.f3790a;
    L7:
        boolean r8 = r29;
        return new N0.y(this.f3725e, r32, r12.f6976l, r18, r20, r12.f6981q, r8, r21, r23, r24, r25, r22, r19, r12.f6978n);
    L8:
        r29 = false;
        goto L7
    }

    public final float b() {
        return this.f3724d.a();
    }

    public final long c(C1244d r22, int r23, C0098x r24) {
        RectF r8 = M.C(r22);
        if (r23 != 0) goto L5;
        boolean r12 = true;
    L6:
        if (r12 == false) goto L8;
    L7:
        int r02 = 0;
    L10:
        C0016j r11 = new C0016j(r24, 10);
        int r13 = Build.VERSION.SDK_INT;
        N0.y r132 = this.f3724d;
        if (r13 < 34) goto L13;
        r132.getClass();
        int[] r03 = N0.b.f4071a.a(r132, r8, r02, r11);
        char r14 = 1;
    L47:
        if (r03 != null) goto L51;
        return I.f3712b;
    L51:
        return I2.b.p(r03[0], r03[r14]);
    L13:
        B3.G r142 = r132.c();
        Layout r15 = r132.f4111e;
        if (r02 != 1) goto L17;
        O0.e r04 = new I.v(18, r15.getText(), r132.j());
    L16:
        O0.e r7 = r04;
        int r05 = r15.getLineForVertical((int) r8.top);
        if (r8.top <= r132.e(r05)) goto L27;
        r05 = r05 + 1;
        if (r05 < r132.f4112f) goto L27;
    L26:
        r14 = 1;
        r03 = null;
    L27:
        int r17 = r05;
        int r6 = r15.getLineForVertical((int) r8.bottom);
        if (r6 == 0) goto L30;
    L32:
        int r72 = N0.t.d(r132, r15, r142, r17, r8, r7, r11, true);
    L33:
        int r62 = r17;
        if (r72 != (-1)) goto L37;
        if (r62 >= r6) goto L37;
        r17 = r62 + 1;
        r72 = N0.t.d(r132, r15, r142, r17, r8, r7, r11, true);
    L37:
        if (r72 == (-1)) goto L26;
        int r19 = r62;
        int r20 = r72;
        int r06 = N0.t.d(r132, r15, r142, r6, r8, r7, r11, false);
        int r63 = r6;
    L40:
        if (r06 != (-1)) goto L44;
        int r9 = r19;
        if (r9 >= r63) goto L44;
        int r172 = r63 - 1;
        r06 = N0.t.d(r132, r15, r142, r172, r8, r7, r11, false);
        r19 = r9;
        r63 = r172;
    L44:
        if (r06 != (-1)) goto L46;
        r03 = null;
        r14 = 1;
        goto L47
    L46:
        r14 = 1;
        r03 = new int[]{r7.c(r20 + 1), r7.d(r06 - 1)};
        goto L47
    L30:
        if (r8.bottom >= r132.g(0)) goto L32;
    L17:
        CharSequence r07 = r15.getText();
        if (r13 < 29) goto L21;
        O0.e r16 = new O0.c(r07, r132.f4107a);
    L20:
        r04 = r16;
        goto L16
    L21:
        r16 = new O0.d(r07);
        goto L20
    L8:
        if (r23 != 1) goto L7;
        r02 = 1;
        goto L10
    L5:
        r12 = false;
        goto L6
    }

    public final float d() {
        return Y0.a.h(this.f3723c);
    }

    public final void e(l0.r r6) {
        Canvas r62 = AbstractC1276d.a(r6);
        N0.y r02 = this.f3724d;
        if (r02.f4109c == false) goto L6;
        r62.save();
        r62.clipRect(0.0f, 0.0f, d(), b());
    L6:
        if (r62.getClipBounds(r02.f4119o) == false) goto L15;
        int r12 = r02.g;
        if (r12 == 0) goto L11;
        r62.translate(0.0f, r12);
    L11:
        N0.x r32 = N0.z.f4121a;
        r32.f4106a = r62;
        r02.f4111e.draw(r32);
        if (r12 == 0) goto L15;
        r62.translate(0.0f, (-1) * r12);
    L15:
        if (r02.f4109c == false) goto L18;
        r62.restore();
        return;
    }

    public final void f(l0.r r32, long r42, Q r6, X0.j r7, AbstractC1390e r8) {
        U0.e r02 = this.f3721a.f6976l;
        int r12 = r02.f6984c;
        r02.d(r42);
        r02.f(r6);
        r02.g(r7);
        r02.e(r8);
        r02.b(3);
        e(r32);
        r02.b(r12);
    }

    public final void g(l0.r r52, AbstractC1288p r6, float r7, Q r8, X0.j r9, AbstractC1390e r10) {
        U0.e r02 = this.f3721a.f6976l;
        int r12 = r02.f6984c;
        r02.c(r6, AbstractC0552a.r(d(), b()), r7);
        r02.f(r8);
        r02.g(r9);
        r02.e(r10);
        r02.b(3);
        e(r52);
        r02.b(r12);
    }
}
