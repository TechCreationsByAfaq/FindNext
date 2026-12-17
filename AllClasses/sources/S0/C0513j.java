package S0;

import A.AbstractC0028w;
import B3.C0089n;
import K.C0272m;
import M0.C0327f;
import d4.AbstractC0984a;

/* renamed from: S0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0513j {

    /* renamed from: a, reason: collision with root package name */
    public final C0089n f6686a;

    /* renamed from: b, reason: collision with root package name */
    public int f6687b;

    /* renamed from: c, reason: collision with root package name */
    public int f6688c;

    /* renamed from: d, reason: collision with root package name */
    public int f6689d;

    /* renamed from: e, reason: collision with root package name */
    public int f6690e;

    public C0513j(C0327f r32, long r42) {
        String r12 = r32.f3739a;
        C0089n r02 = new C0089n();
        r02.f640d = r12;
        r02.f638b = -1;
        r02.f639c = -1;
        this.f6686a = r02;
        this.f6687b = M0.I.e(r42);
        this.f6688c = M0.I.d(r42);
        this.f6689d = -1;
        this.f6690e = -1;
        int r03 = M0.I.e(r42);
        int r43 = M0.I.d(r42);
        String r33 = r32.f3739a;
        if (r03 >= 0) goto L5;
    L15:
        StringBuilder r52 = f5.f.u("start (", r03, ") offset is outside of text region ");
        r52.append(r33.length());
        throw new IndexOutOfBoundsException(r52.toString());
    L5:
        if (r03 > r33.length()) goto L15;
        if (r43 >= 0) goto L8;
    L13:
        StringBuilder r44 = f5.f.u("end (", r43, ") offset is outside of text region ");
        r44.append(r33.length());
        throw new IndexOutOfBoundsException(r44.toString());
    L8:
        if (r43 > r33.length()) goto L13;
        if (r03 > r43) goto L12;
        return;
    L12:
        throw new IllegalArgumentException(AbstractC0028w.n("Do not set reversed range: ", r03, r43, " > "));
    }

    public final void a(int r52, int r6) {
        long r02 = I2.b.p(r52, r6);
        this.f6686a.k(r52, r6, "");
        long r53 = AbstractC0984a.Y(I2.b.p(this.f6687b, this.f6688c), r02);
        h(M0.I.e(r53));
        g(M0.I.d(r53));
        int r54 = this.f6689d;
        if (r54 == (-1)) goto L9;
        long r03 = AbstractC0984a.Y(I2.b.p(r54, this.f6690e), r02);
        if (M0.I.b(r03) == false) goto L7;
        this.f6689d = -1;
        this.f6690e = -1;
        return;
    L7:
        this.f6689d = M0.I.e(r03);
        this.f6690e = M0.I.d(r03);
        return;
    }

    public final char b(int r6) {
        C0089n r02 = this.f6686a;
        C0272m r12 = (C0272m) r02.f641e;
        if (r12 != null) goto L6;
        return ((String) r02.f640d).charAt(r6);
    L6:
        if (r6 < r02.f638b) goto L17;
        int r22 = r12.f3276b - r12.b();
        int r32 = r02.f638b;
        if (r6 >= (r22 + r32)) goto L15;
        int r62 = r6 - r32;
        int r03 = r12.f3277c;
        if (r62 >= r03) goto L19;
        return ((char[]) r12.f3279e)[r62];
    L19:
        return ((char[]) r12.f3279e)[(r62 - r03) + r12.f3278d];
    L15:
        return ((String) r02.f640d).charAt(r6 - ((r22 - r02.f639c) + r32));
    L17:
        return ((String) r02.f640d).charAt(r6);
    }

    public final M0.I c() {
        int r02 = this.f6689d;
        if (r02 != (-1)) goto L7;
        return null;
    L7:
        return new M0.I(I2.b.p(r02, this.f6690e));
    }

    public final void d(int r42, int r52, String r6) {
        C0089n r12 = this.f6686a;
        if (r42 >= 0) goto L5;
    L16:
        StringBuilder r43 = f5.f.u("start (", r42, ") offset is outside of text region ");
        r43.append(r12.d());
        throw new IndexOutOfBoundsException(r43.toString());
    L5:
        if (r42 > r12.d()) goto L16;
        if (r52 >= 0) goto L8;
    L14:
        StringBuilder r53 = f5.f.u("end (", r52, ") offset is outside of text region ");
        r53.append(r12.d());
        throw new IndexOutOfBoundsException(r53.toString());
    L8:
        if (r52 > r12.d()) goto L14;
        if (r42 > r52) goto L13;
        r12.k(r42, r52, r6);
        h(r6.length() + r42);
        g(r6.length() + r42);
        this.f6689d = -1;
        this.f6690e = -1;
        return;
    L13:
        throw new IllegalArgumentException(AbstractC0028w.n("Do not set reversed range: ", r42, r52, " > "));
    }

    public final void e(int r42, int r52) {
        C0089n r12 = this.f6686a;
        if (r42 >= 0) goto L5;
    L16:
        StringBuilder r43 = f5.f.u("start (", r42, ") offset is outside of text region ");
        r43.append(r12.d());
        throw new IndexOutOfBoundsException(r43.toString());
    L5:
        if (r42 > r12.d()) goto L16;
        if (r52 >= 0) goto L8;
    L14:
        StringBuilder r53 = f5.f.u("end (", r52, ") offset is outside of text region ");
        r53.append(r12.d());
        throw new IndexOutOfBoundsException(r53.toString());
    L8:
        if (r52 > r12.d()) goto L14;
        if (r42 >= r52) goto L13;
        this.f6689d = r42;
        this.f6690e = r52;
        return;
    L13:
        throw new IllegalArgumentException(AbstractC0028w.n("Do not set reversed or empty range: ", r42, r52, " > "));
    }

    public final void f(int r42, int r52) {
        C0089n r12 = this.f6686a;
        if (r42 >= 0) goto L5;
    L16:
        StringBuilder r43 = f5.f.u("start (", r42, ") offset is outside of text region ");
        r43.append(r12.d());
        throw new IndexOutOfBoundsException(r43.toString());
    L5:
        if (r42 > r12.d()) goto L16;
        if (r52 >= 0) goto L8;
    L14:
        StringBuilder r53 = f5.f.u("end (", r52, ") offset is outside of text region ");
        r53.append(r12.d());
        throw new IndexOutOfBoundsException(r53.toString());
    L8:
        if (r52 > r12.d()) goto L14;
        if (r42 > r52) goto L13;
        h(r42);
        g(r52);
        return;
    L13:
        throw new IllegalArgumentException(AbstractC0028w.n("Do not set reversed range: ", r42, r52, " > "));
    }

    public final void g(int r22) {
        if (r22 < 0) goto L6;
        this.f6688c = r22;
        return;
    L6:
        throw new IllegalArgumentException(f5.f.q(r22, "Cannot set selectionEnd to a negative value: ").toString());
    }

    public final void h(int r22) {
        if (r22 < 0) goto L6;
        this.f6687b = r22;
        return;
    L6:
        throw new IllegalArgumentException(f5.f.q(r22, "Cannot set selectionStart to a negative value: ").toString());
    }

    public final String toString() {
        return this.f6686a.toString();
    }
}
