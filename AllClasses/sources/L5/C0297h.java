package L5;

import java.util.concurrent.locks.LockSupport;
import s5.InterfaceC1696j;

/* renamed from: L5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0297h extends AbstractC0283a {

    /* renamed from: d, reason: collision with root package name */
    public final Thread f3603d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0284a0 f3604e;

    public C0297h(InterfaceC1696j r22, Thread r32, AbstractC0284a0 r42) {
        super(r22, true);
        this.f3603d = r32;
        this.f3604e = r42;
    }

    @Override // L5.v0
    public final void l(Object r22) {
        Thread r23 = Thread.currentThread();
        Thread r02 = this.f3603d;
        if (kotlin.jvm.internal.l.c(r23, r02) == true) goto L6;
        LockSupport.unpark(r02);
        return;
    }
}
