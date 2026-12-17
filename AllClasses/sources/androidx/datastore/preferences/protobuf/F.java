package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: b, reason: collision with root package name */
    public static final C0677s f9166b = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object f9167a;

    static {
        f9166b = new C0677s(1);
    }

    public F(C0671l r22) {
        AbstractC0682x.a(r22, "output");
        this.f9167a = r22;
        r22.f9266e = this;
    }

    public void a(int r22, boolean r32) {
        ((C0671l) this.f9167a).F0(r22, r32);
    }

    public void b(int r22, C0666g r32) {
        ((C0671l) this.f9167a).G0(r22, r32);
    }

    public void c(double r22, int r42) {
        C0671l r02 = (C0671l) this.f9167a;
        r02.getClass();
        r02.K0(r42, Double.doubleToRawLongBits(r22));
    }

    public void d(int r22, int r32) {
        ((C0671l) this.f9167a).M0(r22, r32);
    }

    public void e(int r22, int r32) {
        ((C0671l) this.f9167a).I0(r22, r32);
    }

    public void f(int r22, long r32) {
        ((C0671l) this.f9167a).K0(r22, r32);
    }

    public void g(int r22, float r32) {
        C0671l r02 = (C0671l) this.f9167a;
        r02.getClass();
        r02.I0(r22, Float.floatToRawIntBits(r32));
    }

    public void h(int r32, Object r42, X r52) {
        C0671l r02 = (C0671l) this.f9167a;
        r02.Q0(r32, 3);
        r52.e((AbstractC0660a) r42, r02.f9266e);
        r02.Q0(r32, 4);
    }

    public void i(int r22, int r32) {
        ((C0671l) this.f9167a).M0(r22, r32);
    }

    public void j(int r22, long r32) {
        ((C0671l) this.f9167a).T0(r22, r32);
    }

    public void k(int r32, Object r42, X r52) {
        C0671l r02 = (C0671l) this.f9167a;
        AbstractC0660a r43 = (AbstractC0660a) r42;
        r02.Q0(r32, 2);
        r02.S0(r43.a(r52));
        r52.e(r43, r02.f9266e);
    }

    public void l(int r22, int r32) {
        ((C0671l) this.f9167a).I0(r22, r32);
    }

    public void m(int r22, long r32) {
        ((C0671l) this.f9167a).K0(r22, r32);
    }

    public void n(int r22, int r32) {
        int r02 = r32 << 1;
        int r33 = (r32 >> 31) ^ r02;
        ((C0671l) this.f9167a).R0(r22, r33);
    }

    public void o(int r42, long r52) {
        long r02 = r52 << 1;
        long r53 = (r52 >> 63) ^ r02;
        ((C0671l) this.f9167a).T0(r42, r53);
    }

    public void p(int r22, int r32) {
        ((C0671l) this.f9167a).R0(r22, r32);
    }

    public void q(int r22, long r32) {
        ((C0671l) this.f9167a).T0(r22, r32);
    }

    public F() {
        U r22 = U.f9195c;
        Object r23 = f9166b;
        r23 = (L) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L7
    L5:
        L[] r32 = {C0677s.f9284b, r23};
        E r12 = new E();
        r12.f9165a = r32;
        Charset r02 = AbstractC0682x.f9305a;
        this.f9167a = r12;
    }
}
