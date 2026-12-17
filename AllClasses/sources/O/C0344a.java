package O;

import B.C0049s;
import B.J;
import D0.H;
import S.C0464d;
import S.C0467e0;
import S.InterfaceC0496t0;
import S.Q;
import S.X;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import l0.AbstractC1276d;
import l0.C1292u;
import n0.C1387b;
import v.W;

/* renamed from: O.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0344a implements InterfaceC0496t0, s, W {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4368a;

    /* renamed from: b, reason: collision with root package name */
    public final D f4369b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4370c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4371d;

    /* renamed from: e, reason: collision with root package name */
    public final X f4372e;

    /* renamed from: f, reason: collision with root package name */
    public final X f4373f;

    /* renamed from: l, reason: collision with root package name */
    public final ViewGroup f4374l;

    /* renamed from: m, reason: collision with root package name */
    public r f4375m;

    /* renamed from: n, reason: collision with root package name */
    public final C0467e0 f4376n;

    /* renamed from: o, reason: collision with root package name */
    public final C0467e0 f4377o;

    /* renamed from: p, reason: collision with root package name */
    public long f4378p;

    /* renamed from: q, reason: collision with root package name */
    public int f4379q;

    /* renamed from: r, reason: collision with root package name */
    public final J f4380r;

    public C0344a(boolean r42, float r52, X r6, X r7, ViewGroup r8) {
        this.f4368a = r42;
        this.f4369b = new D(new C0049s(r7, 2), r42);
        this.f4370c = r42;
        this.f4371d = r52;
        this.f4372e = r6;
        this.f4373f = r7;
        this.f4374l = r8;
        Q r43 = Q.f6396f;
        this.f4376n = C0464d.M(null, r43);
        this.f4377o = C0464d.M(Boolean.TRUE, r43);
        this.f4378p = 0;
        this.f4379q = -1;
        this.f4380r = new J(this, 24);
    }

    @Override // O.s
    public final void U() {
        this.f4376n.setValue(null);
    }

    @Override // S.InterfaceC0496t0
    public final void b() {
        r r02 = this.f4375m;
        if (r02 == null) goto L11;
        U();
        I.v r12 = r02.f4429d;
        t r22 = (t) ((LinkedHashMap) r12.f2902b).get(this);
        if (r22 == null) goto L12;
        r22.c();
        LinkedHashMap r32 = (LinkedHashMap) r12.f2902b;
        t r42 = (t) r32.get(this);
        if (r42 == null) goto L9;
        s r13 = (s) ((LinkedHashMap) r12.f2903c).remove(r42);
    L9:
        r32.remove(this);
        r02.f4428c.add(r22);
        return;
    L12:
        return;
    }

    @Override // S.InterfaceC0496t0
    public final void c() {
        r r02 = this.f4375m;
        if (r02 == null) goto L11;
        U();
        I.v r12 = r02.f4429d;
        t r22 = (t) ((LinkedHashMap) r12.f2902b).get(this);
        if (r22 == null) goto L12;
        r22.c();
        LinkedHashMap r32 = (LinkedHashMap) r12.f2902b;
        t r42 = (t) r32.get(this);
        if (r42 == null) goto L9;
        s r13 = (s) ((LinkedHashMap) r12.f2903c).remove(r42);
    L9:
        r32.remove(this);
        r02.f4428c.add(r22);
        return;
    L12:
        return;
    }

    @Override // v.W
    public final void d(H r10) {
        C1387b r02 = r10.f1091a;
        this.f4378p = r02.f13598b.z();
        float r12 = this.f4371d;
        if (Float.isNaN(r12) == false) goto L5;
        long r22 = r02.f13598b.z();
        int r23 = D5.b.M(q.a(r10, this.f4370c, r22));
    L6:
        this.f4379q = r23;
        long r6 = ((C1292u) this.f4372e.getValue()).f13072a;
        float r8 = ((h) this.f4373f.getValue()).f4399d;
        r10.a();
        if (Float.isNaN(r12) == false) goto L9;
        float r13 = q.a(r10, this.f4368a, r10.e());
    L10:
        this.f4369b.g(r10, r13, r6);
        l0.r r102 = r02.f13598b.o();
        ((Boolean) this.f4377o.getValue()).booleanValue();
        t r14 = (t) this.f4376n.getValue();
        if (r14 == null) goto L14;
        r14.e(r02.f13598b.z(), r6, r8);
        r14.draw(AbstractC1276d.a(r102));
        return;
    L14:
        return;
    L9:
        r13 = r10.t(r12);
        goto L10
    L5:
        r23 = r10.G(r12);
        goto L6
    }

    @Override // S.InterfaceC0496t0
    public final void a() {
    }
}
