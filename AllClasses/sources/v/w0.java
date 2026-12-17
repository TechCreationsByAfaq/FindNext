package v;

import S.C0461b0;
import S.C0464d;
import b0.AbstractC0726n;
import i0.C1180c;
import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import x.C1897p;
import x.InterfaceC1890l0;

/* loaded from: classes.dex */
public final class w0 implements InterfaceC1890l0 {

    /* renamed from: i, reason: collision with root package name */
    public static final I.v f16096i = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0461b0 f16097a;

    /* renamed from: b, reason: collision with root package name */
    public final C0461b0 f16098b;

    /* renamed from: c, reason: collision with root package name */
    public final z.j f16099c;

    /* renamed from: d, reason: collision with root package name */
    public final C0461b0 f16100d;

    /* renamed from: e, reason: collision with root package name */
    public float f16101e;

    /* renamed from: f, reason: collision with root package name */
    public final C1897p f16102f;
    public final S.C g;

    /* renamed from: h, reason: collision with root package name */
    public final S.C f16103h;

    static {
        u0 r02 = u0.f16091a;
        C1811q r12 = C1811q.f16065f;
        I.v r22 = AbstractC0726n.f9462a;
        f16096i = new I.v(27, r02, r12);
    }

    public w0(int r22) {
        this.f16097a = C0464d.L(r22);
        this.f16098b = C0464d.L(0);
        this.f16099c = new z.j();
        this.f16100d = C0464d.L(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        this.f16102f = new C1897p(new C1180c(this, 9));
        this.g = C0464d.E(new v0(this, 1));
        this.f16103h = C0464d.E(new v0(this, 0));
    }

    @Override // x.InterfaceC1890l0
    public final boolean a() {
        return ((Boolean) this.f16103h.getValue()).booleanValue();
    }

    @Override // x.InterfaceC1890l0
    public final boolean b() {
        return this.f16102f.b();
    }

    @Override // x.InterfaceC1890l0
    public final boolean c() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @Override // x.InterfaceC1890l0
    public final float d(float r22) {
        return this.f16102f.d(r22);
    }

    @Override // x.InterfaceC1890l0
    public final Object e(f0 r22, B5.e r32, AbstractC1783c r42) {
        Object r23 = this.f16102f.e(r22, r32, r42);
        if (r23 != EnumC1740a.f15587a) goto L6;
        return r23;
    L6:
        return C1514n.f14137a;
    }
}
