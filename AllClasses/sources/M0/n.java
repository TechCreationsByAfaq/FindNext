package M0;

import B3.C0098x;
import a.AbstractC0552a;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import java.util.ArrayList;
import java.util.List;
import k0.C1243c;
import k0.C1244d;
import l0.AbstractC1288p;
import l0.C1289q;
import l0.P;
import l0.Q;
import l0.U;
import n0.AbstractC1390e;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import p5.AbstractC1551q;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final B3.G f3761a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3762b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3763c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3764d;

    /* renamed from: e, reason: collision with root package name */
    public final float f3765e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3766f;
    public final ArrayList g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f3767h;

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    public n(B3.G r21, long r22, int r24, boolean r25) {
        this.f3761a = r21;
        this.f3762b = r24;
        if (Y0.a.j(r22) != 0) goto L44;
        if (Y0.a.i(r22) != 0) goto L44;
        ArrayList r23 = new ArrayList();
        ArrayList r12 = (ArrayList) r21.f541f;
        int r32 = r12.size();
        int r6 = 0;
        int r11 = 0;
        float r13 = 0.0f;
    L7:
        if (r6 >= r32) goto L23;
        q r7 = (q) r12.get(r6);
        U0.d r15 = r7.f3776a;
        int r8 = Y0.a.h(r22);
        if (Y0.a.c(r22) == false) goto L13;
        int r9 = Y0.a.g(r22) - ((int) Math.ceil(r13));
        if (r9 >= 0) goto L14;
        r9 = 0;
    L14:
        C0322a r82 = new C0322a(r15, this.f3762b - r11, r25, AbstractC0552a.l(r8, r9, 5));
        float r42 = r82.b() + r13;
        N0.y r52 = r82.f3724d;
        int r152 = r11 + r52.f4112f;
        ArrayList r16 = r12;
        r23.add(new p(r82, r7.f3777b, r7.f3778c, r11, r152, r13, r42));
        if (r52.f4109c == true) goto L22;
        if (r152 != this.f3762b) goto L21;
        if (r6 != AbstractC1546l.d0((ArrayList) this.f3761a.f541f)) goto L22;
    L21:
        r6 = r6 + 1;
        r13 = r42;
        r11 = r152;
        r12 = r16;
    L22:
        boolean r14 = true;
        r13 = r42;
        r11 = r152;
    L24:
        this.f3765e = r13;
        this.f3766f = r11;
        this.f3763c = r14;
        this.f3767h = r23;
        this.f3764d = Y0.a.h(r22);
        ArrayList r17 = new ArrayList(r23.size());
        int r33 = r23.size();
        int r43 = 0;
    L26:
        if (r43 >= r33) goto L36;
        p r62 = (p) r23.get(r43);
        ?? r72 = r62.f3770a.f3726f;
        ArrayList r83 = new ArrayList(r72.size());
        int r92 = r72.size();
        int r10 = 0;
    L28:
        if (r10 >= r92) goto L34;
        C1244d r112 = (C1244d) r72.get(r10);
        if (r112 == null) goto L32;
        C1244d r113 = r112.h(I2.b.j(0.0f, r62.f3775f));
    L33:
        r83.add(r113);
        r10 = r10 + 1;
        goto L28
    L32:
        r113 = null;
        goto L33
    L34:
        AbstractC1551q.k0(r83, r17);
        r43 = r43 + 1;
        goto L26
    L36:
        if (r17.size() >= ((List) this.f3761a.f538c).size()) goto L41;
        int r26 = ((List) this.f3761a.f538c).size() - r17.size();
        ArrayList r34 = new ArrayList(r26);
        int r44 = 0;
    L38:
        if (r44 >= r26) goto L40;
        r34.add(null);
        r44 = r44 + 1;
        goto L38
    L40:
        r17 = AbstractC1545k.C0(r17, r34);
    L41:
        this.g = r17;
        return;
    L13:
        r9 = Y0.a.g(r22);
        goto L14
    L23:
        r14 = false;
    L44:
        throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
    }

    public static void g(n r14, l0.r r15, AbstractC1288p r16, float r17, Q r18, X0.j r19, AbstractC1390e r20) {
        r15.p();
        ArrayList r22 = r14.f3767h;
        if (r22.size() > 1) goto L7;
        U0.i.a(r14, r15, r16, r17, r18, r19, r20);
    L17:
        r15.m();
        return;
    L7:
        if ((r16 instanceof U) == false) goto L10;
        U0.i.a(r14, r15, r16, r17, r18, r19, r20);
        goto L17
    L10:
        if ((r16 instanceof P) == false) goto L17;
        int r12 = r22.size();
        int r32 = 0;
        int r52 = 0;
        float r6 = 0.0f;
        float r7 = 0.0f;
    L12:
        if (r52 >= r12) goto L14;
        p r8 = (p) r22.get(r52);
        r7 = r7 + r8.f3770a.b();
        r6 = Math.max(r6, r8.f3770a.d());
        r52 = r52 + 1;
        goto L12
    L14:
        Shader r02 = ((P) r16).b(AbstractC0552a.r(r6, r7));
        Matrix r13 = new Matrix();
        r02.getLocalMatrix(r13);
        int r53 = r22.size();
    L15:
        if (r32 >= r53) goto L17;
        p r62 = (p) r22.get(r32);
        r62.f3770a.g(r15, new C1289q(r02), r17, r18, r19, r20);
        C0322a r63 = r62.f3770a;
        r15.i(0.0f, r63.b());
        r13.setTranslate(0.0f, -r63.b());
        r02.setLocalMatrix(r13);
        r32 = r32 + 1;
        goto L15
    }

    public final void a(long r9, float[] r11) {
        h(I.e(r9));
        i(I.d(r9));
        kotlin.jvm.internal.v r52 = new kotlin.jvm.internal.v();
        r52.f12979a = 0;
        kotlin.jvm.internal.u r6 = new kotlin.jvm.internal.u();
        v0.c.K(this.f3767h, r9, new m(r9, r11, r52, r6));
    }

    public final float b(int r42) {
        j(r42);
        ArrayList r02 = this.f3767h;
        p r03 = (p) r02.get(v0.c.I(r42, r02));
        C0322a r12 = r03.f3770a;
        int r43 = r42 - r03.f3773d;
        return r12.f3724d.e(r43) + r03.f3775f;
    }

    public final int c(float r42) {
        ArrayList r02 = this.f3767h;
        p r03 = (p) r02.get(v0.c.J(r02, r42));
        int r12 = r03.f3772c - r03.f3771b;
        int r22 = r03.f3773d;
        if (r12 == 0) goto L7;
        float r43 = r42 - r03.f3775f;
        N0.y r04 = r03.f3770a.f3724d;
        int r44 = ((int) r43) - r04.g;
        return r22 + r04.f4111e.getLineForVertical(r44);
    L7:
        return r22;
    }

    public final float d(int r42) {
        j(r42);
        ArrayList r02 = this.f3767h;
        p r03 = (p) r02.get(v0.c.I(r42, r02));
        C0322a r12 = r03.f3770a;
        int r43 = r42 - r03.f3773d;
        return r12.f3724d.g(r43) + r03.f3775f;
    }

    public final int e(long r52) {
        ArrayList r02 = this.f3767h;
        p r03 = (p) r02.get(v0.c.J(r02, C1243c.e(r52)));
        int r12 = r03.f3772c;
        int r22 = r03.f3771b;
        if ((r12 - r22) == 0) goto L7;
        long r53 = I2.b.j(C1243c.d(r52), C1243c.e(r52) - r03.f3775f);
        C0322a r04 = r03.f3770a;
        int r13 = (int) C1243c.e(r53);
        N0.y r05 = r04.f3724d;
        int r14 = r13 - r05.g;
        Layout r32 = r05.f4111e;
        int r15 = r32.getLineForVertical(r14);
        return r22 + r32.getOffsetForHorizontal(r15, (r05.b(r15) * (-1)) + C1243c.d(r53));
    L7:
        return r22;
    }

    public final long f(C1244d r13, int r14, C0098x r15) {
        ArrayList r02 = this.f3767h;
        int r12 = v0.c.J(r02, r13.f12876b);
        float r22 = ((p) r02.get(r12)).g;
        float r32 = r13.f12878d;
        if (r22 < r32) goto L5;
    L24:
        p r03 = (p) r02.get(r12);
        return r03.a(r03.f3770a.c(r13.h(I2.b.j(0.0f, -r03.f3775f)), r14, r15), true);
    L5:
        if (r12 == AbstractC1546l.d0(r02)) goto L24;
        int r23 = v0.c.J(r02, r32);
        long r6 = I.f3712b;
    L8:
        long r8 = I.f3712b;
        if (I.a(r6, r8) == false) goto L13;
        if (r12 > r23) goto L13;
        p r33 = (p) r02.get(r12);
        r6 = r33.a(r33.f3770a.c(r13.h(I2.b.j(0.0f, -r33.f3775f)), r14, r15), true);
        r12 = r12 + 1;
    L13:
        if (I.a(r6, r8) == false) goto L15;
        return r8;
    L15:
        long r10 = I.f3712b;
        if (I.a(r8, r10) == false) goto L20;
        if (r12 > r23) goto L20;
        p r34 = (p) r02.get(r23);
        r8 = r34.a(r34.f3770a.c(r13.h(I2.b.j(0.0f, -r34.f3775f)), r14, r15), true);
        r23 = r23 - 1;
    L20:
        if (I.a(r8, r10) == false) goto L23;
        return r6;
    L23:
        return I2.b.p((int) (r6 >> 32), (int) (4294967295L & r8));
    }

    public final void h(int r42) {
        B3.G r02 = this.f3761a;
        if (r42 >= 0) goto L5;
    L7:
        StringBuilder r43 = f5.f.u("offset(", r42, ") is out of bounds [0, ");
        r43.append(((C0327f) r02.f537b).f3739a.length());
        r43.append(')');
        throw new IllegalArgumentException(r43.toString().toString());
    L5:
        if (r42 >= ((C0327f) r02.f537b).f3739a.length()) goto L7;
    }

    public final void i(int r42) {
        B3.G r02 = this.f3761a;
        if (r42 >= 0) goto L5;
    L7:
        StringBuilder r43 = f5.f.u("offset(", r42, ") is out of bounds [0, ");
        r43.append(((C0327f) r02.f537b).f3739a.length());
        r43.append(']');
        throw new IllegalArgumentException(r43.toString().toString());
    L5:
        if (r42 > ((C0327f) r02.f537b).f3739a.length()) goto L7;
    }

    public final void j(int r42) {
        int r02 = this.f3766f;
        if (r42 < 0) goto L7;
        if (r42 >= r02) goto L7;
        return;
    L7:
        throw new IllegalArgumentException(("lineIndex(" + r42 + ") is out of bounds [0, " + r02 + ')').toString());
    }
}
