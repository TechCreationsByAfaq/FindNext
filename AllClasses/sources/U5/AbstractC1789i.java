package u5;

import kotlin.jvm.internal.l;
import kotlin.jvm.internal.y;
import kotlin.jvm.internal.z;
import s5.InterfaceC1690d;

/* renamed from: u5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1789i extends AbstractC1783c implements kotlin.jvm.internal.h {
    private final int arity;

    public AbstractC1789i(int r12, InterfaceC1690d r22) {
        super(r22);
        this.arity = r12;
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    @Override // u5.AbstractC1781a
    public String toString() {
        if (getCompletion() != null) goto L6;
        y.f12982a.getClass();
        String r02 = z.a(this);
        l.f(r02, "renderLambdaToString(...)");
        return r02;
    L6:
        return super.toString();
    }
}
