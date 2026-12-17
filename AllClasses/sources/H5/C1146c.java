package h5;

import Q2.C0457l;
import Y5.t;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: h5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1146c {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f12262a;

    /* renamed from: b, reason: collision with root package name */
    public final t f12263b;

    /* renamed from: c, reason: collision with root package name */
    public int f12264c;

    /* renamed from: d, reason: collision with root package name */
    public int f12265d;

    /* renamed from: e, reason: collision with root package name */
    public C1145b[] f12266e;

    /* renamed from: f, reason: collision with root package name */
    public int f12267f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f12268h;

    public C1146c(C1149f r22) {
        this.f12262a = new ArrayList();
        this.f12266e = new C1145b[8];
        this.f12267f = 7;
        this.g = 0;
        this.f12268h = 0;
        this.f12264c = 4096;
        this.f12265d = 4096;
        this.f12263b = new t(r22);
    }

    public final int a(int r52) {
        int r02 = 0;
        if (r52 <= 0) goto L10;
        int r12 = this.f12266e.length;
    L5:
        r12 = r12 - 1;
        int r22 = this.f12267f;
        if (r12 < r22) goto L9;
        if (r52 <= 0) goto L9;
        int r23 = this.f12266e[r12].f12261c;
        r52 = r52 - r23;
        this.f12268h -= r23;
        this.g--;
        r02 = r02 + 1;
    L9:
        C1145b[] r53 = this.f12266e;
        System.arraycopy(r53, r22 + 1, r53, (r22 + 1) + r02, this.g);
        this.f12267f += r02;
    L10:
        return r02;
    }

    public final Y5.j b(int r42) {
        if (r42 < 0) goto L7;
        C1145b[] r02 = AbstractC1148e.f12275b;
        if (r42 > (r02.length - 1)) goto L7;
        return r02[r42].f12259a;
    L7:
        int r12 = (this.f12267f + 1) + (r42 - AbstractC1148e.f12275b.length);
        if (r12 < 0) goto L14;
        C1145b[] r03 = this.f12266e;
        if (r12 >= r03.length) goto L14;
        return r03[r12].f12259a;
    L14:
        throw new IOException("Header index too large " + (r42 + 1));
    }

    public final void c(C1145b r7) {
        this.f12262a.add(r7);
        int r02 = this.f12265d;
        int r22 = r7.f12261c;
        if (r22 <= r02) goto L6;
        Arrays.fill(this.f12266e, null);
        this.f12267f = this.f12266e.length - 1;
        this.g = 0;
        this.f12268h = 0;
        return;
    L6:
        a((this.f12268h + r22) - r02);
        int r03 = this.g + 1;
        C1145b[] r32 = this.f12266e;
        if (r03 <= r32.length) goto L9;
        C1145b[] r04 = new C1145b[r32.length * 2];
        System.arraycopy(r32, 0, r04, r32.length, r32.length);
        this.f12267f = this.f12266e.length - 1;
        this.f12266e = r04;
    L9:
        int r05 = this.f12267f;
        this.f12267f = r05 - 1;
        this.f12266e[r05] = r7;
        this.g++;
        this.f12268h += r22;
    }

    public final Y5.j d() {
        t r02 = this.f12263b;
        byte r12 = r02.d();
        int r22 = r12 & 255;
        int r42 = 0;
        if ((r12 & 128) != 128) goto L5;
        boolean r13 = true;
    L6:
        int r23 = e(r22, 127);
        if (r13 == false) goto L29;
        k r14 = k.f12298d;
        long r24 = r23;
        r02.q(r24);
        byte[] r03 = r02.f7581b.t(r24);
        r14.getClass();
        ByteArrayOutputStream r25 = new ByteArrayOutputStream();
        C0457l r15 = r14.f12299a;
        C0457l r6 = r15;
        int r32 = 0;
        int r52 = 0;
    L10:
        if (r42 >= r03.length) goto L19;
        r32 = (r32 << 8) | (r03[r42] & 255);
        r52 = r52 + 8;
    L13:
        if (r52 < 8) goto L18;
        r6 = ((C0457l[]) r6.f5801d)[(r32 >>> (r52 - 8)) & 255];
        if (((C0457l[]) r6.f5801d) == null) goto L16;
        r52 = r52 - 8;
        goto L13
    L16:
        r25.write(r6.f5799b);
        r52 = r52 - r6.f5800c;
        r6 = r15;
        goto L13
    L18:
        r42 = r42 + 1;
    L19:
        if (r52 <= 0) goto L27;
        C0457l r04 = ((C0457l[]) r6.f5801d)[(r32 << (8 - r52)) & 255];
        if (((C0457l[]) r04.f5801d) != null) goto L27;
        int r43 = r04.f5800c;
        if (r43 > r52) goto L27;
        r25.write(r04.f5799b);
        r52 = r52 - r43;
        r6 = r15;
    L27:
        return Y5.j.g(r25.toByteArray());
    L29:
        return r02.e(r23);
    L5:
        r13 = false;
        goto L6
    }

    public final int e(int r42, int r52) {
        int r43 = r42 & r52;
        if (r43 >= r52) goto L5;
        return r43;
    L5:
        int r44 = 0;
    L6:
        byte r02 = this.f12263b.d();
        int r12 = r02 & 255;
        if ((r02 & 128) == 0) goto L10;
        r52 = r52 + ((r02 & 127) << r44);
        r44 = r44 + 7;
        goto L6
    L10:
        return r52 + (r12 << r44);
    }
}
