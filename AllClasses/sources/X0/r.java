package x0;

import java.util.ArrayList;
import k0.C1243c;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final long f16762a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16763b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16764c;

    /* renamed from: d, reason: collision with root package name */
    public final long f16765d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16766e;

    /* renamed from: f, reason: collision with root package name */
    public final float f16767f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f16768h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f16769i;
    public final long j;

    /* renamed from: k, reason: collision with root package name */
    public final long f16770k;

    public r(long r42, long r6, long r8, long r10, boolean r12, float r13, int r14, boolean r15, ArrayList r16, long r17, long r19) {
        this.f16762a = r42;
        this.f16763b = r6;
        this.f16764c = r8;
        this.f16765d = r10;
        this.f16766e = r12;
        this.f16767f = r13;
        this.g = r14;
        this.f16768h = r15;
        this.f16769i = r16;
        this.j = r17;
        this.f16770k = r19;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof r) == true) goto L8;
        return false;
    L8:
        r r82 = (r) r8;
        long r32 = r82.f16762a;
        if (C1926o.a(this.f16762a, r32) == true) goto L12;
        return false;
    L12:
        if (this.f16763b == r82.f16763b) goto L15;
        return false;
    L15:
        if (C1243c.b(this.f16764c, r82.f16764c) == true) goto L18;
        return false;
    L18:
        if (C1243c.b(this.f16765d, r82.f16765d) == true) goto L21;
        return false;
    L21:
        if (this.f16766e == r82.f16766e) goto L24;
        return false;
    L24:
        if (Float.compare(this.f16767f, r82.f16767f) == 0) goto L27;
        return false;
    L27:
        if (AbstractC1925n.e(this.g, r82.g) == true) goto L30;
        return false;
    L30:
        if (this.f16768h == r82.f16768h) goto L33;
        return false;
    L33:
        if (this.f16769i.equals(r82.f16769i) == true) goto L36;
        return false;
    L36:
        if (C1243c.b(this.j, r82.j) == true) goto L39;
        return false;
    L39:
        if (C1243c.b(this.f16770k, r82.f16770k) == true) goto L41;
        return false;
    L41:
        return true;
    }

    public final int hashCode() {
        long r02 = this.f16762a;
        long r32 = this.f16763b;
        int r03 = (C1243c.f(this.f16765d) + ((C1243c.f(this.f16764c) + (((((int) (r02 ^ (r02 >>> 32))) * 31) + ((int) (r32 ^ (r32 >>> 32)))) * 31)) * 31)) * 31;
        int r33 = 1237;
        if (this.f16766e == false) goto L5;
        int r22 = 1231;
    L6:
        int r04 = (f5.f.o(this.f16767f, (r03 + r22) * 31, 31) + this.g) * 31;
        if (this.f16768h == false) goto L10;
        r33 = 1231;
    L10:
        return C1243c.f(this.f16770k) + ((C1243c.f(this.j) + ((this.f16769i.hashCode() + ((r04 + r33) * 31)) * 31)) * 31);
    L5:
        r22 = 1237;
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("PointerInputEventData(id=");
        r02.append(C1926o.b(this.f16762a));
        r02.append(", uptime=");
        r02.append(this.f16763b);
        r02.append(", positionOnScreen=");
        r02.append(C1243c.k(this.f16764c));
        r02.append(", position=");
        r02.append(C1243c.k(this.f16765d));
        r02.append(", down=");
        r02.append(this.f16766e);
        r02.append(", pressure=");
        r02.append(this.f16767f);
        r02.append(", type=");
        int r22 = this.g;
        if (r22 != 1) goto L5;
        String r12 = "Touch";
    L15:
        r02.append(r12);
        r02.append(", activeHover=");
        r02.append(this.f16768h);
        r02.append(", historical=");
        r02.append(this.f16769i);
        r02.append(", scrollDelta=");
        r02.append(C1243c.k(this.j));
        r02.append(", originalEventPosition=");
        r02.append(C1243c.k(this.f16770k));
        r02.append(')');
        return r02.toString();
    L5:
        if (r22 != 2) goto L7;
        r12 = "Mouse";
        goto L15
    L7:
        if (r22 != 3) goto L9;
        r12 = "Stylus";
        goto L15
    L9:
        if (r22 == 4) goto L11;
        r12 = "Unknown";
        goto L15
    L11:
        r12 = "Eraser";
        goto L15
    }
}
