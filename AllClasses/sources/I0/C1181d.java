package i0;

import C.y;
import S0.r;
import kotlin.jvm.internal.m;

/* renamed from: i0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1181d implements Y0.b {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC1178a f12479a;

    /* renamed from: b, reason: collision with root package name */
    public y f12480b;

    public C1181d() {
        this.f12479a = h.f12483a;
    }

    @Override // Y0.b
    public final /* synthetic */ int G(float r12) {
        return r.c(r12, this);
    }

    @Override // Y0.b
    public final /* synthetic */ long O(long r12) {
        return r.h(r12, this);
    }

    @Override // Y0.b
    public final /* synthetic */ float Q(long r12) {
        return r.g(r12, this);
    }

    @Override // Y0.b
    public final long W(float r32) {
        return r.i(f0(r32), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final y a(B5.c r32) {
        y r02 = new y(16);
        r02.f877b = (m) r32;
        this.f12480b = r02;
        return r02;
    }

    @Override // Y0.b
    public final float b() {
        return this.f12479a.b().b();
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return r22 / b();
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / b();
    }

    @Override // Y0.b
    public final float n() {
        return this.f12479a.b().n();
    }

    @Override // Y0.b
    public final /* synthetic */ long s(long r12) {
        return r.f(r12, this);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return b() * r22;
    }

    @Override // Y0.b
    public final /* synthetic */ float z(long r12) {
        return r.e(r12, this);
    }
}
