package K2;

import android.content.Context;

/* loaded from: classes.dex */
public final class k implements c {

    /* renamed from: a, reason: collision with root package name */
    public int f3472a;

    public k(int r7, int r8) {
        boolean r02 = true;
        if ((r7 & 1) != r7) goto L5;
        boolean r12 = true;
    L6:
        D5.b.B(r12, "Generator ID %d contains more than %d reserved bits", new Object[]{Integer.valueOf(r7), 1});
        if ((r8 & 1) == r7) goto L10;
        r02 = false;
    L10:
        D5.b.B(r02, "Cannot supply target ID from different generator ID", new Object[0]);
        this.f3472a = r8;
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // K2.c
    public int d(Context r12, String r22, boolean r32) {
        return 0;
    }

    @Override // K2.c
    public int e(Context r12, String r22) {
        return this.f3472a;
    }
}
