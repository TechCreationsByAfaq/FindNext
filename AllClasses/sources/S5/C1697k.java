package s5;

import java.io.Serializable;

/* renamed from: s5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1697k implements InterfaceC1696j, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final C1697k f15469a = null;

    static {
        f15469a = new C1697k();
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r22) {
        kotlin.jvm.internal.l.g(r22, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r22) {
        kotlin.jvm.internal.l.g(r22, "key");
        return this;
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r22) {
        kotlin.jvm.internal.l.g(r22, "context");
        return r22;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r12, B5.e r22) {
        return r12;
    }
}
