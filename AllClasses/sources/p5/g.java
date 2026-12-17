package P5;

import A.AbstractC0028w;
import L5.F;
import O5.InterfaceC0382h;
import O5.InterfaceC0383i;
import java.util.ArrayList;
import o5.C1514n;
import p5.AbstractC1545k;
import s5.C1697k;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public abstract class g implements q {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1696j f5616a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5617b;

    /* renamed from: c, reason: collision with root package name */
    public final N5.a f5618c;

    public g(InterfaceC1696j r12, int r22, N5.a r32) {
        this.f5616a = r12;
        this.f5617b = r22;
        this.f5618c = r32;
    }

    public abstract Object a(N5.s r12, InterfaceC1690d r22);

    public abstract g b(InterfaceC1696j r12, int r22, N5.a r32);

    public InterfaceC0382h c() {
        return null;
    }

    @Override // P5.q
    public final InterfaceC0382h j(InterfaceC1696j r52, int r6, N5.a r7) {
        InterfaceC1696j r02 = this.f5616a;
        InterfaceC1696j r53 = r52.plus(r02);
        N5.a r12 = N5.a.f4295a;
        N5.a r22 = this.f5618c;
        int r32 = this.f5617b;
        if (r7 != r12) goto L21;
        if (r32 == (-3)) goto L19;
        if (r6 != (-3)) goto L11;
    L9:
        r6 = r32;
        goto L19
    L11:
        if (r32 == (-2)) goto L19;
        if (r6 == (-2)) goto L9;
        r6 = r6 + r32;
        if (r6 >= 0) goto L19;
        r6 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L19:
        r7 = r22;
    L21:
        if (kotlin.jvm.internal.l.c(r53, r02) == false) goto L26;
        if (r6 != r32) goto L26;
        if (r7 != r22) goto L26;
        return this;
    L26:
        return b(r53, r6, r7);
    }

    @Override // O5.InterfaceC0382h
    public Object k(InterfaceC0383i r32, InterfaceC1690d r42) {
        Object r33 = F.h(new e(r32, this, null), r42);
        if (r33 != EnumC1740a.f15587a) goto L6;
        return r33;
    L6:
        return C1514n.f14137a;
    }

    public String toString() {
        ArrayList r02 = new ArrayList(4);
        C1697k r12 = C1697k.f15469a;
        InterfaceC1696j r22 = this.f5616a;
        if (r22 == r12) goto L5;
        r02.add("context=" + r22);
    L5:
        int r23 = this.f5617b;
        if (r23 == (-3)) goto L8;
        r02.add("capacity=" + r23);
    L8:
        N5.a r13 = N5.a.f4295a;
        N5.a r24 = this.f5618c;
        if (r24 == r13) goto L11;
        r02.add("onBufferOverflow=" + r24);
    L11:
        StringBuilder r6 = new StringBuilder();
        r6.append(getClass().getSimpleName());
        r6.append('[');
        return AbstractC0028w.q(r6, AbstractC1545k.z0(r02, ", ", null, null, null, 62), ']');
    }
}
