package L5;

/* renamed from: L5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0289d implements InterfaceC0303k {

    /* renamed from: a, reason: collision with root package name */
    public final C0287c[] f3589a;

    public C0289d(C0287c[] r12) {
        this.f3589a = r12;
    }

    @Override // L5.InterfaceC0303k
    public final void a(Throwable r12) {
        b();
    }

    public final void b() {
        C0287c[] r02 = this.f3589a;
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L9;
        S r32 = r02[r22].f3587f;
        if (r32 == null) goto L7;
        r32.a();
        r22 = r22 + 1;
        goto L3
    L7:
        kotlin.jvm.internal.l.l("handle");
        throw null;
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f3589a + ']';
    }
}
