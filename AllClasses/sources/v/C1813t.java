package v;

import k0.AbstractC1241a;
import k0.C1246f;
import l0.C1278f;
import n0.C1387b;
import n0.C1393h;
import o5.C1514n;

/* renamed from: v.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1813t extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f16076a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.U f16077b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f16078c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f16079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f16080e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f16081f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f16082l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1393h f16083m;

    public C1813t(boolean r12, l0.U r22, long r32, float r52, float r6, long r7, long r9, C1393h r11) {
        this.f16076a = r12;
        this.f16077b = r22;
        this.f16078c = r32;
        this.f16079d = r52;
        this.f16080e = r6;
        this.f16081f = r7;
        this.f16082l = r9;
        this.f16083m = r11;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r15) {
        D0.H r02 = (D0.H) r15;
        r02.a();
        if (this.f16076a == false) goto L5;
        f5.f.l(r02, this.f16077b, 0, 0, this.f16078c, null, 246);
    L15:
        return C1514n.f14137a;
    L5:
        long r12 = this.f16078c;
        float r152 = AbstractC1241a.b(r12);
        float r32 = this.f16079d;
        if (r152 >= r32) goto L13;
        float r6 = this.f16080e;
        C1387b r153 = r02.f1091a;
        float r13 = C1246f.d(r153.f13598b.z());
        float r22 = this.f16080e;
        float r7 = r13 - r22;
        float r8 = C1246f.b(r153.f13598b.z()) - r22;
        l0.U r14 = this.f16077b;
        long r10 = this.f16078c;
        C1278f r154 = r153.f13598b;
        long r122 = r154.z();
        r154.o().p();
        ((C1278f) ((C.y) r154.f13045a).f877b).o().h(r6, r6, r7, r8, 0);     // Catch: Throwable -> L10
        f5.f.l(r02, r14, 0, 0, r10, null, 246);     // Catch: Throwable -> L10
        f5.f.z(r154, r122);
    L10:
        th = move-exception;
        f5.f.z(r154, r122);
        throw th;
    L13:
        long r62 = AbstractC1812s.d(r32, r12);
        C1393h r82 = this.f16083m;
        f5.f.l(r02, this.f16077b, this.f16081f, this.f16082l, r62, r82, 208);
        goto L15
    }
}
