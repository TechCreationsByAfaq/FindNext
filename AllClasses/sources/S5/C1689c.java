package s5;

import A.AbstractC0028w;
import L5.C0319x;
import java.io.Serializable;

/* renamed from: s5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1689c implements InterfaceC1696j, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1696j f15461a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1694h f15462b;

    public C1689c(InterfaceC1694h r22, InterfaceC1696j r32) {
        kotlin.jvm.internal.l.g(r32, "left");
        kotlin.jvm.internal.l.g(r22, "element");
        this.f15461a = r32;
        this.f15462b = r22;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L4;
    L30:
        return true;
    L4:
        if ((r7 instanceof C1689c) == false) goto L36;
        C1689c r72 = (C1689c) r7;
        r72.getClass();
        int r02 = 2;
        C1689c r22 = r72;
        int r32 = 2;
    L6:
        InterfaceC1696j r23 = r22.f15461a;
        if ((r23 instanceof C1689c) == false) goto L9;
        r22 = (C1689c) r23;
    L10:
        if (r22 == null) goto L11;
        r32 = r32 + 1;
        goto L6
    L11:
        C1689c r24 = this;
    L12:
        InterfaceC1696j r25 = r24.f15461a;
        if ((r25 instanceof C1689c) == false) goto L15;
        r24 = (C1689c) r25;
    L16:
        if (r24 == null) goto L17;
        r02 = r02 + 1;
        goto L12
    L17:
        if (r32 != r02) goto L37;
        C1689c r03 = this;
    L19:
        InterfaceC1694h r26 = r03.f15462b;
        if (kotlin.jvm.internal.l.c(r72.get(r26.getKey()), r26) == false) goto L21;
        InterfaceC1696j r04 = r03.f15461a;
        if ((r04 instanceof C1689c) == false) goto L25;
        r03 = (C1689c) r04;
        goto L19
    L25:
        kotlin.jvm.internal.l.e(r04, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
        InterfaceC1694h r05 = (InterfaceC1694h) r04;
        boolean r73 = kotlin.jvm.internal.l.c(r72.get(r05.getKey()), r05);
    L26:
        if (r73 == true) goto L30;
        return false;
    L21:
        r73 = false;
        goto L26
    L37:
        return false;
    L15:
        r24 = null;
        goto L16
    L9:
        r22 = null;
        goto L10
    L36:
        return false;
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r22, B5.e r32) {
        return r32.invoke(this.f15461a.fold(r22, r32), this.f15462b);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r32) {
        kotlin.jvm.internal.l.g(r32, "key");
        C1689c r02 = this;
    L3:
        InterfaceC1694h r12 = r02.f15462b.get(r32);
        if (r12 != null) goto L5;
        InterfaceC1696j r03 = r02.f15461a;
        if ((r03 instanceof C1689c) == false) goto L10;
        r02 = (C1689c) r03;
        goto L3
    L10:
        return r03.get(r32);
    L5:
        return r12;
    }

    public final int hashCode() {
        int r02 = this.f15461a.hashCode();
        return this.f15462b.hashCode() + r02;
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r42) {
        kotlin.jvm.internal.l.g(r42, "key");
        InterfaceC1694h r02 = this.f15462b;
        InterfaceC1694h r12 = r02.get(r42);
        InterfaceC1696j r22 = this.f15461a;
        if (r12 == null) goto L5;
        return r22;
    L5:
        InterfaceC1696j r43 = r22.minusKey(r42);
        if (r43 != r22) goto L9;
        return this;
    L9:
        if (r43 != C1697k.f15469a) goto L12;
        return r02;
    L12:
        return new C1689c(r02, r43);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r42) {
        kotlin.jvm.internal.l.g(r42, "context");
        if (r42 != C1697k.f15469a) goto L6;
        return this;
    L6:
        return (InterfaceC1696j) r42.fold(this, new C0319x(9, (byte) 0));
    }

    public final String toString() {
        return AbstractC0028w.q(new StringBuilder("["), (String) fold("", new C0319x(8, (byte) 0)), ']');
    }
}
