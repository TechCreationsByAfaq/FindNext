package M0;

import java.util.List;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final C0327f f3694a;

    /* renamed from: b, reason: collision with root package name */
    public final J f3695b;

    /* renamed from: c, reason: collision with root package name */
    public final List f3696c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3697d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f3698e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3699f;
    public final Y0.b g;

    /* renamed from: h, reason: collision with root package name */
    public final Y0.k f3700h;

    /* renamed from: i, reason: collision with root package name */
    public final R0.d f3701i;
    public final long j;

    public F(C0327f r12, J r22, List r32, int r42, boolean r52, int r6, Y0.b r7, Y0.k r8, R0.d r9, long r10) {
        this.f3694a = r12;
        this.f3695b = r22;
        this.f3696c = r32;
        this.f3697d = r42;
        this.f3698e = r52;
        this.f3699f = r6;
        this.g = r7;
        this.f3700h = r8;
        this.f3701i = r9;
        this.j = r10;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof F) == true) goto L8;
        return false;
    L8:
        F r82 = (F) r8;
        C0327f r12 = r82.f3694a;
        if (kotlin.jvm.internal.l.c(this.f3694a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f3695b, r82.f3695b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f3696c, r82.f3696c) == true) goto L18;
        return false;
    L18:
        if (this.f3697d == r82.f3697d) goto L21;
        return false;
    L21:
        if (this.f3698e == r82.f3698e) goto L24;
        return false;
    L24:
        if (T3.A.u(this.f3699f, r82.f3699f) == true) goto L27;
        return false;
    L27:
        if (kotlin.jvm.internal.l.c(this.g, r82.g) == true) goto L30;
        return false;
    L30:
        if (this.f3700h == r82.f3700h) goto L33;
        return false;
    L33:
        if (kotlin.jvm.internal.l.c(this.f3701i, r82.f3701i) == true) goto L36;
        return false;
    L36:
        if (Y0.a.b(this.j, r82.j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f3694a.hashCode() * 31;
        int r12 = (this.f3695b.hashCode() + r02) * 31;
        int r03 = (((this.f3696c.hashCode() + r12) * 31) + this.f3697d) * 31;
        if (this.f3698e == false) goto L5;
        int r13 = 1231;
    L6:
        int r04 = (((r03 + r13) * 31) + this.f3699f) * 31;
        int r14 = (this.g.hashCode() + r04) * 31;
        int r05 = (this.f3700h.hashCode() + r14) * 31;
        int r15 = (this.f3701i.hashCode() + r05) * 31;
        long r22 = this.j;
        return ((int) (r22 ^ (r22 >>> 32))) + r15;
    L5:
        r13 = 1237;
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("TextLayoutInput(text=");
        r02.append(this.f3694a);
        r02.append(", style=");
        r02.append(this.f3695b);
        r02.append(", placeholders=");
        r02.append(this.f3696c);
        r02.append(", maxLines=");
        r02.append(this.f3697d);
        r02.append(", softWrap=");
        r02.append(this.f3698e);
        r02.append(", overflow=");
        int r22 = this.f3699f;
        if (T3.A.u(r22, 1) == false) goto L6;
        String r12 = "Clip";
    L12:
        r02.append(r12);
        r02.append(", density=");
        r02.append(this.g);
        r02.append(", layoutDirection=");
        r02.append(this.f3700h);
        r02.append(", fontFamilyResolver=");
        r02.append(this.f3701i);
        r02.append(", constraints=");
        r02.append(Y0.a.k(this.j));
        r02.append(')');
        return r02.toString();
    L6:
        if (T3.A.u(r22, 2) == false) goto L9;
        r12 = "Ellipsis";
        goto L12
    L9:
        if (T3.A.u(r22, 3) == false) goto L11;
        r12 = "Visible";
        goto L12
    L11:
        r12 = "Invalid";
        goto L12
    }
}
