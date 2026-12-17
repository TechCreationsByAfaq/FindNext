package L5;

import java.util.concurrent.CancellationException;
import s5.InterfaceC1690d;
import s5.InterfaceC1694h;

/* renamed from: L5.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0302j0 extends InterfaceC1694h {
    InterfaceC0313q attachChild(InterfaceC0314s r12);

    void cancel(CancellationException r12);

    CancellationException getCancellationException();

    J5.i getChildren();

    S invokeOnCompletion(B5.c r12);

    S invokeOnCompletion(boolean r12, boolean r22, B5.c r32);

    boolean isActive();

    Object join(InterfaceC1690d r12);

    boolean start();
}
