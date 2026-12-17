package L5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final /* synthetic */ class t0 extends kotlin.jvm.internal.j implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public static final t0 f3640a = null;

    static {
        f3640a = new t0(3, v0.class, "onAwaitInternalProcessResFunc", "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // B5.f
    public final Object invoke(Object r12, Object r22, Object r32) {
        AtomicReferenceFieldUpdater r23 = v0.f3647a;
        ((v0) r12).getClass();
        if ((r32 instanceof C0318w) == true) goto L6;
        return r32;
    L6:
        throw ((C0318w) r32).f3650a;
    }
}
