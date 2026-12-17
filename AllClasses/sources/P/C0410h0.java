package P;

import S.C0464d;
import S.C0488p;
import e0.C1003n;
import o5.C1514n;

/* renamed from: P.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0410h0 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0414j0 f5138a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f5139b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z.j f5140c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1003n f5141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n1 f5142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.S f5143f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f5144l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f5145m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5146n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f5147o;

    public C0410h0(C0414j0 r12, boolean r22, z.j r32, C1003n r42, n1 r52, l0.S r6, float r7, float r8, int r9, int r10) {
        this.f5138a = r12;
        this.f5139b = r22;
        this.f5140c = r32;
        this.f5141d = r42;
        this.f5142e = r52;
        this.f5143f = r6;
        this.f5144l = r7;
        this.f5145m = r8;
        this.f5146n = r9;
        this.f5147o = r10;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r13) {
        C0488p r8 = (C0488p) r12;
        ((Number) r13).intValue();
        int r9 = C0464d.W(this.f5146n | 1);
        n1 r42 = this.f5142e;
        l0.S r52 = this.f5143f;
        int r10 = this.f5147o;
        this.f5138a.a(this.f5139b, this.f5140c, this.f5141d, r42, r52, this.f5144l, this.f5145m, r8, r9, r10);
        return C1514n.f14137a;
    }
}
