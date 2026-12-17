package c1;

import o5.C1514n;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.w f9786a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f9787b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y0.i f9788c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f9790e;

    public r(kotlin.jvm.internal.w r12, s r22, Y0.i r32, long r42, long r6) {
        this.f9786a = r12;
        this.f9787b = r22;
        this.f9788c = r32;
        this.f9789d = r42;
        this.f9790e = r6;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        s r02 = this.f9787b;
        v r12 = r02.getPositionProvider();
        Y0.k r52 = r02.getParentLayoutDirection();
        long r32 = this.f9789d;
        long r6 = this.f9790e;
        this.f9786a.f12980a = r12.a(this.f9788c, r32, r52, r6);
        return C1514n.f14137a;
    }
}
