package u;

import o5.C1514n;

/* loaded from: classes.dex */
public final class Z extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f15672a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f15673b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1755h f15674c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1760m f15675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B5.c f15676e;

    public Z(kotlin.jvm.internal.x r12, float r22, InterfaceC1755h r32, C1760m r42, B5.c r52) {
        this.f15672a = r12;
        this.f15673b = r22;
        this.f15674c = r32;
        this.f15675d = r42;
        this.f15676e = r52;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r8) {
        long r12 = ((Number) r8).longValue();
        Object r82 = this.f15672a.f12981a;
        kotlin.jvm.internal.l.d(r82);
        C1760m r52 = this.f15675d;
        B5.c r6 = this.f15676e;
        AbstractC1751d.j((C1758k) r82, r12, this.f15673b, this.f15674c, r52, r6);
        return C1514n.f14137a;
    }
}
