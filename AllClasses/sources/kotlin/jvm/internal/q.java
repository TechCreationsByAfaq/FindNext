package kotlin.jvm.internal;

/* loaded from: classes.dex */
public abstract class q extends s implements I5.h {
    public q(Class r7, String r8, String r9, int r10) {
        super(r10, r7, c.NO_RECEIVER, r8, r9);
    }

    @Override // kotlin.jvm.internal.c
    public final I5.b computeReflected() {
        y.f12982a.getClass();
        return this;
    }

    @Override // B5.c
    public final Object invoke(Object r12) {
        return get(r12);
    }
}
