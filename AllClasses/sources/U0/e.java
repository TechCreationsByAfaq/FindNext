package U0;

import O5.K;
import S.C;
import S.C0464d;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import k0.C1243c;
import k0.C1246f;
import kotlin.jvm.internal.l;
import l0.AbstractC1288p;
import l0.M;
import l0.P;
import l0.Q;
import l0.U;
import n0.AbstractC1390e;
import n0.C1392g;
import n0.C1393h;

/* loaded from: classes.dex */
public final class e extends TextPaint {

    /* renamed from: a, reason: collision with root package name */
    public K f6982a;

    /* renamed from: b, reason: collision with root package name */
    public X0.j f6983b;

    /* renamed from: c, reason: collision with root package name */
    public int f6984c;

    /* renamed from: d, reason: collision with root package name */
    public Q f6985d;

    /* renamed from: e, reason: collision with root package name */
    public AbstractC1288p f6986e;

    /* renamed from: f, reason: collision with root package name */
    public C f6987f;
    public C1246f g;

    /* renamed from: h, reason: collision with root package name */
    public AbstractC1390e f6988h;

    public final K a() {
        K r02 = this.f6982a;
        if (r02 == null) goto L5;
        return r02;
    L5:
        K r03 = new K(this);
        this.f6982a = r03;
        return r03;
    }

    public final void b(int r22) {
        if (M.p(r22, this.f6984c) == false) goto L5;
        return;
    L5:
        a().g(r22);
        this.f6984c = r22;
    }

    public final void c(AbstractC1288p r6, long r7, float r9) {
        Shader r02 = null;
        if (r6 != null) goto L6;
        this.f6987f = null;
        this.f6986e = null;
        this.g = null;
        setShader(null);
        return;
    L6:
        if ((r6 instanceof U) == false) goto L9;
        d(K2.h.J(r9, ((U) r6).f13033a));
        return;
    L9:
        if ((r6 instanceof P) == false) goto L29;
        boolean r22 = false;
        if (l.c(this.f6986e, r6) == false) goto L18;
        C1246f r12 = this.g;
        if (r12 != null) goto L15;
        boolean r13 = false;
    L16:
        if (r13 == false) goto L18;
    L22:
        K r62 = a();
        C r72 = this.f6987f;
        if (r72 == null) goto L25;
        r02 = (Shader) r72.getValue();
    L25:
        r62.k(r02);
        i.b(this, r9);
        return;
    L15:
        r13 = C1246f.a(r12.f12886a, r7);
    L18:
        if (r7 == 9205357640488583168L) goto L20;
        r22 = true;
    L20:
        if (r22 == false) goto L22;
        this.f6986e = r6;
        this.g = new C1246f(r7);
        this.f6987f = C0464d.E(new D0.M(r6, 1, r7));
        goto L22
    }

    public final void d(long r32) {
        if (r32 == 16) goto L6;
        setColor(M.D(r32));
        this.f6987f = null;
        this.f6986e = null;
        this.g = null;
        setShader(null);
        return;
    }

    public final void e(AbstractC1390e r32) {
        if (r32 != null) goto L5;
        return;
    L5:
        if (l.c(this.f6988h, r32) == true) goto L13;
        this.f6988h = r32;
        if (r32.equals(C1392g.f13602a) == false) goto L10;
        setStyle(Paint.Style.FILL);
        return;
    L10:
        if ((r32 instanceof C1393h) == false) goto L15;
        a().o(1);
        C1393h r33 = (C1393h) r32;
        a().n(r33.f13603a);
        ((Paint) a().f4658b).setStrokeMiter(r33.f13604b);
        a().m(r33.f13606d);
        a().l(r33.f13605c);
        ((Paint) a().f4658b).setPathEffect(null);
        return;
    L15:
        return;
    }

    public final void f(Q r52) {
        if (r52 != null) goto L5;
        return;
    L5:
        if (l.c(this.f6985d, r52) == true) goto L14;
        this.f6985d = r52;
        if (r52.equals(Q.f13018d) == false) goto L9;
        clearShadowLayer();
        return;
    L9:
        Q r53 = this.f6985d;
        float r02 = r53.f13021c;
        if (r02 != 0.0f) goto L12;
        r02 = Float.MIN_VALUE;
    L12:
        setShadowLayer(r02, C1243c.d(r53.f13020b), C1243c.e(this.f6985d.f13020b), M.D(this.f6985d.f13019a));
        return;
    }

    public final void g(X0.j r42) {
        if (r42 != null) goto L5;
        return;
    L5:
        if (l.c(this.f6983b, r42) == true) goto L15;
        this.f6983b = r42;
        int r43 = r42.f7276a;
        boolean r12 = false;
        if ((r43 | 1) != r43) goto L9;
        boolean r44 = true;
    L10:
        setUnderlineText(r44);
        X0.j r45 = this.f6983b;
        r45.getClass();
        int r46 = r45.f7276a;
        if ((r46 | 2) != r46) goto L13;
        r12 = true;
    L13:
        setStrikeThruText(r12);
        return;
    L9:
        r44 = false;
        goto L10
    }
}
