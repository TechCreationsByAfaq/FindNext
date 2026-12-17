package h4;

import java.util.Arrays;

/* renamed from: h4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1142a implements Cloneable {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f12236c = null;

    /* renamed from: a, reason: collision with root package name */
    public int[] f12237a;

    /* renamed from: b, reason: collision with root package name */
    public int f12238b;

    static {
        f12236c = new int[0];
    }

    public C1142a() {
        this.f12238b = 0;
        this.f12237a = f12236c;
    }

    public final void a(boolean r52) {
        d(this.f12238b + 1);
        if (r52 == false) goto L5;
        int[] r53 = this.f12237a;
        int r02 = this.f12238b;
        int r22 = r02 / 32;
        r53[r22] = (1 << (r02 & 31)) | r53[r22];
    L5:
        this.f12238b++;
    }

    public final void b(int r7, int r8) {
        if (r8 < 0) goto L14;
        if (r8 > 32) goto L14;
        int r02 = this.f12238b;
        d(r02 + r8);
        int r82 = r8 - 1;
    L6:
        if (r82 < 0) goto L11;
        if (((1 << r82) & r7) == 0) goto L10;
        int[] r22 = this.f12237a;
        int r32 = r02 / 32;
        r22[r32] = r22[r32] | (1 << (r02 & 31));
    L10:
        r02 = r02 + 1;
        r82 = r82 - 1;
        goto L6
    L11:
        this.f12238b = r02;
        return;
    L14:
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public final Object clone() {
        int[] r12 = (int[]) this.f12237a.clone();
        int r22 = this.f12238b;
        C1142a r02 = new C1142a();
        r02.f12237a = r12;
        r02.f12238b = r22;
        return r02;
    }

    public final void d(int r42) {
        if (r42 <= (this.f12237a.length * 32)) goto L6;
        int[] r43 = new int[(((int) Math.ceil(r42 / 0.75f)) + 31) / 32];
        int[] r02 = this.f12237a;
        System.arraycopy(r02, 0, r43, 0, r02.length);
        this.f12237a = r43;
        return;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C1142a) == true) goto L5;
        return false;
    L5:
        C1142a r43 = (C1142a) r42;
        if (this.f12238b == r43.f12238b) goto L8;
        return false;
    L8:
        if (Arrays.equals(this.f12237a, r43.f12237a) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final boolean f(int r32) {
        int r02 = this.f12237a[r32 / 32];
        if (((1 << (r32 & 31)) & r02) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    public final int g() {
        return (this.f12238b + 7) / 8;
    }

    public final int hashCode() {
        int r02 = this.f12238b * 31;
        return Arrays.hashCode(this.f12237a) + r02;
    }

    public final String toString() {
        int r12 = this.f12238b;
        StringBuilder r02 = new StringBuilder(((r12 / 8) + r12) + 1);
        int r13 = 0;
    L4:
        if (r13 >= this.f12238b) goto L14;
        if ((r13 & 7) != 0) goto L9;
        r02.append(' ');
    L9:
        if (f(r13) == false) goto L11;
        char r22 = 'X';
    L12:
        r02.append(r22);
        r13 = r13 + 1;
        goto L4
    L11:
        r22 = '.';
        goto L12
    L14:
        return r02.toString();
    }
}
