package L5;

import java.util.concurrent.ScheduledFuture;

/* renamed from: L5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0301j implements InterfaceC0303k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3609a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3610b;

    public /* synthetic */ C0301j(Object r12, int r22) {
        this.f3609a = r22;
        this.f3610b = r12;
    }

    @Override // L5.InterfaceC0303k
    public final void a(Throwable r22) {
        switch(this.f3609a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        ((S) this.f3610b).a();
        return;
    L6:
        ((B5.c) this.f3610b).invoke(r22);
        return;
    L8:
        ((ScheduledFuture) this.f3610b).cancel(false);
    }

    public final String toString() {
        switch(this.f3609a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return "DisposeOnCancel[" + ((S) this.f3610b) + ']';
    L7:
        return "CancelHandler.UserSupplied[" + ((B5.c) this.f3610b).getClass().getSimpleName() + '@' + F.n(this) + ']';
    L9:
        return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f3610b) + ']';
    }
}
