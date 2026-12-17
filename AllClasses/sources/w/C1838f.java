package w;

import c1.v;
import v.U;

/* renamed from: w.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1838f implements v {

    /* renamed from: a, reason: collision with root package name */
    public final long f16292a;

    public C1838f(long r12) {
        this.f16292a = r12;
    }

    @Override // c1.v
    public final long a(Y0.i r8, long r9, Y0.k r11, long r12) {
        int r02 = r8.f7355a;
        long r13 = this.f16292a;
        int r03 = r02 + ((int) (r13 >> 32));
        int r42 = (int) (r12 >> 32);
        int r32 = (int) (r9 >> 32);
        if (r11 != Y0.k.f7360a) goto L5;
        boolean r112 = true;
    L7:
        return D5.b.a(U.c(r03, r42, r32, r112), U.c(r8.f7356b + ((int) (r13 & 4294967295L)), (int) (r12 & 4294967295L), (int) (r9 & 4294967295L), true));
    L5:
        r112 = false;
        goto L7
    }
}
