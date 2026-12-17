package Q5;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes.dex */
public final class p {
    private volatile AtomicReferenceArray<Object> array;

    public p(int r22) {
        this.array = new AtomicReferenceArray(r22);
    }

    public final int a() {
        return this.array.length();
    }

    public final Object b(int r32) {
        AtomicReferenceArray<Object> r02 = this.array;
        if (r32 < r02.length()) goto L7;
        return null;
    L7:
        return r02.get(r32);
    }

    public final void c(int r6, S5.a r7) {
        AtomicReferenceArray<Object> r02 = this.array;
        int r12 = r02.length();
        if (r6 >= r12) goto L6;
        r02.set(r6, r7);
        return;
    L6:
        int r32 = r6 + 1;
        int r42 = r12 * 2;
        if (r32 >= r42) goto L9;
        r32 = r42;
    L9:
        AtomicReferenceArray<Object> r22 = new AtomicReferenceArray(r32);
        int r33 = 0;
    L10:
        if (r33 >= r12) goto L12;
        r22.set(r33, r02.get(r33));
        r33 = r33 + 1;
        goto L10
    L12:
        r22.set(r6, r7);
        this.array = r22;
    }
}
