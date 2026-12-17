package F;

import K2.h;
import Y0.k;
import k0.C1244d;
import k0.C1245e;
import k0.C1246f;
import kotlin.jvm.internal.l;
import l0.I;
import l0.J;
import l0.K;
import l0.S;

/* loaded from: classes.dex */
public final class d implements S {

    /* renamed from: a, reason: collision with root package name */
    public final a f2232a;

    /* renamed from: b, reason: collision with root package name */
    public final a f2233b;

    /* renamed from: c, reason: collision with root package name */
    public final a f2234c;

    /* renamed from: d, reason: collision with root package name */
    public final a f2235d;

    public d(a r12, a r22, a r32, a r42) {
        this.f2232a = r12;
        this.f2233b = r22;
        this.f2234c = r32;
        this.f2235d = r42;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [F.a] */
    /* JADX WARN: Type inference failed for: r3v2, types: [F.a] */
    public static d a(d r12, b r22, b r32, b r42, int r52) {
        b r23 = r22;
        if ((r52 & 1) == 0) goto L5;
        r23 = r12.f2232a;
    L5:
        a r02 = r12.f2233b;
        b r33 = r32;
        if ((r52 & 4) == 0) goto L8;
        r33 = r12.f2234c;
    L8:
        r12.getClass();
        return new d(r23, r02, r33, r42);
    }

    @Override // l0.S
    public final K e(long r24, k r26, Y0.b r27) {
        float r52 = this.f2232a.a(r24, r27);
        float r6 = this.f2233b.a(r24, r27);
        float r7 = this.f2234c.a(r24, r27);
        float r42 = this.f2235d.a(r24, r27);
        float r8 = C1246f.c(r24);
        float r9 = r52 + r42;
        if (r9 <= r8) goto L5;
        float r92 = r8 / r9;
        r52 = r52 * r92;
        r42 = r42 * r92;
    L5:
        float r93 = r6 + r7;
        if (r93 <= r8) goto L9;
        float r82 = r8 / r93;
        r6 = r6 * r82;
        r7 = r7 * r82;
    L9:
        if (r52 < 0.0f) goto L37;
        if (r6 < 0.0f) goto L37;
        if (r7 < 0.0f) goto L37;
        if (r42 < 0.0f) goto L37;
        if ((((r52 + r6) + r7) + r42) == 0.0f) goto L38;
        C1244d r12 = h.c(0, r24);
        k r22 = k.f7360a;
        if (r26 != r22) goto L22;
        float r94 = r52;
    L23:
        long r15 = v0.c.a(r94, r94);
        if (r26 != r22) goto L26;
        r52 = r6;
    L26:
        long r17 = v0.c.a(r52, r52);
        if (r26 != r22) goto L29;
        float r53 = r7;
    L30:
        long r19 = v0.c.a(r53, r53);
        if (r26 == r22) goto L34;
        r42 = r7;
    L34:
        long r21 = v0.c.a(r42, r42);
        return new J(new C1245e(r12.f12875a, r12.f12876b, r12.f12877c, r12.f12878d, r15, r17, r19, r21));
    L29:
        r53 = r42;
        goto L30
    L22:
        r94 = r6;
        goto L23
    L38:
        return new I(h.c(0, r24));
    L37:
        throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + r52 + ", topEnd = " + r6 + ", bottomEnd = " + r7 + ", bottomStart = " + r42 + ")!").toString());
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof d) == true) goto L8;
        return false;
    L8:
        d r53 = (d) r52;
        a r12 = r53.f2232a;
        if (l.c(this.f2232a, r12) == true) goto L11;
        return false;
    L11:
        a r13 = r53.f2233b;
        if (l.c(this.f2233b, r13) == true) goto L14;
        return false;
    L14:
        a r14 = r53.f2234c;
        if (l.c(this.f2234c, r14) == true) goto L17;
        return false;
    L17:
        a r54 = r53.f2235d;
        if (l.c(this.f2235d, r54) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f2232a.hashCode() * 31;
        int r12 = (this.f2233b.hashCode() + r02) * 31;
        int r03 = (this.f2234c.hashCode() + r12) * 31;
        return this.f2235d.hashCode() + r03;
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f2232a + ", topEnd = " + this.f2233b + ", bottomEnd = " + this.f2234c + ", bottomStart = " + this.f2235d + ')';
    }
}
