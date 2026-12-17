package u5;

import s5.C1697k;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;

/* renamed from: u5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1787g extends AbstractC1781a {
    public AbstractC1787g(InterfaceC1690d r22) {
        super(r22);
        if (r22 != null) goto L5;
        return;
    L5:
        if (r22.getContext() != C1697k.f15469a) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
    }

    @Override // s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        return C1697k.f15469a;
    }
}
