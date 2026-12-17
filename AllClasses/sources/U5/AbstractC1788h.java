package u5;

import kotlin.jvm.internal.l;
import kotlin.jvm.internal.y;
import kotlin.jvm.internal.z;
import s5.InterfaceC1690d;

/* renamed from: u5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1788h extends AbstractC1787g implements kotlin.jvm.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final int f15882a;

    public AbstractC1788h(InterfaceC1690d r12) {
        super(r12);
        this.f15882a = 2;
    }

    @Override // kotlin.jvm.internal.h
    public final int getArity() {
        return this.f15882a;
    }

    @Override // u5.AbstractC1781a
    public final String toString() {
        if (getCompletion() != null) goto L6;
        y.f12982a.getClass();
        String r02 = z.a(this);
        l.f(r02, "renderLambdaToString(...)");
        return r02;
    L6:
        return super.toString();
    }
}
