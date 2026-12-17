package r1;

import android.os.Build;
import android.view.View;
import j1.C1226c;
import java.util.Objects;

/* loaded from: classes.dex */
public class r0 {

    /* renamed from: b, reason: collision with root package name */
    public static final u0 f15347b = null;

    /* renamed from: a, reason: collision with root package name */
    public final u0 f15348a;

    static {
        int r02 = Build.VERSION.SDK_INT;
        if (r02 < 30) goto L6;
        l0 r03 = new k0();
    L9:
        f15347b = r03.b().f15355a.a().f15355a.b().f15355a.c();
        return;
    L6:
        if (r02 < 29) goto L8;
        r03 = new j0();
        goto L9
    L8:
        r03 = new h0();
        goto L9
    }

    public r0(u0 r12) {
        this.f15348a = r12;
    }

    public u0 a() {
        return this.f15348a;
    }

    public u0 b() {
        return this.f15348a;
    }

    public u0 c() {
        return this.f15348a;
    }

    public C1653k e() {
        return null;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof r0) == true) goto L8;
        return false;
    L8:
        r0 r53 = (r0) r52;
        if (o() != r53.o()) goto L20;
        if (n() != r53.n()) goto L20;
        if (Objects.equals(k(), r53.k()) == false) goto L20;
        if (Objects.equals(i(), r53.i()) == false) goto L20;
        if (Objects.equals(e(), r53.e()) == false) goto L20;
        return true;
    L20:
        return false;
    }

    public C1226c f(int r12) {
        return C1226c.f12667e;
    }

    public C1226c g(int r22) {
        if ((r22 & 8) != 0) goto L7;
        return C1226c.f12667e;
    L7:
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public C1226c h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e()});
    }

    public C1226c i() {
        return C1226c.f12667e;
    }

    public C1226c j() {
        return k();
    }

    public C1226c k() {
        return C1226c.f12667e;
    }

    public C1226c l() {
        return k();
    }

    public u0 m(int r12, int r22, int r32, int r42) {
        return f15347b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int r12) {
        return true;
    }

    public void d(View r12) {
    }

    public void q(C1226c[] r12) {
    }

    public void r(u0 r12) {
    }

    public void s(C1226c r12) {
    }
}
