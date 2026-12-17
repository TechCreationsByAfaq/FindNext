package x0;

import A.J;
import D0.AbstractC0124f;
import D0.InterfaceC0130l;
import D0.o0;
import D0.t0;
import E0.A0;
import E0.C0219w;
import E0.W;
import G.T;
import android.os.Build;
import e0.AbstractC1005p;
import h0.C1137d;
import o5.C1514n;

/* renamed from: x0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1921j extends AbstractC1005p implements t0, o0, InterfaceC0130l {

    /* renamed from: s, reason: collision with root package name */
    public boolean f16742s;

    @Override // D0.o0
    public final /* synthetic */ boolean N() {
        return false;
    }

    @Override // D0.o0
    public final void P() {
        S();
    }

    @Override // D0.o0
    public final void S() {
        w0();
    }

    @Override // D0.o0
    public final /* synthetic */ void b0() {
    }

    @Override // D0.o0
    public final void k() {
        S();
    }

    @Override // D0.o0
    public final void m(C1918g r12, EnumC1919h r22, long r32) {
        if (r22 == EnumC1919h.f16739b) goto L5;
        return;
    L5:
        if (AbstractC1925n.d(r12.f16737d, 4) == false) goto L8;
        this.f16742s = true;
        v0();
        return;
    L8:
        if (AbstractC1925n.d(r12.f16737d, 5) == false) goto L13;
        w0();
        return;
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        w0();
    }

    @Override // D0.t0
    public final /* bridge */ /* synthetic */ Object o() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    public final void u0() {
        C1912a r02 = T.f2375b;
        kotlin.jvm.internal.x r12 = new kotlin.jvm.internal.x();
        AbstractC0124f.y(this, new F4.b(r12, 3));
        C1921j r13 = (C1921j) r12.f12981a;
        InterfaceC1924m r14 = (InterfaceC1924m) AbstractC0124f.i(this, A0.f1717s);
        if (r14 == null) goto L8;
        C0219w r15 = (C0219w) r14;
        if (Build.VERSION.SDK_INT < 24) goto L9;
        W.f1947a.a(r15.f2132a, r02);
        return;
    L9:
        return;
    }

    public final void v0() {
        kotlin.jvm.internal.t r02 = new kotlin.jvm.internal.t();
        r02.f12977a = true;
        AbstractC0124f.z(this, new C1137d(r02, 2));
        if (r02.f12977a == false) goto L6;
        u0();
        return;
    }

    public final void w0() {
        if (this.f16742s == false) goto L17;
        this.f16742s = false;
        if (this.f11180r == false) goto L18;
        kotlin.jvm.internal.x r02 = new kotlin.jvm.internal.x();
        AbstractC0124f.y(this, new J(r02, 3));
        C1921j r03 = (C1921j) r02.f12981a;
        if (r03 == null) goto L9;
        r03.u0();
        C1514n r04 = C1514n.f14137a;
    L10:
        if (r04 != null) goto L19;
        InterfaceC1924m r05 = (InterfaceC1924m) AbstractC0124f.i(this, A0.f1717s);
        if (r05 == null) goto L20;
        C0219w r06 = (C0219w) r05;
        InterfaceC1923l.f16744a.getClass();
        C1912a r12 = AbstractC1925n.f16745a;
        if (Build.VERSION.SDK_INT < 24) goto L21;
        W.f1947a.a(r06.f2132a, r12);
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L9:
        r04 = null;
        goto L10
    L18:
        return;
    }
}
