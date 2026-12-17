package l0;

import A.AbstractC0028w;
import D0.InterfaceC0142y;
import e0.AbstractC1005p;
import i0.C1180c;
import p5.C1554t;

/* loaded from: classes.dex */
public final class T extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: A, reason: collision with root package name */
    public long f13022A;

    /* renamed from: B, reason: collision with root package name */
    public long f13023B;

    /* renamed from: C, reason: collision with root package name */
    public C1180c f13024C;

    /* renamed from: s, reason: collision with root package name */
    public float f13025s;

    /* renamed from: t, reason: collision with root package name */
    public float f13026t;

    /* renamed from: u, reason: collision with root package name */
    public float f13027u;

    /* renamed from: v, reason: collision with root package name */
    public float f13028v;

    /* renamed from: w, reason: collision with root package name */
    public float f13029w;

    /* renamed from: x, reason: collision with root package name */
    public long f13030x;

    /* renamed from: y, reason: collision with root package name */
    public S f13031y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f13032z;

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
    public final B0.G g(B0.H r32, B0.E r42, long r52) {
        B0.O r43 = r42.a(r52);
        int r53 = r43.f423a;
        int r6 = r43.f424b;
        C1286n r02 = new C1286n(1, r43, this);
        return r32.i(r53, r6, C1554t.f14915a, r02);
    }

    @Override // D0.InterfaceC0142y
    public final /* synthetic */ int h(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.c(this, r12, r22, r32);
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        r02.append(this.f13025s);
        r02.append(", scaleY=");
        r02.append(this.f13026t);
        r02.append(", alpha = ");
        r02.append(this.f13027u);
        r02.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        r02.append(this.f13028v);
        r02.append(", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=");
        r02.append(this.f13029w);
        r02.append(", transformOrigin=");
        r02.append(W.c(this.f13030x));
        r02.append(", shape=");
        r02.append(this.f13031y);
        r02.append(", clip=");
        r02.append(this.f13032z);
        r02.append(", renderEffect=null, ambientShadowColor=");
        f5.f.y(this.f13022A, r02, ", spotShadowColor=");
        r02.append(C1292u.j(this.f13023B));
        r02.append(", compositingStrategy=CompositingStrategy(value=0))");
        return r02.toString();
    }
}
