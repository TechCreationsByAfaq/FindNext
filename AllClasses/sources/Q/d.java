package Q;

import P.AbstractC0406f0;
import P.C0415k;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0996g;
import e0.C0997h;
import java.util.List;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class d implements c1.v {

    /* renamed from: a, reason: collision with root package name */
    public final long f5662a;

    /* renamed from: b, reason: collision with root package name */
    public final Y0.b f5663b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5664c;

    /* renamed from: d, reason: collision with root package name */
    public final C0415k f5665d;

    /* renamed from: e, reason: collision with root package name */
    public final a f5666e;

    /* renamed from: f, reason: collision with root package name */
    public final a f5667f;
    public final v g;

    /* renamed from: h, reason: collision with root package name */
    public final v f5668h;

    /* renamed from: i, reason: collision with root package name */
    public final b f5669i;
    public final b j;

    /* renamed from: k, reason: collision with root package name */
    public final b f5670k;

    /* renamed from: l, reason: collision with root package name */
    public final w f5671l;

    /* renamed from: m, reason: collision with root package name */
    public final w f5672m;

    public d(long r42, Y0.b r6, C0415k r7) {
        int r02 = r6.G(AbstractC0406f0.f5113a);
        this.f5662a = r42;
        this.f5663b = r6;
        this.f5664c = r02;
        this.f5665d = r7;
        int r72 = r6.G(Float.intBitsToFloat((int) (r42 >> 32)));
        C0996g r22 = C0991b.f11152r;
        this.f5666e = new a(r22, r22, r72);
        C0996g r23 = C0991b.f11154t;
        this.f5667f = new a(r23, r23, r72);
        this.g = new v(AbstractC0990a.f11137c);
        this.f5668h = new v(AbstractC0990a.f11138d);
        int r43 = r6.G(Float.intBitsToFloat((int) (r42 & 4294967295L)));
        C0997h r62 = C0991b.f11149o;
        C0997h r73 = C0991b.f11151q;
        this.f5669i = new b(r62, r73, r43);
        this.j = new b(r73, r62, r43);
        this.f5670k = new b(C0991b.f11150p, r62, r43);
        this.f5671l = new w(r62, r02);
        this.f5672m = new w(r73, r02);
    }

    @Override // c1.v
    public final long a(Y0.i r19, long r20, Y0.k r22, long r23) {
        int r12 = r19.f7357c;
        int r14 = r19.f7355a;
        int r24 = r19.a() / 2;
        int r15 = r19.f7356b;
        int r6 = (int) (r20 >> 32);
        if (((int) (D5.b.a(((r12 - r14) / 2) + r14, r24 + r15) >> 32)) >= (r6 / 2)) goto L5;
        v r13 = this.g;
    L6:
        List r52 = AbstractC1546l.e0(new g[]{this.f5666e, this.f5667f, r13});
        int r32 = r52.size();
        int r42 = 0;
    L7:
        if (r42 >= r32) goto L15;
        int r10 = (int) (r23 >> 32);
        int r11 = r32;
        int r132 = r42;
        List r17 = r52;
        int r122 = r6;
        int r16 = ((g) r52.get(r42)).a(r19, r20, r10, r22);
        if (r132 == AbstractC1546l.d0(r17)) goto L16;
        if (r16 < 0) goto L14;
        if ((r10 + r16) <= r122) goto L16;
    L14:
        r42 = r132 + 1;
        r32 = r11;
        r6 = r122;
        r52 = r17;
    L16:
        int r43 = (int) (r20 & 4294967295L);
        if (((int) (D5.b.a(((r19.f7357c - r14) / 2) + r14, (r19.a() / 2) + r15) & 4294967295L)) >= (r43 / 2)) goto L19;
        w r25 = this.f5671l;
    L20:
        int r133 = 0;
        List r26 = AbstractC1546l.e0(new h[]{this.f5669i, this.j, this.f5670k, r25});
        int r33 = r26.size();
        int r53 = 0;
    L21:
        if (r53 >= r33) goto L31;
        int r123 = (int) (r23 & 4294967295L);
        int r62 = ((h) r26.get(r53)).a(r19, r20, r123);
        if (r53 == AbstractC1546l.d0(r26)) goto L30;
        int r142 = this.f5664c;
        if (r62 < r142) goto L29;
        if ((r123 + r62) <= (r43 - r142)) goto L30;
    L29:
        r53 = r53 + 1;
    L30:
        r133 = r62;
    L31:
        long r18 = D5.b.a(r16, r133);
        int r44 = (int) (r18 >> 32);
        int r54 = (int) (r18 & 4294967295L);
        this.f5665d.invoke(r19, new Y0.i(r44, r54, ((int) (r23 >> 32)) + r44, ((int) (r23 & 4294967295L)) + r54));
        return r18;
    L19:
        r25 = this.f5672m;
        goto L20
    L15:
        r16 = 0;
        goto L16
    L5:
        r13 = this.f5668h;
        goto L6
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r82 = (d) r8;
        long r32 = r82.f5662a;
        if (this.f5662a == r32) goto L11;
        return false;
    L11:
        if (kotlin.jvm.internal.l.c(this.f5663b, r82.f5663b) == true) goto L14;
        return false;
    L14:
        if (this.f5664c == r82.f5664c) goto L17;
        return false;
    L17:
        if (kotlin.jvm.internal.l.c(this.f5665d, r82.f5665d) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public final int hashCode() {
        long r12 = this.f5662a;
        int r02 = ((int) (r12 ^ (r12 >>> 32))) * 31;
        int r13 = (((this.f5663b.hashCode() + r02) * 31) + this.f5664c) * 31;
        return this.f5665d.hashCode() + r13;
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + Y0.f.a(this.f5662a) + ", density=" + this.f5663b + ", verticalMargin=" + this.f5664c + ", onPositionCalculated=" + this.f5665d + ')';
    }
}
