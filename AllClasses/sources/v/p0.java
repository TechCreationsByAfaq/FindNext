package v;

import android.widget.Magnifier;
import k0.C1243c;

/* loaded from: classes.dex */
public class p0 implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final Magnifier f16060a;

    public p0(Magnifier r12) {
        this.f16060a = r12;
    }

    @Override // v.n0
    public void a(long r12, long r32) {
        this.f16060a.show(C1243c.d(r12), C1243c.e(r12));
    }

    public final void b() {
        this.f16060a.dismiss();
    }

    public final long c() {
        return I2.b.g(this.f16060a.getWidth(), this.f16060a.getHeight());
    }

    public final void d() {
        this.f16060a.update();
    }
}
