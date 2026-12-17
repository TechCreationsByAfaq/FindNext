package M0;

import A.X;
import B3.C0089n;
import android.graphics.RectF;
import android.text.Layout;
import java.text.BreakIterator;
import java.util.ArrayList;
import k0.C1243c;
import k0.C1244d;
import l0.C1281i;
import l0.M;
import p5.AbstractC1545k;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final F f3702a;

    /* renamed from: b, reason: collision with root package name */
    public final n f3703b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3704c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3705d;

    /* renamed from: e, reason: collision with root package name */
    public final float f3706e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f3707f;

    public G(F r22, n r32, long r42) {
        this.f3702a = r22;
        this.f3703b = r32;
        this.f3704c = r42;
        ArrayList r23 = r32.f3767h;
        float r52 = 0.0f;
        if (r23.isEmpty() == false) goto L5;
        float r43 = 0.0f;
    L6:
        this.f3705d = r43;
        if (r23.isEmpty() == true) goto L10;
        p r24 = (p) AbstractC1545k.A0(r23);
        r52 = r24.f3770a.f3724d.d(r4.f4112f - 1) + r24.f3775f;
    L10:
        this.f3706e = r52;
        this.f3707f = r32.g;
        return;
    L5:
        r43 = ((p) r23.get(0)).f3770a.f3724d.d(0);
        goto L6
    }

    public final X0.h a(int r32) {
        n r02 = this.f3703b;
        r02.i(r32);
        int r12 = ((C0327f) r02.f3761a.f537b).f3739a.length();
        ArrayList r03 = r02.f3767h;
        if (r32 != r12) goto L5;
        int r13 = AbstractC1546l.d0(r03);
    L6:
        p r04 = (p) r03.get(r13);
        C0322a r14 = r04.f3770a;
        int r33 = r04.b(r32);
        if (r14.f3724d.f4111e.isRtlCharAt(r33) == false) goto L10;
        return X0.h.f7270b;
    L10:
        return X0.h.f7269a;
    L5:
        r13 = v0.c.H(r32, r03);
        goto L6
    }

    public final C1244d b(int r10) {
        n r02 = this.f3703b;
        r02.h(r10);
        ArrayList r03 = r02.f3767h;
        p r04 = (p) r03.get(v0.c.H(r10, r03));
        C0322a r12 = r04.f3770a;
        int r102 = r04.b(r10);
        CharSequence r22 = r12.f3725e;
        if (r102 >= 0) goto L5;
    L23:
        StringBuilder r103 = f5.f.u("offset(", r102, ") is out of bounds [0,");
        r103.append(r22.length());
        r103.append(')');
        throw new IllegalArgumentException(r103.toString().toString());
    L5:
        if (r102 >= r22.length()) goto L23;
        N0.y r13 = r12.f3724d;
        Layout r23 = r13.f4111e;
        int r32 = r23.getLineForOffset(r102);
        float r42 = r13.g(r32);
        float r52 = r13.e(r32);
        if (r23.getParagraphDirection(r32) != 1) goto L9;
        boolean r33 = true;
    L10:
        boolean r24 = r23.isRtlCharAt(r102);
        if (r33 == false) goto L14;
        if (r24 == true) goto L14;
        float r25 = r13.h(r102, false);
        float r104 = r13.h(r102 + 1, true);
    L21:
        RectF r14 = new RectF(r25, r42, r104, r52);
        float r105 = r14.left;
        float r26 = r14.top;
        float r34 = r14.right;
        float r15 = r14.bottom;
        long r43 = I2.b.j(0.0f, r04.f3775f);
        return new C1244d(C1243c.d(r43) + r105, C1243c.e(r43) + r26, C1243c.d(r43) + r34, C1243c.e(r43) + r15);
    L14:
        if (r33 == false) goto L18;
        if (r24 == false) goto L18;
        float r27 = r13.i(r102, false);
        float r106 = r13.i(r102 + 1, true);
    L17:
        float r8 = r27;
        r25 = r106;
        r104 = r8;
    L18:
        if (r24 == false) goto L20;
        r27 = r13.h(r102, false);
        r106 = r13.h(r102 + 1, true);
        goto L17
    L20:
        r25 = r13.i(r102, false);
        r104 = r13.i(r102 + 1, true);
        goto L21
    L9:
        r33 = false;
        goto L10
    }

    public final C1244d c(int r8) {
        n r02 = this.f3703b;
        r02.i(r8);
        int r12 = ((C0327f) r02.f3761a.f537b).f3739a.length();
        ArrayList r03 = r02.f3767h;
        if (r8 != r12) goto L5;
        int r13 = AbstractC1546l.d0(r03);
    L6:
        p r04 = (p) r03.get(r13);
        C0322a r14 = r04.f3770a;
        int r82 = r04.b(r8);
        CharSequence r22 = r14.f3725e;
        if (r82 >= 0) goto L9;
    L12:
        StringBuilder r83 = f5.f.u("offset(", r82, ") is out of bounds [0,");
        r83.append(r22.length());
        r83.append(']');
        throw new IllegalArgumentException(r83.toString().toString());
    L9:
        if (r82 > r22.length()) goto L12;
        N0.y r15 = r14.f3724d;
        float r23 = r15.h(r82, false);
        int r84 = r15.f4111e.getLineForOffset(r82);
        float r32 = r15.g(r84);
        float r85 = r15.e(r84);
        long r05 = I2.b.j(0.0f, r04.f3775f);
        return new C1244d(C1243c.d(r05) + r23, C1243c.e(r05) + r32, C1243c.d(r05) + r23, C1243c.e(r05) + r85);
    L5:
        r13 = v0.c.H(r8, r03);
        goto L6
    }

    public final int d(int r42, boolean r52) {
        n r02 = this.f3703b;
        r02.j(r42);
        ArrayList r03 = r02.f3767h;
        p r04 = (p) r03.get(v0.c.I(r42, r03));
        C0322a r12 = r04.f3770a;
        int r43 = r42 - r04.f3773d;
        N0.y r13 = r12.f3724d;
        if (r52 == false) goto L8;
        Layout r53 = r13.f4111e;
        if (r53.getEllipsisStart(r43) != 0) goto L7;
        B3.G r54 = r13.c();
        Layout r14 = (Layout) r54.f537b;
        int r44 = r54.q(r14.getLineEnd(r43), r14.getLineStart(r43));
    L10:
        return r44 + r04.f3771b;
    L7:
        int r15 = r53.getLineStart(r43);
        r44 = r53.getEllipsisStart(r43) + r15;
        goto L10
    L8:
        r44 = r13.f(r43);
        goto L10
    }

    public final int e(int r32) {
        n r02 = this.f3703b;
        int r12 = ((C0327f) r02.f3761a.f537b).f3739a.length();
        ArrayList r03 = r02.f3767h;
        if (r32 < r12) goto L5;
        int r13 = AbstractC1546l.d0(r03);
    L8:
        p r04 = (p) r03.get(r13);
        C0322a r14 = r04.f3770a;
        int r33 = r04.b(r32);
        return r14.f3724d.f4111e.getLineForOffset(r33) + r04.f3773d;
    L5:
        if (r32 >= 0) goto L7;
        r13 = 0;
        goto L8
    L7:
        r13 = v0.c.H(r32, r03);
        goto L8
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof G) == true) goto L8;
        return false;
    L8:
        G r82 = (G) r8;
        F r12 = r82.f3702a;
        if (kotlin.jvm.internal.l.c(this.f3702a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f3703b.equals(r82.f3703b) == true) goto L15;
        return false;
    L15:
        if (Y0.j.a(this.f3704c, r82.f3704c) == true) goto L18;
        return false;
    L18:
        if (this.f3705d == r82.f3705d) goto L20;
    L25:
        return false;
    L20:
        if (this.f3706e != r82.f3706e) goto L25;
        if (kotlin.jvm.internal.l.c(this.f3707f, r82.f3707f) == true) goto L24;
        return false;
    L24:
        return true;
    }

    public final float f(int r42) {
        n r02 = this.f3703b;
        r02.j(r42);
        ArrayList r03 = r02.f3767h;
        p r04 = (p) r03.get(v0.c.I(r42, r03));
        C0322a r12 = r04.f3770a;
        int r43 = r42 - r04.f3773d;
        N0.y r05 = r12.f3724d;
        float r13 = r05.f4111e.getLineLeft(r43);
        if (r43 != (r05.f4112f - 1)) goto L5;
        float r44 = r05.f4114i;
    L7:
        return r13 + r44;
    L5:
        r44 = 0.0f;
        goto L7
    }

    public final float g(int r42) {
        n r02 = this.f3703b;
        r02.j(r42);
        ArrayList r03 = r02.f3767h;
        p r04 = (p) r03.get(v0.c.I(r42, r03));
        C0322a r12 = r04.f3770a;
        int r43 = r42 - r04.f3773d;
        N0.y r05 = r12.f3724d;
        float r13 = r05.f4111e.getLineRight(r43);
        if (r43 != (r05.f4112f - 1)) goto L5;
        float r44 = r05.j;
    L7:
        return r13 + r44;
    L5:
        r44 = 0.0f;
        goto L7
    }

    public final int h(int r42) {
        n r02 = this.f3703b;
        r02.j(r42);
        ArrayList r03 = r02.f3767h;
        p r04 = (p) r03.get(v0.c.I(r42, r03));
        C0322a r12 = r04.f3770a;
        int r43 = r42 - r04.f3773d;
        return r12.f3724d.f4111e.getLineStart(r43) + r04.f3771b;
    }

    public final int hashCode() {
        int r02 = this.f3702a.hashCode() * 31;
        int r22 = (this.f3703b.hashCode() + r02) * 31;
        long r32 = this.f3704c;
        int r03 = (((int) (r32 ^ (r32 >>> 32))) + r22) * 31;
        int r04 = f5.f.o(this.f3705d, r03, 31);
        int r05 = f5.f.o(this.f3706e, r04, 31);
        return this.f3707f.hashCode() + r05;
    }

    public final X0.h i(int r32) {
        n r02 = this.f3703b;
        r02.i(r32);
        int r12 = ((C0327f) r02.f3761a.f537b).f3739a.length();
        ArrayList r03 = r02.f3767h;
        if (r32 != r12) goto L5;
        int r13 = AbstractC1546l.d0(r03);
    L6:
        p r04 = (p) r03.get(r13);
        C0322a r14 = r04.f3770a;
        int r33 = r04.b(r32);
        N0.y r05 = r14.f3724d;
        int r34 = r05.f4111e.getLineForOffset(r33);
        if (r05.f4111e.getParagraphDirection(r34) != 1) goto L10;
        return X0.h.f7269a;
    L10:
        return X0.h.f7270b;
    L5:
        r13 = v0.c.H(r32, r03);
        goto L6
    }

    public final C1281i j(int r7, int r8) {
        n r02 = this.f3703b;
        C0327f r12 = (C0327f) r02.f3761a.f537b;
        if (r7 < 0) goto L12;
        if (r7 > r8) goto L12;
        if (r8 > r12.f3739a.length()) goto L12;
        if (r7 == r8) goto L13;
        C1281i r13 = M.h();
        v0.c.K(r02.f3767h, I2.b.p(r7, r8), new X(r13, r7, r8, 4));
        return r13;
    L13:
        return M.h();
    L12:
        throw new IllegalArgumentException(("Start(" + r7 + ") or End(" + r8 + ") is out of range [0.." + r12.f3739a.length() + "), or start > end!").toString());
    }

    public final long k(int r8) {
        n r02 = this.f3703b;
        r02.i(r8);
        int r12 = ((C0327f) r02.f3761a.f537b).f3739a.length();
        ArrayList r03 = r02.f3767h;
        if (r8 != r12) goto L5;
        int r13 = AbstractC1546l.d0(r03);
    L6:
        p r04 = (p) r03.get(r13);
        C0322a r14 = r04.f3770a;
        int r82 = r04.b(r8);
        C0089n r15 = r14.f3724d.j();
        r15.b(r82);
        BreakIterator r22 = (BreakIterator) r15.f641e;
        if (r15.i(r22.preceding(r82)) == false) goto L16;
        r15.b(r82);
        int r32 = r82;
    L9:
        if (r32 == (-1)) goto L29;
        if (r15.i(r32) == false) goto L15;
        if (r15.g(r32) == false) goto L29;
    L15:
        r15.b(r32);
        r32 = r22.preceding(r32);
    L29:
        if (r32 != (-1)) goto L31;
        r32 = r82;
    L31:
        r15.b(r82);
        if (r15.g(r22.following(r82)) == false) goto L41;
        r15.b(r82);
        int r52 = r82;
    L34:
        if (r52 == (-1)) goto L55;
        if (r15.i(r52) == true) goto L40;
        if (r15.g(r52) == true) goto L55;
    L40:
        r15.b(r52);
        r52 = r22.following(r52);
    L55:
        if (r52 == (-1)) goto L59;
        r82 = r52;
    L59:
        return r04.a(I2.b.p(r32, r82), false);
    L41:
        r15.b(r82);
        if (r15.f(r82) == false) goto L52;
        if (r22.isBoundary(r82) == true) goto L46;
    L49:
        int r16 = r22.following(r82);
    L50:
        r52 = r16;
        goto L55
    L46:
        if (r15.h(r82) == true) goto L49;
        r16 = r82;
        goto L50
    L52:
        if (r15.h(r82) == false) goto L54;
        r16 = r22.following(r82);
        goto L50
    L54:
        r52 = -1;
        goto L55
    L16:
        r15.b(r82);
        if (r15.h(r82) == false) goto L26;
        if (r22.isBoundary(r82) == true) goto L21;
    L24:
        r32 = r22.preceding(r82);
        goto L29
    L21:
        if (r15.f(r82) == true) goto L24;
        r32 = r82;
        goto L29
    L26:
        if (r15.f(r82) == false) goto L28;
        r32 = r22.preceding(r82);
        goto L29
    L28:
        r32 = -1;
        goto L29
    L5:
        r13 = v0.c.H(r8, r03);
        goto L6
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f3702a + ", multiParagraph=" + this.f3703b + ", size=" + Y0.j.d(this.f3704c) + ", firstBaseline=" + this.f3705d + ", lastBaseline=" + this.f3706e + ", placeholderRects=" + this.f3707f + ')';
    }
}
