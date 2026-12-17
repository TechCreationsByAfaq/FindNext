package r;

import java.util.Arrays;
import p5.AbstractC1544j;
import s.AbstractC1670a;

/* renamed from: r.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1591I implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ int[] f15008a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object[] f15009b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f15010c;

    public C1591I(int r42) {
        int r02 = 4;
    L3:
        int r22 = 40;
        if (r02 >= 32) goto L9;
        int r12 = (1 << r02) - 12;
        if (40 <= r12) goto L7;
        r02 = r02 + 1;
        goto L3
    L7:
        r22 = r12;
    L9:
        int r23 = r22 / 4;
        this.f15008a = new int[r23];
        this.f15009b = new Object[r23];
    }

    public final void a(int r7, Object r8) {
        int r02 = this.f15010c;
        if (r02 == 0) goto L8;
        if (r7 > this.f15008a[r02 - 1]) goto L8;
        f(r7, r8);
        return;
    L8:
        if (r02 < this.f15008a.length) goto L17;
        int r12 = (r02 + 1) * 4;
        int r42 = 4;
    L11:
        if (r42 >= 32) goto L16;
        int r52 = (1 << r42) - 12;
        if (r12 <= r52) goto L14;
        r42 = r42 + 1;
        goto L11
    L14:
        r12 = r52;
    L16:
        int r13 = r12 / 4;
        int[] r32 = Arrays.copyOf(this.f15008a, r13);
        kotlin.jvm.internal.l.f(r32, "copyOf(this, newSize)");
        this.f15008a = r32;
        Object[] r14 = Arrays.copyOf(this.f15009b, r13);
        kotlin.jvm.internal.l.f(r14, "copyOf(this, newSize)");
        this.f15009b = r14;
    L17:
        this.f15008a[r02] = r7;
        this.f15009b[r02] = r8;
        this.f15010c = r02 + 1;
    }

    public final C1591I b() {
        Object r02 = super.clone();
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C1591I r03 = (C1591I) r02;
        r03.f15008a = (int[]) this.f15008a.clone();
        r03.f15009b = (Object[]) this.f15009b.clone();
        return r03;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        return b();
    }

    public final Object d(int r32) {
        int[] r02 = this.f15008a;
        int r33 = AbstractC1670a.a(this.f15010c, r32, r02);
        if (r33 < 0) goto L6;
        Object r34 = this.f15009b[r33];
        if (r34 == AbstractC1605n.f15040c) goto L6;
        return r34;
    L6:
        return null;
    }

    public final void f(int r7, Object r8) {
        int r02 = AbstractC1670a.a(this.f15010c, r7, this.f15008a);
        if (r02 < 0) goto L5;
        this.f15009b[r02] = r8;
        return;
    L5:
        int r03 = ~r02;
        int r12 = this.f15010c;
        if (r03 >= r12) goto L11;
        Object[] r22 = this.f15009b;
        if (r22[r03] != AbstractC1605n.f15040c) goto L11;
        this.f15008a[r03] = r7;
        r22[r03] = r8;
        return;
    L11:
        if (r12 < this.f15008a.length) goto L20;
        int r13 = (r12 + 1) * 4;
        int r42 = 4;
    L14:
        if (r42 >= 32) goto L19;
        int r52 = (1 << r42) - 12;
        if (r13 <= r52) goto L17;
        r42 = r42 + 1;
        goto L14
    L17:
        r13 = r52;
    L19:
        int r14 = r13 / 4;
        int[] r23 = Arrays.copyOf(this.f15008a, r14);
        kotlin.jvm.internal.l.f(r23, "copyOf(this, newSize)");
        this.f15008a = r23;
        Object[] r15 = Arrays.copyOf(this.f15009b, r14);
        kotlin.jvm.internal.l.f(r15, "copyOf(this, newSize)");
        this.f15009b = r15;
    L20:
        int r16 = this.f15010c;
        if ((r16 - r03) == 0) goto L23;
        int[] r24 = this.f15008a;
        int r43 = r03 + 1;
        AbstractC1544j.V(r43, r03, r16, r24, r24);
        Object[] r17 = this.f15009b;
        AbstractC1544j.Y(r17, r43, r17, r03, this.f15010c);
    L23:
        this.f15008a[r03] = r7;
        this.f15009b[r03] = r8;
        this.f15010c++;
    }

    public final String toString() {
        int r02 = this.f15010c;
        if (r02 > 0) goto L5;
        return "{}";
    L5:
        StringBuilder r12 = new StringBuilder(r02 * 28);
        r12.append('{');
        int r03 = this.f15010c;
        int r22 = 0;
    L6:
        if (r22 >= r03) goto L14;
        if (r22 <= 0) goto L9;
        r12.append(", ");
    L9:
        r12.append(this.f15008a[r22]);
        r12.append('=');
        Object r32 = this.f15009b[r22];
        if (r32 == this) goto L12;
        r12.append(r32);
    L13:
        r22 = r22 + 1;
        goto L6
    L12:
        r12.append("(this Map)");
        goto L13
    L14:
        r12.append('}');
        String r04 = r12.toString();
        kotlin.jvm.internal.l.f(r04, "buffer.toString()");
        return r04;
    }
}
