package e5;

/* loaded from: classes.dex */
public final class D1 implements F1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.protobuf.D f11239a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G0 f11240b;

    public D1(G0 r12, com.google.protobuf.D r22) {
        this.f11240b = r12;
        this.f11239a = r22;
    }

    @Override // e5.F1
    public final void a(L1 r42) {
        r42.f11334a.l(this.f11240b.f11259a.d(this.f11239a));
        r42.f11334a.flush();
    }
}
