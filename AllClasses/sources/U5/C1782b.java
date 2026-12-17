package u5;

import s5.InterfaceC1690d;
import s5.InterfaceC1696j;

/* renamed from: u5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1782b implements InterfaceC1690d {

    /* renamed from: a, reason: collision with root package name */
    public static final C1782b f15879a = null;

    static {
        f15879a = new C1782b();
    }

    @Override // s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // s5.InterfaceC1690d
    public final void resumeWith(Object r22) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
