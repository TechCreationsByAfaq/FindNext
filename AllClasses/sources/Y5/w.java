package Y5;

import java.security.MessageDigest;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class w extends j {

    /* renamed from: e, reason: collision with root package name */
    public final transient byte[][] f7592e;

    /* renamed from: f, reason: collision with root package name */
    public final transient int[] f7593f;

    public w(byte[][] r22, int[] r32) {
        super(j.f7556d.f7557a);
        this.f7592e = r22;
        this.f7593f = r32;
    }

    @Override // Y5.j
    public final String a() {
        throw null;
    }

    @Override // Y5.j
    public final j b(String r8) {
        MessageDigest r82 = MessageDigest.getInstance(r8);
        byte[][] r02 = this.f7592e;
        int r12 = r02.length;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r12) goto L5;
        int[] r52 = this.f7593f;
        int r42 = r52[r12 + r22];
        int r53 = r52[r22];
        r82.update(r02[r22], r42, r53 - r32);
        r22 = r22 + 1;
        r32 = r53;
        goto L3
    L5:
        byte[] r83 = r82.digest();
        kotlin.jvm.internal.l.f(r83, "digestBytes");
        return new j(r83);
    }

    @Override // Y5.j
    public final int c() {
        return this.f7593f[this.f7592e.length - 1];
    }

    @Override // Y5.j
    public final String d() {
        return new j(k()).d();
    }

    @Override // Y5.j
    public final byte[] e() {
        return k();
    }

    @Override // Y5.j
    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof j) == false) goto L13;
        j r53 = (j) r52;
        if (r53.c() != c()) goto L13;
        if (h(c(), r53) == false) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // Y5.j
    public final byte f(int r10) {
        byte[][] r02 = this.f7592e;
        int r12 = r02.length - 1;
        int[] r22 = this.f7593f;
        AbstractC0551b.e(r22[r12], r10, 1);
        int r13 = Z5.b.b(this, r10);
        if (r13 != 0) goto L5;
        int r32 = 0;
    L7:
        return r02[r13][(r10 - r32) + r22[r02.length + r13]];
    L5:
        r32 = r22[r13 - 1];
        goto L7
    }

    @Override // Y5.j
    public final boolean h(int r10, j r11) {
        kotlin.jvm.internal.l.g(r11, "other");
        if ((c() - r10) < 0) goto L19;
        int r02 = Z5.b.b(this, 0);
        int r22 = 0;
        int r32 = 0;
    L6:
        if (r22 >= r10) goto L15;
        int[] r42 = this.f7593f;
        if (r02 != 0) goto L10;
        int r52 = 0;
    L11:
        int r6 = r42[r02] - r52;
        byte[][] r7 = this.f7592e;
        int r43 = r42[r7.length + r02];
        int r62 = Math.min(r10, r6 + r52) - r22;
        if (r11.i(r32, r7[r02], (r22 - r52) + r43, r62) == false) goto L20;
        r32 = r32 + r62;
        r22 = r22 + r62;
        r02 = r02 + 1;
        goto L6
    L20:
        return false;
    L10:
        r52 = r42[r02 - 1];
        goto L11
    L15:
        return true;
    L19:
        return false;
    }

    @Override // Y5.j
    public final int hashCode() {
        int r02 = this.f7558b;
        if (r02 != 0) goto L15;
        byte[][] r03 = this.f7592e;
        int r12 = r03.length;
        int r22 = 0;
        int r32 = 1;
        int r42 = 0;
    L6:
        if (r22 >= r12) goto L11;
        int[] r6 = this.f7593f;
        int r52 = r6[r12 + r22];
        int r62 = r6[r22];
        byte[] r7 = r03[r22];
        int r43 = (r62 - r42) + r52;
    L8:
        if (r52 >= r43) goto L10;
        r32 = (r32 * 31) + r7[r52];
        r52 = r52 + 1;
        goto L8
    L10:
        r22 = r22 + 1;
        r42 = r62;
        goto L6
    L11:
        this.f7558b = r32;
        return r32;
    L15:
        return r02;
    }

    @Override // Y5.j
    public final boolean i(int r8, byte[] r9, int r10, int r11) {
        kotlin.jvm.internal.l.g(r9, "other");
        if (r8 >= 0) goto L5;
        return false;
    L5:
        if (r8 > (c() - r11)) goto L25;
        if (r10 >= 0) goto L8;
        return false;
    L8:
        if (r10 > (r9.length - r11)) goto L27;
        int r112 = r11 + r8;
        int r12 = Z5.b.b(this, r8);
    L11:
        if (r8 >= r112) goto L20;
        int[] r22 = this.f7593f;
        if (r12 != 0) goto L15;
        int r32 = 0;
    L16:
        int r42 = r22[r12] - r32;
        byte[][] r52 = this.f7592e;
        int r23 = r22[r52.length + r12];
        int r43 = Math.min(r112, r42 + r32) - r8;
        if (AbstractC0551b.a(r52[r12], (r8 - r32) + r23, r9, r10, r43) == false) goto L28;
        r10 = r10 + r43;
        r8 = r8 + r43;
        r12 = r12 + 1;
        goto L11
    L28:
        return false;
    L15:
        r32 = r22[r12 - 1];
        goto L16
    L20:
        return true;
    L27:
        return false;
    L25:
        return false;
    }

    @Override // Y5.j
    public final j j() {
        return new j(k()).j();
    }

    @Override // Y5.j
    public final byte[] k() {
        byte[] r02 = new byte[c()];
        byte[][] r12 = this.f7592e;
        int r22 = r12.length;
        int r32 = 0;
        int r42 = 0;
        int r52 = 0;
    L3:
        if (r32 >= r22) goto L5;
        int[] r7 = this.f7593f;
        int r6 = r7[r22 + r32];
        int r72 = r7[r32];
        int r43 = r72 - r42;
        AbstractC1544j.W(r12[r32], r52, r02, r6, r6 + r43);
        r52 = r52 + r43;
        r32 = r32 + 1;
        r42 = r72;
        goto L3
    L5:
        return r02;
    }

    @Override // Y5.j
    public final void m(g r14, int r15) {
        kotlin.jvm.internal.l.g(r14, "buffer");
        int r12 = Z5.b.b(this, 0);
        int r22 = 0;
    L3:
        if (r22 >= r15) goto L13;
        int[] r32 = this.f7593f;
        if (r12 != 0) goto L7;
        int r42 = 0;
    L8:
        int r52 = r32[r12] - r42;
        byte[][] r6 = this.f7592e;
        int r33 = r32[r6.length + r12];
        int r53 = Math.min(r15, r52 + r42) - r22;
        int r9 = (r22 - r42) + r33;
        u r34 = new u(r6[r12], r9, r9 + r53, true, false);
        u r43 = r14.f7554a;
        if (r43 != null) goto L11;
        r34.g = r34;
        r34.f7588f = r34;
        r14.f7554a = r34;
    L12:
        r22 = r22 + r53;
        r12 = r12 + 1;
        goto L3
    L11:
        u r44 = r43.g;
        kotlin.jvm.internal.l.d(r44);
        r44.b(r34);
        goto L12
    L7:
        r42 = r32[r12 - 1];
        goto L8
    L13:
        r14.f7555b += r15;
    }

    @Override // Y5.j
    public final String toString() {
        return new j(k()).toString();
    }
}
