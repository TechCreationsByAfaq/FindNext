package I;

import B0.InterfaceC0066p;
import M0.G;
import M0.I;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import d4.AbstractC0984a;
import k0.C1244d;
import l0.M;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final C0256c f2911a;

    /* renamed from: b, reason: collision with root package name */
    public final v f2912b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2913c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2914d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2915e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2916f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2917h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2918i;
    public S0.B j;

    /* renamed from: k, reason: collision with root package name */
    public G f2919k;

    /* renamed from: l, reason: collision with root package name */
    public S0.v f2920l;

    /* renamed from: m, reason: collision with root package name */
    public C1244d f2921m;

    /* renamed from: n, reason: collision with root package name */
    public C1244d f2922n;

    /* renamed from: o, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f2923o;

    /* renamed from: p, reason: collision with root package name */
    public final float[] f2924p;

    /* renamed from: q, reason: collision with root package name */
    public final Matrix f2925q;

    public y(C0256c r12, v r22) {
        this.f2911a = r12;
        this.f2912b = r22;
        this.f2913c = new Object();
        this.f2923o = new CursorAnchorInfo.Builder();
        this.f2924p = l0.G.a();
        this.f2925q = new Matrix();
    }

    public final void a() {
        v r12 = this.f2912b;
        InputMethodManager r22 = r12.K();
        View r32 = (View) r12.f2902b;
        if (r22.isActive(r32) == true) goto L5;
        return;
    L5:
        if (this.j != null) goto L7;
        return;
    L7:
        if (this.f2920l != null) goto L9;
        return;
    L9:
        if (this.f2919k != null) goto L11;
        return;
    L11:
        if (this.f2921m != null) goto L13;
        return;
    L13:
        if (this.f2922n == null) goto L95;
        float[] r23 = this.f2924p;
        l0.G.d(r23);
        InterfaceC0066p r42 = (InterfaceC0066p) this.f2911a.f2868a.f2910v.getValue();
        if (r42 != null) goto L18;
    L24:
        C1244d r43 = this.f2922n;
        kotlin.jvm.internal.l.d(r43);
        float r44 = -r43.f12875a;
        C1244d r52 = this.f2922n;
        kotlin.jvm.internal.l.d(r52);
        l0.G.h(r23, r44, -r52.f12876b);
        Matrix r45 = this.f2925q;
        M.x(r45, r23);
        S0.B r24 = this.j;
        kotlin.jvm.internal.l.d(r24);
        S0.v r53 = this.f2920l;
        kotlin.jvm.internal.l.d(r53);
        G r6 = this.f2919k;
        kotlin.jvm.internal.l.d(r6);
        C1244d r7 = this.f2921m;
        kotlin.jvm.internal.l.d(r7);
        C1244d r8 = this.f2922n;
        kotlin.jvm.internal.l.d(r8);
        boolean r9 = this.f2916f;
        boolean r10 = this.g;
        boolean r11 = this.f2917h;
        boolean r122 = this.f2918i;
        CursorAnchorInfo.Builder r15 = this.f2923o;
        r15.reset();
        r15.setMatrix(r45);
        long r13 = r24.f6626b;
        int r46 = I.e(r13);
        r15.setSelectionRange(r46, I.d(r13));
        X0.h r14 = X0.h.f7270b;
        if (r9 == false) goto L44;
        if (r46 < 0) goto L44;
        int r47 = r53.b(r46);
        C1244d r92 = r6.c(r47);
        float r142 = AbstractC0984a.v(r92.f12875a, 0.0f, (int) (r6.f3704c >> 32));
        boolean r02 = v0.c.B(r7, r142, r92.f12876b);
        boolean r132 = v0.c.B(r7, r142, r92.f12878d);
        View r21 = r32;
        if (r6.a(r47) != r14) goto L31;
        boolean r48 = true;
    L32:
        if (r02 == true) goto L36;
        if (r132 == true) goto L36;
        int r16 = 0;
    L37:
        if (r02 == false) goto L39;
        if (r132 == false) goto L39;
    L40:
        if (r48 == false) goto L42;
        int r03 = r16 | 4;
    L43:
        float r49 = r92.f12876b;
        float r93 = r92.f12878d;
        X0.h r33 = r14;
        v r222 = r12;
        CursorAnchorInfo.Builder r17 = r15;
        r15.setInsertionMarkerLocation(r142, r49, r93, r93, r03);
    L45:
        if (r10 == false) goto L77;
        int r04 = -1;
        I r410 = r24.f6627c;
        if (r410 == null) goto L49;
        int r94 = I.e(r410.f3714a);
    L50:
        if (r410 == null) goto L52;
        r04 = I.d(r410.f3714a);
    L52:
        if (r94 < 0) goto L77;
        if (r94 >= r04) goto L77;
        r17.setComposingText(r94, r24.f6625a.f3739a.subSequence(r94, r04));
        int r25 = r53.b(r94);
        int r411 = r53.b(r04);
        float[] r102 = new float[(r411 - r25) * 4];
        r6.f3703b.a(I2.b.p(r25, r411), r102);
    L55:
        if (r94 >= r04) goto L77;
        int r412 = r53.b(r94);
        int r133 = (r412 - r25) * 4;
        float r152 = r102[r133];
        float r143 = r102[r133 + 1];
        int r232 = r04;
        float r05 = r102[r133 + 2];
        float r134 = r102[r133 + 3];
        int r242 = r25;
        if (r7.f12877c > r152) goto L59;
    L67:
        int r26 = 0;
    L69:
        if (v0.c.B(r7, r152, r143) == true) goto L71;
    L72:
        r26 = r26 | 2;
    L74:
        if (r6.a(r412) != r33) goto L76;
        r26 = r26 | 4;
    L76:
        r17.addCharacterBounds(r94, r152, r143, r05, r134, r26);
        r94 = r94 + 1;
        r04 = r232;
        r25 = r242;
        goto L55
    L71:
        if (v0.c.B(r7, r05, r134) == true) goto L74;
    L59:
        if (r05 <= r7.f12875a) goto L67;
        if (r7.f12878d <= r143) goto L67;
        if (r134 <= r7.f12876b) goto L67;
        r26 = 1;
        goto L69
    L49:
        r94 = -1;
    L77:
        int r06 = Build.VERSION.SDK_INT;
        if (r06 < 33) goto L82;
        if (r11 == false) goto L82;
        k.a(r17, r8);
    L82:
        if (r06 < 34) goto L85;
        if (r122 == false) goto L85;
        l.a(r17, r6, r7);
    L85:
        r222.K().updateCursorAnchorInfo(r21, r17.build());
        this.f2915e = false;
        return;
    L42:
        r03 = r16;
    L39:
        r16 = r16 | 2;
    L36:
        r16 = 1;
        goto L37
    L31:
        r48 = false;
    L44:
        r222 = r12;
        r21 = r32;
        r33 = r14;
        r17 = r15;
        goto L45
    L18:
        if (r42.E() == true) goto L21;
        r42 = null;
    L21:
        if (r42 == null) goto L24;
        r42.I(r23);
        goto L24
    }
}
