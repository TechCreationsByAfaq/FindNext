package P;

import C.C0108j;
import l0.InterfaceC1293v;
import o5.InterfaceC1503c;

/* loaded from: classes.dex */
public final /* synthetic */ class o1 implements InterfaceC1293v, kotlin.jvm.internal.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0108j f5362a;

    public o1(C0108j r12) {
        this.f5362a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof InterfaceC1293v) == true) goto L5;
        return false;
    L5:
        if ((r32 instanceof kotlin.jvm.internal.g) == false) goto L9;
        InterfaceC1503c r33 = ((kotlin.jvm.internal.g) r32).getFunctionDelegate();
        return this.f5362a.equals(r33);
    L9:
        return false;
    }

    @Override // kotlin.jvm.internal.g
    public final InterfaceC1503c getFunctionDelegate() {
        return this.f5362a;
    }

    public final int hashCode() {
        return this.f5362a.hashCode();
    }
}
