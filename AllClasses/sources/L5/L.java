package L5;

import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class L extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f3559a;

    public L(Throwable r32, AbstractC0321z r42, InterfaceC1696j r52) {
        super("Coroutine dispatcher " + r42 + " threw an exception, context = " + r52, r32);
        this.f3559a = r32;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f3559a;
    }
}
