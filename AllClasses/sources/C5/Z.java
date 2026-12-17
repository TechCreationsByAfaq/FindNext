package c5;

import A.AbstractC0028w;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.logging.Logger;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f9916c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0820h f9917d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Z2.c f9918e = null;

    /* renamed from: a, reason: collision with root package name */
    public Object[] f9919a;

    /* renamed from: b, reason: collision with root package name */
    public int f9920b;

    static {
        f9916c = Logger.getLogger(Z.class.getName());
        f9917d = new C0820h(8);
        Z2.c r02 = Z2.e.f7619c;
        if (r02.f7621b == null) goto L6;
        r02 = new Z2.c(r02.f7620a, null);
    L6:
        f9918e = r02;
    }

    public final void a(W r8) {
        if (this.f9920b != 0) goto L5;
        return;
    L5:
        int r12 = 0;
        int r22 = 0;
    L6:
        int r32 = this.f9920b;
        if (r12 >= r32) goto L19;
        if (Arrays.equals(r8.f9913b, e(r12)) == true) goto L18;
        byte[] r33 = e(r12);
        Object[] r42 = this.f9919a;
        int r52 = r22 * 2;
        r42[r52] = r33;
        Object r34 = r42[(r12 * 2) + 1];
        if ((r42 instanceof byte[][]) == false) goto L17;
        if (r42 == null) goto L15;
        int r43 = r42.length;
    L16:
        b(r43);
        goto L17
    L15:
        r43 = 0;
    L17:
        this.f9919a[r52 + 1] = r34;
        r22 = r22 + 1;
    L18:
        r12 = r12 + 1;
        goto L6
    L19:
        Arrays.fill(this.f9919a, r22 * 2, r32 * 2, null);
        this.f9920b = r22;
    }

    public final void b(int r42) {
        Object[] r43 = new Object[r42];
        int r02 = this.f9920b;
        if (r02 == 0) goto L6;
        System.arraycopy(this.f9919a, 0, r43, 0, r02 * 2);
    L6:
        this.f9919a = r43;
    }

    public final Object c(W r42) {
        int r02 = this.f9920b - 1;
    L3:
        if (r02 < 0) goto L13;
        if (Arrays.equals(r42.f9913b, e(r02)) == true) goto L6;
        r02 = r02 - 1;
        goto L3
    L6:
        Object r03 = this.f9919a[(r02 * 2) + 1];
        if ((r03 instanceof byte[]) == false) goto L11;
        return r42.a((byte[]) r03);
    L11:
        throw AbstractC1756i.d(r03);
    L13:
        return null;
    }

    public final void d(Z r6) {
        int r02 = r6.f9920b;
        if (r02 != 0) goto L5;
        return;
    L5:
        Object[] r12 = this.f9919a;
        if (r12 == null) goto L8;
        int r13 = r12.length;
    L9:
        int r32 = this.f9920b;
        int r14 = r13 - (r32 * 2);
        if (r32 != 0) goto L13;
    L14:
        b((r02 * 2) + (r32 * 2));
    L15:
        System.arraycopy(r6.f9919a, 0, this.f9919a, this.f9920b * 2, r6.f9920b * 2);
        this.f9920b += r6.f9920b;
        return;
    L13:
        if (r14 >= (r02 * 2)) goto L15;
    L8:
        r13 = 0;
        goto L9
    }

    public final byte[] e(int r22) {
        return (byte[]) this.f9919a[r22 * 2];
    }

    public final void f(W r52, Object r6) {
        v0.c.t(r52, "key");
        v0.c.t(r6, "value");
        int r02 = this.f9920b;
        int r12 = r02 * 2;
        if (r12 == 0) goto L9;
        Object[] r22 = this.f9919a;
        if (r22 == null) goto L7;
        int r23 = r22.length;
    L8:
        if (r12 == r23) goto L9;
    L10:
        int r03 = this.f9920b;
        this.f9919a[r03 * 2] = r52.f9913b;
        this.f9919a[(r03 * 2) + 1] = r52.b(r6);
        this.f9920b++;
        return;
    L7:
        r23 = 0;
    L9:
        b(Math.max(r02 * 4, 8));
        goto L10
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Metadata(");
        int r12 = 0;
    L4:
        if (r12 >= this.f9920b) goto L20;
        if (r12 == 0) goto L7;
        r02.append(',');
    L7:
        byte[] r32 = e(r12);
        Charset r42 = X2.b.f7292a;
        String r22 = new String(r32, r42);
        r02.append(r22);
        r02.append('=');
        if (r22.endsWith("-bin") == false) goto L14;
        Object r23 = this.f9919a[(r12 * 2) + 1];
        if ((r23 instanceof byte[]) == false) goto L12;
        Z2.c r33 = f9918e;
        r02.append(r33.c((byte[]) r23));
    L17:
        r12 = r12 + 1;
        goto L4
    L12:
        AbstractC0028w.s(r23);
        throw null;
    L14:
        Object r52 = this.f9919a[(r12 * 2) + 1];
        if ((r52 instanceof byte[]) == false) goto L18;
        r02.append(new String((byte[]) r52, r42));
        goto L17
    L18:
        AbstractC0028w.s(r52);
        throw null;
    L20:
        r02.append(')');
        return r02.toString();
    }
}
