package androidx.datastore.preferences.protobuf;

import K.C0272m;

/* loaded from: classes.dex */
public final class f0 {
    public static e0 a(Object r52) {
        AbstractC0680v r53 = (AbstractC0680v) r52;
        e0 r02 = r53.unknownFields;
        if (r02 != e0.f9231f) goto L6;
        e0 r03 = new e0(0, new int[8], new Object[8], true);
        r53.unknownFields = r03;
        return r03;
    L6:
        return r02;
    }

    public static void b(Object r12) {
        e0 r13 = ((AbstractC0680v) r12).unknownFields;
        if (r13.f9236e == false) goto L6;
        r13.f9236e = false;
        return;
    }

    public static boolean c(int r8, C0272m r9, Object r10) {
        int r02 = r9.f3276b;
        int r12 = r02 >>> 3;
        int r03 = r02 & 7;
        AbstractC0669j r52 = (AbstractC0669j) r9.f3279e;
        if (r03 == 0) goto L38;
        if (r03 != 1) goto L6;
        r9.U(1);
        ((e0) r10).c((r12 << 3) | 1, Long.valueOf(r52.k()));
        return true;
    L6:
        if (r03 == 2) goto L34;
        if (r03 != 3) goto L9;
        e0 r04 = new e0(0, new int[8], new Object[8], true);
        int r13 = r12 << 3;
        int r53 = r13 | 4;
        int r82 = r8 + 1;
        if (r82 >= 100) goto L33;
    L20:
        if (r9.c() == Integer.MAX_VALUE) goto L24;
        if (c(r82, r9, r04) == true) goto L20;
    L24:
        if (r53 != r9.f3276b) goto L31;
        if (r04.f9236e == false) goto L28;
        r04.f9236e = false;
    L28:
        ((e0) r10).c(r13 | 3, r04);
        return true;
    L31:
        throw new C0684z("Protocol message end-group tag did not match expected tag.");
    L33:
        throw new C0684z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    L9:
        if (r03 != 4) goto L11;
        return false;
    L11:
        if (r03 != 5) goto L15;
        r9.U(5);
        ((e0) r10).c(5 | (r12 << 3), Integer.valueOf(r52.j()));
        return true;
    L15:
        throw C0684z.b();
    L34:
        C0666g r83 = r9.l();
        ((e0) r10).c((r12 << 3) | 2, r83);
        return true;
    L38:
        r9.U(0);
        ((e0) r10).c(r12 << 3, Long.valueOf(r52.n()));
        return true;
    }
}
