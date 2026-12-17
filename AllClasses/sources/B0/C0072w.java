package B0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p5.AbstractC1545k;

/* renamed from: B0.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0072w implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public Y0.k f490a;

    /* renamed from: b, reason: collision with root package name */
    public float f491b;

    /* renamed from: c, reason: collision with root package name */
    public float f492c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f493d;

    public C0072w(B r12) {
        this.f493d = r12;
        this.f490a = Y0.k.f7361b;
    }

    @Override // Y0.b
    public final /* synthetic */ int G(float r12) {
        return S0.r.c(r12, this);
    }

    @Override // B0.a0
    public final List H(Object r11, B5.e r12) {
        B r02 = this.f493d;
        r02.b();
        D0.F r13 = r02.f396a;
        int r22 = r13.f1053C.f1148c;
        if (r22 == 1) goto L10;
        if (r22 == 3) goto L10;
        if (r22 == 2) goto L10;
        if (r22 == 4) goto L10;
        boolean r7 = false;
    L12:
        if (r7 == false) goto L42;
        HashMap r72 = r02.f402l;
        Object r9 = r72.get(r11);
        Object r92 = r9;
        if (r9 != null) goto L27;
        D0.F r93 = (D0.F) r02.f405o.remove(r11);
        if (r93 == null) goto L22;
        int r32 = r02.f410t;
        if (r32 <= 0) goto L20;
        r02.f410t = r32 - 1;
        D0.F r94 = r93;
    L26:
        r72.put(r11, r94);
        r92 = r94;
        goto L27
    L20:
        D5.b.P("Check failed.");
        throw null;
    L22:
        D0.F r8 = r02.j(r11);
        if (r8 != null) goto L25;
        int r82 = r02.f399d;
        D0.F r95 = new D0.F(2);
        r13.f1073q = true;
        r13.y(r82, r95);
        r13.f1073q = false;
        r94 = r95;
        goto L26
    L25:
        r94 = r8;
    L27:
        D0.F r96 = (D0.F) r92;
        if (AbstractC1545k.w0(r02.f399d, r13.p()) == r96) goto L35;
        int r33 = ((U.a) r13.p()).f6948a.k(r96);
        int r73 = r02.f399d;
        if (r33 < r73) goto L34;
        if (r73 == r33) goto L35;
        r13.f1073q = true;
        r13.I(r33, r73, 1);
        r13.f1073q = false;
        goto L35
    L34:
        throw new IllegalArgumentException(("Key \"" + r11 + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
    L35:
        r02.f399d++;
        r02.f(r96, r11, r12);
        if (r22 == 1) goto L41;
        if (r22 == 3) goto L41;
        return r96.l();
    L41:
        return r96.m();
    L42:
        D5.b.P("subcompose can only be used inside the measure or layout blocks");
        throw null;
    L10:
        r7 = true;
        goto L12
    }

    @Override // Y0.b
    public final /* synthetic */ long O(long r12) {
        return S0.r.h(r12, this);
    }

    @Override // Y0.b
    public final /* synthetic */ float Q(long r12) {
        return S0.r.g(r12, this);
    }

    @Override // Y0.b
    public final long W(float r32) {
        return S0.r.i(f0(r32), this);
    }

    public final G a(int r9, int r10, Map r11, B5.c r12) {
        if ((r9 & (-16777216)) == 0) goto L5;
    L8:
        D5.b.P("Size(" + r9 + " x " + r10 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    L5:
        if (((-16777216) & r10) != 0) goto L8;
        return new C0071v(r9, r10, r11, this, this.f493d, r12);
    }

    @Override // Y0.b
    public final float b() {
        return this.f491b;
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return r22 / b();
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / b();
    }

    @Override // B0.InterfaceC0063m
    public final Y0.k getLayoutDirection() {
        return this.f490a;
    }

    @Override // B0.H
    public final G i(int r12, int r22, Map r32, B5.c r42) {
        return a(r12, r22, r32, r42);
    }

    @Override // Y0.b
    public final float n() {
        return this.f492c;
    }

    @Override // B0.InterfaceC0063m
    public final boolean q() {
        int r02 = this.f493d.f396a.f1053C.f1148c;
        if (r02 != 4) goto L5;
    L8:
        return true;
    L5:
        if (r02 == 2) goto L8;
        return false;
    }

    @Override // Y0.b
    public final /* synthetic */ long s(long r12) {
        return S0.r.f(r12, this);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return b() * r22;
    }

    @Override // Y0.b
    public final /* synthetic */ float z(long r12) {
        return S0.r.e(r12, this);
    }
}
