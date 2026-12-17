package C;

import S.C0459a0;
import d4.AbstractC0984a;
import java.util.concurrent.CancellationException;
import k0.C1243c;
import s5.InterfaceC1690d;
import w0.InterfaceC1843a;

/* renamed from: C.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0099a implements InterfaceC1843a {

    /* renamed from: a, reason: collision with root package name */
    public final C0102d f791a;

    public C0099a(C0102d r12) {
        this.f791a = r12;
    }

    @Override // w0.InterfaceC1843a
    public final long C(int r12, long r22, long r42) {
        if (r12 == 2) goto L5;
        return 0;
    L5:
        if (C1243c.d(r42) != 0.0f) goto L8;
        return 0;
    L8:
        throw new CancellationException("Scroll cancelled");
    }

    @Override // w0.InterfaceC1843a
    public final long Y(int r6, long r7) {
        if (r6 != 1) goto L10;
        C0102d r62 = this.f791a;
        if (Math.abs(((C0459a0) r62.f754c.f725e).f()) <= 1.0E-6d) goto L10;
        G r02 = r62.f754c;
        float r12 = ((C0459a0) r02.f725e).f() * r62.m();
        float r22 = ((r62.k().f706b + r62.k().f707c) * (-Math.signum(((C0459a0) r02.f725e).f()))) + r12;
        if (((C0459a0) r02.f725e).f() <= 0.0f) goto L9;
        r22 = r12;
        r12 = r22;
    L9:
        float r63 = -r62.j.d(-AbstractC0984a.v(C1243c.d(r7), r12, r22));
        float r72 = C1243c.e(r7);
        long r03 = Float.floatToRawIntBits(r63);
        return (Float.floatToRawIntBits(r72) & 4294967295L) | (r03 << 32);
    L10:
        return 0;
    }

    @Override // w0.InterfaceC1843a
    public final Object e0(long r12, long r32, InterfaceC1690d r52) {
        return new Y0.o(Y0.o.a(r32, 0.0f, 0.0f, 1));
    }

    @Override // w0.InterfaceC1843a
    public final Object v(long r12, InterfaceC1690d r32) {
        return new Y0.o(0);
    }
}
