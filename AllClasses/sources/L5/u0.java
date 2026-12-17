package L5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final /* synthetic */ class u0 extends kotlin.jvm.internal.j implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f3641a = null;

    static {
        f3641a = new u0(3, v0.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // B5.f
    public final Object invoke(Object r22, Object r32, Object r42) {
        v0 r23 = (v0) r22;
        if (r32 != null) goto L17;
        AtomicReferenceFieldUpdater r33 = v0.f3647a;
        r23.getClass();
    L5:
        Object r34 = v0.f3647a.get(r23);
        if ((r34 instanceof InterfaceC0296g0) == false) goto L7;
        if (r23.S(r34) < 0) goto L5;
        boolean r35 = true;
    L12:
        if (r35 == true) goto L14;
        throw null;
    L14:
        F.r(r23, true, new q0());
        throw null;
    L7:
        r35 = false;
        goto L12
    L17:
        throw new ClassCastException();
    }
}
