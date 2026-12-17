package l0;

import android.graphics.Paint;
import android.graphics.Shader;
import k0.C1246f;

/* loaded from: classes.dex */
public abstract class P extends AbstractC1288p {

    /* renamed from: a, reason: collision with root package name */
    public Shader f13016a;

    /* renamed from: b, reason: collision with root package name */
    public long f13017b;

    public P() {
        this.f13017b = 9205357640488583168L;
    }

    @Override // l0.AbstractC1288p
    public final void a(float r42, long r52, O5.K r7) {
        Shader r02 = this.f13016a;
        if (r02 == null) goto L7;
        if (C1246f.a(this.f13017b, r52) == false) goto L7;
    L10:
        long r53 = M.c(((Paint) r7.f4658b).getColor());
        long r12 = C1292u.f13066b;
        if (C1292u.c(r53, r12) == true) goto L14;
        r7.h(r12);
    L14:
        if (kotlin.jvm.internal.l.c((Shader) r7.f4659c, r02) == true) goto L17;
        r7.k(r02);
    L17:
        if ((((Paint) r7.f4658b).getAlpha() / 255.0f) == r42) goto L21;
        r7.f(r42);
        return;
    L21:
        return;
    L7:
        if (C1246f.e(r52) == false) goto L9;
        r02 = null;
        this.f13016a = null;
        this.f13017b = 9205357640488583168L;
        goto L10
    L9:
        r02 = b(r52);
        this.f13016a = r02;
        this.f13017b = r52;
        goto L10
    }

    public abstract Shader b(long r12);
}
