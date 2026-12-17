package P;

import A.AbstractC0028w;
import D0.InterfaceC0142y;
import G.C0232d;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import p5.C1554t;
import u.C1750c;

/* loaded from: classes.dex */
public final class v1 extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public z.j f5465s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5466t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f5467u;

    /* renamed from: v, reason: collision with root package name */
    public C1750c f5468v;

    /* renamed from: w, reason: collision with root package name */
    public C1750c f5469w;

    /* renamed from: x, reason: collision with root package name */
    public float f5470x;

    /* renamed from: y, reason: collision with root package name */
    public float f5471y;

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int a(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.l(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int d(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.i(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int f(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.f(this, r12, r22, r32);
    }

    @Override // D0.InterfaceC0142y
    public final B0.G g(B0.H r6, B0.E r7, long r8) {
        boolean r12 = false;
        if (r7.c(Y0.a.h(r8)) != 0) goto L5;
    L7:
        boolean r82 = false;
    L9:
        if (this.f5467u == false) goto L11;
        float r83 = R.q.f6142a;
    L17:
        float r84 = r6.t(r83);
        C1750c r9 = this.f5469w;
        if (r9 == null) goto L20;
        float r92 = ((Number) r9.c()).floatValue();
    L21:
        int r93 = (int) r92;
        if (r93 < 0) goto L26;
        if (r93 < 0) goto L26;
        r12 = true;
    L26:
        if (r12 == false) goto L65;
        B0.O r72 = r7.a(AbstractC0552a.E(r93, r93, r93, r93));
        float r13 = r6.t((androidx.compose.material3.a.f9042d - r6.f0(r84)) / 2.0f);
        float r22 = r6.t((androidx.compose.material3.a.f9041c - androidx.compose.material3.a.f9039a) - androidx.compose.material3.a.f9043e);
        boolean r32 = this.f5467u;
        if (r32 == true) goto L30;
    L32:
        if (r32 == false) goto L37;
        if (this.f5466t == true) goto L37;
        r13 = r6.t(R.q.f6146e);
    L39:
        C1750c r23 = this.f5469w;
        if (r23 == null) goto L42;
        Float r24 = (Float) r23.f15700e.getValue();
    L44:
        if (r24 != null) goto L46;
    L48:
        L5.F.x(i0(), null, new s1(this, r84, null), 3);
    L49:
        C1750c r25 = this.f5468v;
        if (r25 == null) goto L52;
        Float r26 = (Float) r25.f15700e.getValue();
    L53:
        if (r26 != null) goto L55;
    L57:
        L5.F.x(i0(), null, new t1(this, r13, null), 3);
    L59:
        if (Float.isNaN(this.f5471y) == false) goto L64;
        if (Float.isNaN(this.f5470x) == false) goto L64;
        this.f5471y = r84;
        this.f5470x = r13;
    L64:
        return r6.i(r93, r93, C1554t.f14915a, new C0232d(r72, this, r13));
    L55:
        if (r26.floatValue() != r13) goto L57;
    L52:
        r26 = null;
        goto L53
    L46:
        if (r24.floatValue() != r84) goto L48;
    L42:
        r24 = null;
    L37:
        if (this.f5466t == false) goto L39;
        r13 = r22;
        goto L39
    L30:
        if (this.f5466t == false) goto L32;
        r13 = r22 - r6.t(R.q.f6146e);
        goto L39
    L65:
        v0.c.Y("width(" + r93 + ") and height(" + r93 + ") must be >= 0");
        throw null;
    L20:
        r92 = r84;
        goto L21
    L11:
        if (r82 == false) goto L13;
    L16:
        r83 = androidx.compose.material3.a.f9039a;
        goto L17
    L13:
        if (this.f5466t == true) goto L16;
        r83 = androidx.compose.material3.a.f9040b;
        goto L17
    L5:
        if (r7.T(Y0.a.g(r8)) == 0) goto L7;
        r82 = true;
        goto L9
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int h(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.c(this, r12, r22, r32);
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        L5.F.x(i0(), null, new u1(this, null), 3);
    }
}
