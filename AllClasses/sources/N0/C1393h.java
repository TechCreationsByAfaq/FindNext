package n0;

import kotlin.jvm.internal.l;
import l0.M;

/* renamed from: n0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1393h extends AbstractC1390e {

    /* renamed from: a, reason: collision with root package name */
    public final float f13603a;

    /* renamed from: b, reason: collision with root package name */
    public final float f13604b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13605c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13606d;

    public C1393h(float r32, float r42, int r52, int r6, int r7) {
        if ((r7 & 2) == 0) goto L6;
        r42 = 4.0f;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r52 = 0;
    L9:
        if ((r7 & 8) == 0) goto L11;
        r6 = 0;
    L11:
        this.f13603a = r32;
        this.f13604b = r42;
        this.f13605c = r52;
        this.f13606d = r6;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1393h) == true) goto L8;
        return false;
    L8:
        C1393h r53 = (C1393h) r52;
        float r12 = r53.f13603a;
        if (this.f13603a == r12) goto L11;
    L22:
        return false;
    L11:
        if (this.f13604b != r53.f13604b) goto L22;
        if (M.r(this.f13605c, r53.f13605c) == true) goto L16;
        return false;
    L16:
        if (M.s(this.f13606d, r53.f13606d) == true) goto L19;
        return false;
    L19:
        if (l.c(null, null) == true) goto L21;
        return false;
    L21:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f13603a) * 31;
        return (((f5.f.o(this.f13604b, r02, 31) + this.f13605c) * 31) + this.f13606d) * 31;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Stroke(width=");
        r02.append(this.f13603a);
        r02.append(", miter=");
        r02.append(this.f13604b);
        r02.append(", cap=");
        int r12 = this.f13605c;
        String r42 = "Unknown";
        if (M.r(r12, 0) == false) goto L6;
        String r13 = "Butt";
    L12:
        r02.append(r13);
        r02.append(", join=");
        int r14 = this.f13606d;
        if (M.s(r14, 0) == false) goto L16;
        r42 = "Miter";
    L21:
        r02.append(r42);
        r02.append(", pathEffect=null)");
        return r02.toString();
    L16:
        if (M.s(r14, 1) == false) goto L19;
        r42 = "Round";
        goto L21
    L19:
        if (M.s(r14, 2) == false) goto L21;
        r42 = "Bevel";
        goto L21
    L6:
        if (M.r(r12, 1) == false) goto L9;
        r13 = "Round";
        goto L12
    L9:
        if (M.r(r12, 2) == false) goto L11;
        r13 = "Square";
        goto L12
    L11:
        r13 = "Unknown";
        goto L12
    }
}
