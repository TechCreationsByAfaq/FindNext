package D0;

import e0.AbstractC1005p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1221a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f1222b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1005p f1223c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0122d f1224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f1225e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0136s f1226f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f1227l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f1228m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f1229n;

    public /* synthetic */ c0(d0 r12, AbstractC1005p r22, C0122d r32, long r42, C0136s r6, boolean r7, boolean r8, float r9, int r10) {
        this.f1221a = r10;
        this.f1222b = r12;
        this.f1223c = r22;
        this.f1224d = r32;
        this.f1225e = r42;
        this.f1226f = r6;
        this.f1227l = r7;
        this.f1228m = r8;
        this.f1229n = r9;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f1221a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        int r12 = this.f1224d.a();
        AbstractC1005p r42 = AbstractC0124f.e(this.f1223c, r12);
        C0136s r8 = this.f1226f;
        boolean r9 = this.f1227l;
        this.f1222b.T0(r42, this.f1224d, this.f1225e, r8, r9, this.f1228m, this.f1229n);
        return C1514n.f14137a;
    L6:
        int r13 = this.f1224d.a();
        AbstractC1005p r14 = AbstractC0124f.e(this.f1223c, r13);
        boolean r142 = this.f1228m;
        d0 r22 = this.f1222b;
        C0122d r6 = this.f1224d;
        long r7 = this.f1225e;
        C0136s r15 = this.f1226f;
        boolean r10 = this.f1227l;
        if (r14 != null) goto L9;
        r22.I0(r6, r7, r15, r10, r142);
    L11:
        return C1514n.f14137a;
    L9:
        r22.getClass();
        float r122 = this.f1229n;
        r15.e(r14, r122, r142, new c0(r22, r14, r6, r7, r15, r10, r142, r122, 0));
        goto L11
    }
}
