package O5;

import L5.C0309n;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class I extends P5.d {

    /* renamed from: a, reason: collision with root package name */
    public long f4651a;

    /* renamed from: b, reason: collision with root package name */
    public C0309n f4652b;

    @Override // P5.d
    public final boolean a(P5.b r52) {
        G r53 = (G) r52;
        if (this.f4651a < 0) goto L5;
        return false;
    L5:
        long r02 = r53.f4644n;
        if (r02 >= r53.f4645o) goto L8;
        r53.f4645o = r02;
    L8:
        this.f4651a = r02;
        return true;
    }

    @Override // P5.d
    public final InterfaceC1690d[] b(P5.b r52) {
        long r02 = this.f4651a;
        this.f4651a = -1;
        this.f4652b = null;
        return ((G) r52).w(r02);
    }
}
