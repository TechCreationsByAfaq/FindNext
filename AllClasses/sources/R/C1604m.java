package r;

import java.util.Arrays;
import p5.AbstractC1544j;
import s.AbstractC1670a;

/* renamed from: r.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1604m implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f15034a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f15035b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f15036c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f15037d;

    public C1604m(int r32) {
        if (r32 != 0) goto L5;
        this.f15035b = AbstractC1670a.f15421b;
        this.f15036c = AbstractC1670a.f15422c;
        return;
    L5:
        int r33 = r32 * 8;
        int r02 = 4;
    L7:
        if (r02 >= 32) goto L12;
        int r12 = (1 << r02) - 12;
        if (r33 <= r12) goto L10;
        r02 = r02 + 1;
        goto L7
    L10:
        r33 = r12;
    L12:
        int r34 = r33 / 8;
        this.f15035b = new long[r34];
        this.f15036c = new Object[r34];
    }

    public final void a(long r10, Long r12) {
        int r02 = this.f15037d;
        if (r02 == 0) goto L8;
        if (r10 > this.f15035b[r02 - 1]) goto L8;
        g(r10, r12);
        return;
    L8:
        if (this.f15034a == false) goto L20;
        long[] r13 = this.f15035b;
        if (r02 < r13.length) goto L20;
        Object[] r22 = this.f15036c;
        int r42 = 0;
        int r52 = 0;
    L12:
        if (r42 >= r02) goto L19;
        Object r6 = r22[r42];
        if (r6 == AbstractC1605n.f15038a) goto L18;
        if (r42 == r52) goto L17;
        r13[r52] = r13[r42];
        r22[r52] = r6;
        r22[r42] = null;
    L17:
        r52 = r52 + 1;
    L18:
        r42 = r42 + 1;
        goto L12
    L19:
        this.f15034a = false;
        this.f15037d = r52;
    L20:
        int r03 = this.f15037d;
        if (r03 < this.f15035b.length) goto L30;
        int r14 = (r03 + 1) * 8;
        int r32 = 4;
    L24:
        if (r32 >= 32) goto L29;
        int r43 = (1 << r32) - 12;
        if (r14 <= r43) goto L27;
        r32 = r32 + 1;
        goto L24
    L27:
        r14 = r43;
    L29:
        int r15 = r14 / 8;
        long[] r33 = Arrays.copyOf(this.f15035b, r15);
        kotlin.jvm.internal.l.f(r33, "copyOf(this, newSize)");
        this.f15035b = r33;
        Object[] r16 = Arrays.copyOf(this.f15036c, r15);
        kotlin.jvm.internal.l.f(r16, "copyOf(this, newSize)");
        this.f15036c = r16;
    L30:
        this.f15035b[r03] = r10;
        this.f15036c[r03] = r12;
        this.f15037d = r03 + 1;
    }

    public final C1604m b() {
        Object r02 = super.clone();
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C1604m r03 = (C1604m) r02;
        r03.f15035b = (long[]) this.f15035b.clone();
        r03.f15036c = (Object[]) this.f15036c.clone();
        return r03;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        return b();
    }

    public final Object d(long r42) {
        int r43 = AbstractC1670a.b(this.f15035b, this.f15037d, r42);
        if (r43 < 0) goto L9;
        Object r44 = this.f15036c[r43];
        if (r44 != AbstractC1605n.f15038a) goto L8;
        return -1L;
    L8:
        return r44;
    L9:
        return -1L;
    }

    public final long f(int r11) {
        if (r11 >= 0) goto L5;
    L7:
        boolean r12 = false;
    L9:
        if (r12 == true) goto L11;
        AbstractC1670a.c("Expected index to be within 0..size()-1, but was " + r11);
        throw null;
    L11:
        if (this.f15034a == false) goto L22;
        int r13 = this.f15037d;
        long[] r32 = this.f15035b;
        Object[] r42 = this.f15036c;
        int r52 = 0;
        int r6 = 0;
    L13:
        if (r52 >= r13) goto L20;
        Object r7 = r42[r52];
        if (r7 == AbstractC1605n.f15038a) goto L19;
        if (r52 == r6) goto L18;
        r32[r6] = r32[r52];
        r42[r6] = r7;
        r42[r52] = null;
    L18:
        r6 = r6 + 1;
    L19:
        r52 = r52 + 1;
        goto L13
    L20:
        this.f15034a = false;
        this.f15037d = r6;
    L22:
        return this.f15035b[r11];
    L5:
        if (r11 >= this.f15037d) goto L7;
        r12 = true;
        goto L9
    }

    public final void g(long r11, Object r13) {
        int r02 = AbstractC1670a.b(this.f15035b, this.f15037d, r11);
        if (r02 < 0) goto L5;
        this.f15036c[r02] = r13;
        return;
    L5:
        int r03 = ~r02;
        int r12 = this.f15037d;
        Object r22 = AbstractC1605n.f15038a;
        if (r03 >= r12) goto L11;
        Object[] r32 = this.f15036c;
        if (r32[r03] != r22) goto L11;
        this.f15035b[r03] = r11;
        r32[r03] = r13;
        return;
    L11:
        if (this.f15034a == false) goto L23;
        long[] r33 = this.f15035b;
        if (r12 < r33.length) goto L23;
        Object[] r04 = this.f15036c;
        int r52 = 0;
        int r6 = 0;
    L15:
        if (r52 >= r12) goto L22;
        Object r7 = r04[r52];
        if (r7 == r22) goto L21;
        if (r52 == r6) goto L20;
        r33[r6] = r33[r52];
        r04[r6] = r7;
        r04[r52] = null;
    L20:
        r6 = r6 + 1;
    L21:
        r52 = r52 + 1;
        goto L15
    L22:
        this.f15034a = false;
        this.f15037d = r6;
        r03 = ~AbstractC1670a.b(this.f15035b, r6, r11);
    L23:
        int r14 = this.f15037d;
        if (r14 < this.f15035b.length) goto L33;
        int r15 = (r14 + 1) * 8;
        int r23 = 4;
    L27:
        if (r23 >= 32) goto L32;
        int r42 = (1 << r23) - 12;
        if (r15 <= r42) goto L30;
        r23 = r23 + 1;
        goto L27
    L30:
        r15 = r42;
    L32:
        int r16 = r15 / 8;
        long[] r24 = Arrays.copyOf(this.f15035b, r16);
        kotlin.jvm.internal.l.f(r24, "copyOf(this, newSize)");
        this.f15035b = r24;
        Object[] r17 = Arrays.copyOf(this.f15036c, r16);
        kotlin.jvm.internal.l.f(r17, "copyOf(this, newSize)");
        this.f15036c = r17;
    L33:
        int r18 = this.f15037d - r03;
        if (r18 == 0) goto L36;
        long[] r25 = this.f15035b;
        int r43 = r03 + 1;
        kotlin.jvm.internal.l.g(r25, "<this>");
        System.arraycopy(r25, r03, r25, r43, r18);
        Object[] r19 = this.f15036c;
        AbstractC1544j.Y(r19, r43, r19, r03, this.f15037d);
    L36:
        this.f15035b[r03] = r11;
        this.f15036c[r03] = r13;
        this.f15037d++;
    }

    public final void h(long r32) {
        int r33 = AbstractC1670a.b(this.f15035b, this.f15037d, r32);
        if (r33 < 0) goto L8;
        Object[] r42 = this.f15036c;
        Object r02 = r42[r33];
        Object r12 = AbstractC1605n.f15038a;
        if (r02 == r12) goto L9;
        r42[r33] = r12;
        this.f15034a = true;
        return;
    L9:
        return;
    }

    public final int i() {
        if (this.f15034a == false) goto L14;
        int r02 = this.f15037d;
        long[] r12 = this.f15035b;
        Object[] r22 = this.f15036c;
        int r42 = 0;
        int r52 = 0;
    L5:
        if (r42 >= r02) goto L12;
        Object r6 = r22[r42];
        if (r6 == AbstractC1605n.f15038a) goto L11;
        if (r42 == r52) goto L10;
        r12[r52] = r12[r42];
        r22[r52] = r6;
        r22[r42] = null;
    L10:
        r52 = r52 + 1;
    L11:
        r42 = r42 + 1;
        goto L5
    L12:
        this.f15034a = false;
        this.f15037d = r52;
    L14:
        return this.f15037d;
    }

    public final Object j(int r11) {
        if (r11 >= 0) goto L5;
    L7:
        boolean r12 = false;
    L9:
        if (r12 == true) goto L11;
        AbstractC1670a.c("Expected index to be within 0..size()-1, but was " + r11);
        throw null;
    L11:
        if (this.f15034a == false) goto L22;
        int r13 = this.f15037d;
        long[] r32 = this.f15035b;
        Object[] r42 = this.f15036c;
        int r52 = 0;
        int r6 = 0;
    L13:
        if (r52 >= r13) goto L20;
        Object r7 = r42[r52];
        if (r7 == AbstractC1605n.f15038a) goto L19;
        if (r52 == r6) goto L18;
        r32[r6] = r32[r52];
        r42[r6] = r7;
        r42[r52] = null;
    L18:
        r6 = r6 + 1;
    L19:
        r52 = r52 + 1;
        goto L13
    L20:
        this.f15034a = false;
        this.f15037d = r6;
    L22:
        return this.f15036c[r11];
    L5:
        if (r11 >= this.f15037d) goto L7;
        r12 = true;
        goto L9
    }

    public final String toString() {
        if (i() > 0) goto L5;
        return "{}";
    L5:
        StringBuilder r12 = new StringBuilder(this.f15037d * 28);
        r12.append('{');
        int r02 = this.f15037d;
        int r22 = 0;
    L6:
        if (r22 >= r02) goto L14;
        if (r22 <= 0) goto L9;
        r12.append(", ");
    L9:
        r12.append(f(r22));
        r12.append('=');
        Object r32 = j(r22);
        if (r32 == r12) goto L12;
        r12.append(r32);
    L13:
        r22 = r22 + 1;
        goto L6
    L12:
        r12.append("(this Map)");
        goto L13
    L14:
        r12.append('}');
        String r03 = r12.toString();
        kotlin.jvm.internal.l.f(r03, "StringBuilder(capacity).…builderAction).toString()");
        return r03;
    }

    public /* synthetic */ C1604m(Object r12) {
        this(10);
    }
}
