package j0;

import o5.InterfaceC1503c;

/* renamed from: j0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1222k implements kotlin.jvm.internal.g {
    public final boolean equals(Object r32) {
        if ((r32 instanceof C1222k) == true) goto L5;
        return false;
    L5:
        if ((r32 instanceof kotlin.jvm.internal.g) == false) goto L9;
        InterfaceC1503c r33 = ((kotlin.jvm.internal.g) r32).getFunctionDelegate();
        return C1219h.f12636b.equals(r33);
    L9:
        return false;
    }

    @Override // kotlin.jvm.internal.g
    public final InterfaceC1503c getFunctionDelegate() {
        return C1219h.f12636b;
    }

    public final int hashCode() {
        return C1219h.f12636b.hashCode();
    }
}
