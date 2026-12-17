package a2;

import A.AbstractC0028w;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class O1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f7927a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7928b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7929c;

    public O1(String r12, String r22, String r32) {
        this.f7927a = r12;
        this.f7928b = r22;
        this.f7929c = r32;
    }

    public final String a() {
        return this.f7928b + " (+" + this.f7929c + ")";
    }

    public final String b(String r32) {
        kotlin.jvm.internal.l.g(r32, "input");
        String r33 = c(r32);
        kotlin.jvm.internal.l.g(r33, "<this>");
        int r02 = r33.length();
        int r12 = 4;
        if (4 <= r02) goto L5;
        r12 = r02;
    L5:
        String r34 = r33.substring(r02 - r12);
        kotlin.jvm.internal.l.f(r34, "substring(...)");
        return "+" + this.f7929c + " ••• ••• " + r34;
    }

    public final String c(String r11) {
        kotlin.jvm.internal.l.g(r11, "input");
        StringBuilder r12 = new StringBuilder();
        int r22 = r11.length();
        int r42 = 0;
    L4:
        if (r42 >= r22) goto L11;
        char r6 = r11.charAt(r42);
        if ('0' > r6) goto L10;
        if (r6 >= ':') goto L10;
        r12.append(r6);
    L10:
        r42 = r42 + 1;
        goto L4
    L11:
        String r13 = r12.toString();
        int r23 = r11.length();
        int r43 = 0;
    L12:
        CharSequence r62 = "";
        if (r43 >= r23) goto L18;
        if (AbstractC1693g.K(r11.charAt(r43)) == false) goto L16;
        r43 = r43 + 1;
        goto L12
    L16:
        CharSequence r112 = r11.subSequence(r43, r11.length());
    L20:
        if (K5.m.i0(r112.toString(), "+", false) == true) goto L49;
        char[] r113 = {'0'};
        kotlin.jvm.internal.l.g(r13, "<this>");
        int r44 = r13.length();
        int r52 = 0;
    L23:
        if (r52 >= r44) goto L38;
        char r7 = r13.charAt(r52);
        int r8 = 0;
    L25:
        if (r8 >= 1) goto L30;
        if (r7 == r113[r8]) goto L31;
        r8 = r8 + 1;
    L31:
        if (r8 < 0) goto L33;
        boolean r72 = true;
    L34:
        if (r72 == false) goto L35;
        r52 = r52 + 1;
        goto L23
    L35:
        r62 = r13.subSequence(r52, r13.length());
        goto L38
    L33:
        r72 = false;
        goto L34
    L30:
        r8 = -1;
    L38:
        return S0.r.u(new StringBuilder("+"), this.f7929c, r62.toString());
    L49:
        return f5.f.r("+", r13);
    L18:
        r112 = "";
        goto L20
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof O1) == true) goto L8;
        return false;
    L8:
        O1 r53 = (O1) r52;
        String r12 = r53.f7927a;
        if (kotlin.jvm.internal.l.c(this.f7927a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f7928b, r53.f7928b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f7929c, r53.f7929c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = AbstractC0028w.m(this.f7927a.hashCode() * 31, 31, this.f7928b);
        return this.f7929c.hashCode() + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Region(iso=");
        r02.append(this.f7927a);
        r02.append(", name=");
        r02.append(this.f7928b);
        r02.append(", dial=");
        return S0.r.u(r02, this.f7929c, ")");
    }
}
