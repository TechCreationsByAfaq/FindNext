package a2;

import o5.C1514n;

/* renamed from: a2.i2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0589i2 extends kotlin.jvm.internal.j implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0571e0 f8346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f8347b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f8348c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q5.c f8349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f8350e;

    public C0589i2(C0571e0 r7, B5.c r8, S.X r9, Q5.c r10, S.X r11) {
        this.f8346a = r7;
        this.f8347b = r8;
        this.f8348c = r9;
        this.f8349d = r10;
        this.f8350e = r11;
        super(0, kotlin.jvm.internal.k.class, "reload", "SafetyFlow$reload(Lcom/findnext/app/FamilyLocation;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;)V", 0);
    }

    @Override // B5.a
    public final Object invoke() {
        C0571e0 r02 = this.f8346a;
        if (r02 == null) goto L5;
        Long r03 = Long.valueOf(r02.f8253d);
    L6:
        B5.c r32 = this.f8347b;
        S.X r42 = this.f8348c;
        T3.A.h(this.f8349d, this.f8350e, r42, "Could not refresh. Check your connection.", new C0632t2(r32, r03, r42, null));
        return C1514n.f14137a;
    L5:
        r03 = null;
        goto L6
    }
}
