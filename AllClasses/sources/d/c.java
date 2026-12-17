package D;

import a.AbstractC0552a;
import k0.C1244d;
import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final U.d f1022a;

    public c() {
        this.f1022a = new U.d(new d[16]);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005a -> B:20:0x005d). Please report as a decompilation issue!!! */
    public final Object a(C1244d r8, AbstractC1783c r9) {
        if ((r9 instanceof b) == false) goto L7;
        b r02 = (b) r9;
        int r12 = r02.f1021l;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1021l = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.f1019e;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f1021l;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        int r82 = r02.f1018d;
        int r23 = r02.f1017c;
        Object[] r42 = r02.f1016b;
        C1244d r52 = r02.f1015a;
        K2.h.R(r92);
        C1244d r93 = r52;
    L20:
        r82 = r82 + 1;
        if (r82 >= r23) goto L23;
    L17:
        d r53 = (d) r42[r82];
        r02.f1015a = r93;
        r02.f1016b = r42;
        r02.f1017c = r23;
        r02.f1018d = r82;
        r02.f1021l = 1;
        if (AbstractC0552a.U(r53, r93, r02) != r13) goto L20;
        return r13;
    L23:
        return C1514n.f14137a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r92);
        U.d r94 = this.f1022a;
        r23 = r94.f6956c;
        if (r23 <= 0) goto L23;
        Object[] r95 = r94.f6954a;
        r93 = r8;
        r82 = 0;
        r42 = r95;
    L7:
        r02 = new b(this, r9);
        goto L8
    }
}
