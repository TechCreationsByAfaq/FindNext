package u5;

import kotlin.jvm.internal.l;
import s5.C1691e;
import s5.InterfaceC1690d;
import s5.InterfaceC1692f;
import s5.InterfaceC1694h;
import s5.InterfaceC1696j;

/* renamed from: u5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1783c extends AbstractC1781a {
    private final InterfaceC1696j _context;
    private transient InterfaceC1690d intercepted;

    public AbstractC1783c(InterfaceC1690d r12, InterfaceC1696j r22) {
        super(r12);
        this._context = r22;
    }

    @Override // s5.InterfaceC1690d
    public InterfaceC1696j getContext() {
        InterfaceC1696j r02 = this._context;
        l.d(r02);
        return r02;
    }

    public final InterfaceC1690d intercepted() {
        InterfaceC1690d r02 = this.intercepted;
        if (r02 != null) goto L10;
        InterfaceC1692f r03 = (InterfaceC1692f) getContext().get(C1691e.f15463a);
        if (r03 == null) goto L8;
        r02 = r03.interceptContinuation(this);
        if (r02 == null) goto L8;
    L9:
        this.intercepted = r02;
    L8:
        r02 = this;
    L10:
        return r02;
    }

    @Override // u5.AbstractC1781a
    public void releaseIntercepted() {
        InterfaceC1690d r02 = this.intercepted;
        if (r02 == null) goto L6;
        if (r02 == this) goto L6;
        InterfaceC1694h r12 = getContext().get(C1691e.f15463a);
        l.d(r12);
        ((InterfaceC1692f) r12).releaseInterceptedContinuation(r02);
    L6:
        this.intercepted = C1782b.f15879a;
    }

    public AbstractC1783c(InterfaceC1690d r22) {
        if (r22 == null) goto L4;
        InterfaceC1696j r02 = r22.getContext();
    L5:
        this(r22, r02);
        return;
    L4:
        r02 = null;
        goto L5
    }
}
