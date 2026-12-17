package S0;

import B.O;
import E0.Y;
import a.AbstractC0552a;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import d4.AbstractC0984a;
import k0.C1243c;
import k0.C1244d;
import l0.M;
import o5.InterfaceC1505e;

/* renamed from: S0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0508e {

    /* renamed from: a, reason: collision with root package name */
    public final E0.B f6666a;

    /* renamed from: b, reason: collision with root package name */
    public final O f6667b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6668c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6669d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6670e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6671f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6672h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6673i;
    public B j;

    /* renamed from: k, reason: collision with root package name */
    public M0.G f6674k;

    /* renamed from: l, reason: collision with root package name */
    public v f6675l;

    /* renamed from: m, reason: collision with root package name */
    public kotlin.jvm.internal.m f6676m;

    /* renamed from: n, reason: collision with root package name */
    public C1244d f6677n;

    /* renamed from: o, reason: collision with root package name */
    public C1244d f6678o;

    /* renamed from: p, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f6679p;

    /* renamed from: q, reason: collision with root package name */
    public final float[] f6680q;

    /* renamed from: r, reason: collision with root package name */
    public final Matrix f6681r;

    public C0508e(E0.B r12, O r22) {
        this.f6666a = r12;
        this.f6667b = r22;
        this.f6668c = new Object();
        this.f6676m = C0507d.f6660c;
        this.f6679p = new CursorAnchorInfo.Builder();
        this.f6680q = l0.G.a();
        this.f6681r = new Matrix();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, o5.e] */
    /* JADX WARN: Type inference failed for: r3v3, types: [B5.c, kotlin.jvm.internal.m] */
    public final void a() {
        O r12 = this.f6667b;
        ?? r22 = r12.f319c;
        InputMethodManager r32 = (InputMethodManager) r22.getValue();
        View r13 = (View) r12.f318b;
        if (r32.isActive(r13) == true) goto L5;
        return;
    L5:
        ?? r33 = this.f6676m;
        float[] r52 = this.f6680q;
        r33.invoke(new l0.G(r52));
        E0.B r34 = this.f6666a;
        r34.F();
        l0.G.g(r52, r34.f1738R);
        float r42 = C1243c.d(r34.f1742V);
        float r6 = C1243c.e(r34.f1742V);
        float[] r35 = r34.f1737Q;
        l0.G.d(r35);
        l0.G.h(r35, r42, r6);
        Y.x(r52, r35);
        Matrix r36 = this.f6681r;
        M.x(r36, r52);
        B r43 = this.j;
        kotlin.jvm.internal.l.d(r43);
        v r53 = this.f6675l;
        kotlin.jvm.internal.l.d(r53);
        M0.G r62 = this.f6674k;
        kotlin.jvm.internal.l.d(r62);
        C1244d r7 = this.f6677n;
        kotlin.jvm.internal.l.d(r7);
        C1244d r8 = this.f6678o;
        kotlin.jvm.internal.l.d(r8);
        boolean r9 = this.f6671f;
        boolean r10 = this.g;
        boolean r11 = this.f6672h;
        boolean r122 = this.f6673i;
        CursorAnchorInfo.Builder r15 = this.f6679p;
        r15.reset();
        r15.setMatrix(r36);
        long r132 = r43.f6626b;
        int r37 = M0.I.e(r132);
        r15.setSelectionRange(r37, M0.I.d(r132));
        X0.h r14 = X0.h.f7270b;
        if (r9 == false) goto L25;
        if (r37 < 0) goto L25;
        int r38 = r53.b(r37);
        C1244d r92 = r62.c(r38);
        float r142 = AbstractC0984a.v(r92.f12875a, 0.0f, (int) (r62.f3704c >> 32));
        boolean r02 = AbstractC0552a.D(r7, r142, r92.f12876b);
        boolean r133 = AbstractC0552a.D(r7, r142, r92.f12878d);
        View r21 = r13;
        if (r62.a(r38) != r14) goto L12;
        boolean r39 = true;
    L13:
        if (r02 == true) goto L17;
        if (r133 == true) goto L17;
        int r16 = 0;
    L18:
        if (r02 == false) goto L20;
        if (r133 == false) goto L20;
    L21:
        if (r39 == false) goto L23;
        int r03 = r16 | 4;
    L24:
        float r310 = r92.f12876b;
        float r93 = r92.f12878d;
        X0.h r17 = r14;
        InterfaceC1505e r222 = r22;
        CursorAnchorInfo.Builder r23 = r15;
        r15.setInsertionMarkerLocation(r142, r310, r93, r93, r03);
    L26:
        if (r10 == false) goto L58;
        int r04 = -1;
        M0.I r311 = r43.f6627c;
        if (r311 == null) goto L30;
        int r94 = M0.I.e(r311.f3714a);
    L31:
        if (r311 == null) goto L33;
        r04 = M0.I.d(r311.f3714a);
    L33:
        if (r94 < 0) goto L58;
        if (r94 >= r04) goto L58;
        r23.setComposingText(r94, r43.f6625a.f3739a.subSequence(r94, r04));
        int r312 = r53.b(r94);
        int r44 = r53.b(r04);
        float[] r102 = new float[(r44 - r312) * 4];
        r62.f3703b.a(I2.b.p(r312, r44), r102);
    L36:
        if (r94 >= r04) goto L58;
        int r45 = r53.b(r94);
        int r134 = (r45 - r312) * 4;
        float r152 = r102[r134];
        float r143 = r102[r134 + 1];
        int r232 = r04;
        float r05 = r102[r134 + 2];
        float r135 = r102[r134 + 3];
        int r24 = r312;
        if (r7.f12877c > r152) goto L40;
    L48:
        int r313 = 0;
    L50:
        if (AbstractC0552a.D(r7, r152, r143) == true) goto L52;
    L53:
        r313 = r313 | 2;
    L55:
        if (r62.a(r45) != r17) goto L57;
        r313 = r313 | 4;
    L57:
        r23.addCharacterBounds(r94, r152, r143, r05, r135, r313);
        r94 = r94 + 1;
        r04 = r232;
        r312 = r24;
        goto L36
    L52:
        if (AbstractC0552a.D(r7, r05, r135) == true) goto L55;
    L40:
        if (r05 <= r7.f12875a) goto L48;
        if (r7.f12878d <= r143) goto L48;
        if (r135 <= r7.f12876b) goto L48;
        r313 = 1;
        goto L50
    L30:
        r94 = -1;
    L58:
        int r06 = Build.VERSION.SDK_INT;
        if (r06 < 33) goto L63;
        if (r11 == false) goto L63;
        AbstractC0505b.a(r23, r8);
    L63:
        if (r06 < 34) goto L66;
        if (r122 == false) goto L66;
        AbstractC0506c.a(r23, r62, r7);
    L66:
        ((InputMethodManager) r222.getValue()).updateCursorAnchorInfo(r21, r23.build());
        this.f6670e = false;
        return;
    L23:
        r03 = r16;
    L20:
        r16 = r16 | 2;
    L17:
        r16 = 1;
        goto L18
    L12:
        r39 = false;
    L25:
        r21 = r13;
        r222 = r22;
        r17 = r14;
        r23 = r15;
        goto L26
    }
}
