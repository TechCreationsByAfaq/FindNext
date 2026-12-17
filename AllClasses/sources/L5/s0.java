package L5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final /* synthetic */ class s0 extends kotlin.jvm.internal.j implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public static final s0 f3639a = null;

    static {
        f3639a = new s0(3, v0.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // B5.f
    public final Object invoke(Object r22, Object r32, Object r42) {
        v0 r23 = (v0) r22;
        if (r32 != null) goto L18;
        AtomicReferenceFieldUpdater r33 = v0.f3647a;
        r23.getClass();
    L5:
        Object r34 = v0.f3647a.get(r23);
        if ((r34 instanceof InterfaceC0296g0) == false) goto L8;
        if (r23.S(r34) < 0) goto L5;
        F.r(r23, true, new T(r23));
        throw null;
    L8:
        if ((r34 instanceof C0318w) == true) goto L22;
        F.E(r34);
        throw null;
    L22:
        throw null;
    L18:
        throw new ClassCastException();
    }
}
