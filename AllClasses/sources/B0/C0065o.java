package B0;

import java.util.Map;

/* renamed from: B0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0065o implements H, InterfaceC0063m {

    /* renamed from: a, reason: collision with root package name */
    public final Y0.k f472a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0063m f473b;

    public C0065o(InterfaceC0063m r12, Y0.k r22) {
        this.f472a = r22;
        this.f473b = r12;
    }

    @Override // Y0.b
    public final int G(float r22) {
        return this.f473b.G(r22);
    }

    @Override // Y0.b
    public final long O(long r22) {
        return this.f473b.O(r22);
    }

    @Override // Y0.b
    public final float Q(long r22) {
        return this.f473b.Q(r22);
    }

    @Override // Y0.b
    public final long W(float r32) {
        return this.f473b.W(r32);
    }

    @Override // Y0.b
    public final float b() {
        return this.f473b.b();
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return this.f473b.c0(r22);
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return this.f473b.f0(r22);
    }

    @Override // B0.InterfaceC0063m
    public final Y0.k getLayoutDirection() {
        return this.f472a;
    }

    @Override // B0.H
    public final G i(int r22, int r32, Map r42, B5.c r52) {
        if (r22 >= 0) goto L5;
        r22 = 0;
    L5:
        if (r32 >= 0) goto L8;
        r32 = 0;
    L8:
        if ((r22 & (-16777216)) == 0) goto L10;
    L13:
        D5.b.P("Size(" + r22 + " x " + r32 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    L10:
        if (((-16777216) & r32) != 0) goto L13;
        return new C0064n(r22, r32, r42);
    }

    @Override // Y0.b
    public final float n() {
        return this.f473b.n();
    }

    @Override // B0.InterfaceC0063m
    public final boolean q() {
        return this.f473b.q();
    }

    @Override // Y0.b
    public final long s(long r22) {
        return this.f473b.s(r22);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return this.f473b.t(r22);
    }

    @Override // Y0.b
    public final float z(long r22) {
        return this.f473b.z(r22);
    }
}
