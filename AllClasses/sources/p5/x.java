package P5;

import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import u5.InterfaceC1784d;

/* loaded from: classes.dex */
public final class x implements InterfaceC1690d, InterfaceC1784d {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1690d f5650a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1696j f5651b;

    public x(InterfaceC1690d r12, InterfaceC1696j r22) {
        this.f5650a = r12;
        this.f5651b = r22;
    }

    @Override // u5.InterfaceC1784d
    public final InterfaceC1784d getCallerFrame() {
        InterfaceC1690d r02 = this.f5650a;
        if ((r02 instanceof InterfaceC1784d) == true) goto L7;
        return null;
    L7:
        return (InterfaceC1784d) r02;
    }

    @Override // s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        return this.f5651b;
    }

    @Override // s5.InterfaceC1690d
    public final void resumeWith(Object r22) {
        this.f5650a.resumeWith(r22);
    }
}
