package B0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p5.C1553s;

/* renamed from: B0.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0070u implements a0, H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0072w f482a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f483b;

    public C0070u(B r12) {
        this.f483b = r12;
        this.f482a = r12.f403m;
    }

    @Override // Y0.b
    public final int G(float r22) {
        C0072w r02 = this.f482a;
        r02.getClass();
        return S0.r.c(r22, r02);
    }

    @Override // B0.a0
    public final List H(Object r52, B5.e r6) {
        B r02 = this.f483b;
        D0.F r12 = (D0.F) r02.f402l.get(r52);
        if (r12 == null) goto L5;
        List r13 = r12.m();
    L6:
        if (r13 == null) goto L8;
        return r13;
    L8:
        U.d r14 = r02.f408r;
        int r22 = r14.f6956c;
        int r32 = r02.f400e;
        if (r22 < r32) goto L27;
        if (r22 != r32) goto L12;
        r14.b(r52);
    L13:
        r02.f400e++;
        HashMap r15 = r02.f405o;
        if (r15.containsKey(r52) == true) goto L19;
        r02.f407q.put(r52, r02.d(r52, r6));
        D0.F r62 = r02.f396a;
        if (r62.f1053C.f1148c != 3) goto L18;
        r62.Q(true);
        goto L19
    L18:
        D0.F.R(r62, true, 6);
    L19:
        D0.F r53 = (D0.F) r15.get(r52);
        if (r53 == null) goto L25;
        List r54 = r53.f1053C.f1161r.e0();
        U.a r63 = (U.a) r54;
        int r03 = r63.f6948a.f6956c;
        int r16 = 0;
    L22:
        if (r16 >= r03) goto L29;
        ((D0.L) r63.get(r16)).f1126K.f1147b = true;
        r16 = r16 + 1;
        goto L22
    L29:
        return r54;
    L25:
        return C1553s.f14914a;
    L12:
        Object[] r17 = r14.f6954a;
        Object r23 = r17[r32];
        r17[r32] = r52;
        goto L13
    L27:
        throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
    L5:
        r13 = null;
        goto L6
    }

    @Override // Y0.b
    public final long O(long r22) {
        C0072w r02 = this.f482a;
        r02.getClass();
        return S0.r.h(r22, r02);
    }

    @Override // Y0.b
    public final float Q(long r22) {
        C0072w r02 = this.f482a;
        r02.getClass();
        return S0.r.g(r22, r02);
    }

    @Override // Y0.b
    public final long W(float r32) {
        return this.f482a.W(r32);
    }

    @Override // Y0.b
    public final float b() {
        return this.f482a.f491b;
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return this.f482a.c0(r22);
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / this.f482a.b();
    }

    @Override // B0.InterfaceC0063m
    public final Y0.k getLayoutDirection() {
        return this.f482a.f490a;
    }

    @Override // B0.H
    public final G i(int r22, int r32, Map r42, B5.c r52) {
        return this.f482a.a(r22, r32, r42, r52);
    }

    @Override // Y0.b
    public final float n() {
        return this.f482a.f492c;
    }

    @Override // B0.InterfaceC0063m
    public final boolean q() {
        return this.f482a.q();
    }

    @Override // Y0.b
    public final long s(long r22) {
        C0072w r02 = this.f482a;
        r02.getClass();
        return S0.r.f(r22, r02);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return this.f482a.b() * r22;
    }

    @Override // Y0.b
    public final float z(long r22) {
        C0072w r02 = this.f482a;
        r02.getClass();
        return S0.r.e(r22, r02);
    }
}
