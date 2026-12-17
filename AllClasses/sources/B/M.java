package B;

import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public int f301a;

    /* renamed from: b, reason: collision with root package name */
    public int f302b;

    /* renamed from: c, reason: collision with root package name */
    public Object f303c;

    /* renamed from: d, reason: collision with root package name */
    public Object f304d;

    /* renamed from: e, reason: collision with root package name */
    public Object f305e;

    public int a(int r8) {
        int r02 = this.f301a + 1;
        int[] r12 = (int[]) this.f303c;
        int r22 = r12.length;
        if (r02 <= r22) goto L6;
        int r23 = r22 * 2;
        int[] r03 = new int[r23];
        int[] r24 = new int[r23];
        AbstractC1544j.Z(0, 0, 14, r12, r03);
        AbstractC1544j.Z(0, 0, 14, (int[]) this.f304d, r24);
        this.f303c = r03;
        this.f304d = r24;
    L6:
        int r04 = this.f301a;
        this.f301a = r04 + 1;
        int r13 = ((int[]) this.f305e).length;
        if (this.f302b < r13) goto L12;
        int r14 = r13 * 2;
        int[] r25 = new int[r14];
        int r52 = 0;
    L9:
        if (r52 >= r14) goto L11;
        int r6 = r52 + 1;
        r25[r52] = r6;
        r52 = r6;
        goto L9
    L11:
        AbstractC1544j.Z(0, 0, 14, (int[]) this.f305e, r25);
        this.f305e = r25;
    L12:
        int r15 = this.f302b;
        int[] r26 = (int[]) this.f305e;
        this.f302b = r26[r15];
        int[] r32 = (int[]) this.f303c;
        r32[r04] = r8;
        ((int[]) this.f304d)[r04] = r15;
        r26[r15] = r04;
        int r82 = r32[r04];
    L13:
        if (r04 <= 0) goto L17;
        int r27 = ((r04 + 1) >> 1) - 1;
        if (r32[r27] <= r82) goto L17;
        b(r27, r04);
        r04 = r27;
    L17:
        return r15;
    }

    public void b(int r6, int r7) {
        int[] r02 = (int[]) this.f303c;
        int[] r12 = (int[]) this.f304d;
        int[] r22 = (int[]) this.f305e;
        int r32 = r02[r6];
        r02[r6] = r02[r7];
        r02[r7] = r32;
        int r03 = r12[r6];
        r12[r6] = r12[r7];
        r12[r7] = r03;
        r22[r12[r6]] = r6;
        r22[r12[r7]] = r7;
    }
}
