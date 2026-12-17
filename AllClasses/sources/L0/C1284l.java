package l0;

import android.graphics.ColorFilter;

/* renamed from: l0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1284l {

    /* renamed from: a, reason: collision with root package name */
    public final ColorFilter f13055a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13056b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13057c;

    public C1284l(long r12, int r32, ColorFilter r42) {
        this.f13055a = r42;
        this.f13056b = r12;
        this.f13057c = r32;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1284l) == true) goto L8;
        return false;
    L8:
        C1284l r82 = (C1284l) r8;
        long r32 = r82.f13056b;
        if (C1292u.c(this.f13056b, r32) == true) goto L12;
        return false;
    L12:
        if (M.p(this.f13057c, r82.f13057c) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (C1292u.i(this.f13056b) * 31) + this.f13057c;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("BlendModeColorFilter(color=");
        f5.f.y(this.f13056b, r02, ", blendMode=");
        int r12 = this.f13057c;
        if (M.p(r12, 0) == false) goto L6;
        String r13 = "Clear";
    L90:
        r02.append(r13);
        r02.append(')');
        return r02.toString();
    L6:
        if (M.p(r12, 1) == false) goto L9;
        r13 = "Src";
        goto L90
    L9:
        if (M.p(r12, 2) == false) goto L12;
        r13 = "Dst";
        goto L90
    L12:
        if (M.p(r12, 3) == false) goto L15;
        r13 = "SrcOver";
        goto L90
    L15:
        if (M.p(r12, 4) == false) goto L18;
        r13 = "DstOver";
        goto L90
    L18:
        if (M.p(r12, 5) == false) goto L21;
        r13 = "SrcIn";
        goto L90
    L21:
        if (M.p(r12, 6) == false) goto L24;
        r13 = "DstIn";
        goto L90
    L24:
        if (M.p(r12, 7) == false) goto L27;
        r13 = "SrcOut";
        goto L90
    L27:
        if (M.p(r12, 8) == false) goto L30;
        r13 = "DstOut";
        goto L90
    L30:
        if (M.p(r12, 9) == false) goto L33;
        r13 = "SrcAtop";
        goto L90
    L33:
        if (M.p(r12, 10) == false) goto L36;
        r13 = "DstAtop";
        goto L90
    L36:
        if (M.p(r12, 11) == false) goto L39;
        r13 = "Xor";
        goto L90
    L39:
        if (M.p(r12, 12) == false) goto L42;
        r13 = "Plus";
        goto L90
    L42:
        if (M.p(r12, 13) == false) goto L45;
        r13 = "Modulate";
        goto L90
    L45:
        if (M.p(r12, 14) == false) goto L48;
        r13 = "Screen";
        goto L90
    L48:
        if (M.p(r12, 15) == false) goto L51;
        r13 = "Overlay";
        goto L90
    L51:
        if (M.p(r12, 16) == false) goto L54;
        r13 = "Darken";
        goto L90
    L54:
        if (M.p(r12, 17) == false) goto L57;
        r13 = "Lighten";
        goto L90
    L57:
        if (M.p(r12, 18) == false) goto L60;
        r13 = "ColorDodge";
        goto L90
    L60:
        if (M.p(r12, 19) == false) goto L63;
        r13 = "ColorBurn";
        goto L90
    L63:
        if (M.p(r12, 20) == false) goto L66;
        r13 = "HardLight";
        goto L90
    L66:
        if (M.p(r12, 21) == false) goto L69;
        r13 = "Softlight";
        goto L90
    L69:
        if (M.p(r12, 22) == false) goto L72;
        r13 = "Difference";
        goto L90
    L72:
        if (M.p(r12, 23) == false) goto L75;
        r13 = "Exclusion";
        goto L90
    L75:
        if (M.p(r12, 24) == false) goto L78;
        r13 = "Multiply";
        goto L90
    L78:
        if (M.p(r12, 25) == false) goto L81;
        r13 = "Hue";
        goto L90
    L81:
        if (M.p(r12, 26) == false) goto L84;
        r13 = "Saturation";
        goto L90
    L84:
        if (M.p(r12, 27) == false) goto L87;
        r13 = "Color";
        goto L90
    L87:
        if (M.p(r12, 28) == false) goto L89;
        r13 = "Luminosity";
        goto L90
    L89:
        r13 = "Unknown";
        goto L90
    }
}
