package G;

import S.C0464d;
import u5.AbstractC1783c;
import x.InterfaceC1890l0;

/* loaded from: classes.dex */
public final class t0 implements InterfaceC1890l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1890l0 f2636a;

    /* renamed from: b, reason: collision with root package name */
    public final S.C f2637b;

    /* renamed from: c, reason: collision with root package name */
    public final S.C f2638c;

    public t0(InterfaceC1890l0 r22, w0 r32) {
        this.f2636a = r22;
        this.f2637b = C0464d.E(new s0(r32, 1));
        this.f2638c = C0464d.E(new s0(r32, 0));
    }

    @Override // x.InterfaceC1890l0
    public final boolean a() {
        return ((Boolean) this.f2638c.getValue()).booleanValue();
    }

    @Override // x.InterfaceC1890l0
    public final boolean b() {
        return this.f2636a.b();
    }

    @Override // x.InterfaceC1890l0
    public final boolean c() {
        return ((Boolean) this.f2637b.getValue()).booleanValue();
    }

    @Override // x.InterfaceC1890l0
    public final float d(float r22) {
        return this.f2636a.d(r22);
    }

    @Override // x.InterfaceC1890l0
    public final Object e(v.f0 r22, B5.e r32, AbstractC1783c r42) {
        return this.f2636a.e(r22, r32, r42);
    }
}
