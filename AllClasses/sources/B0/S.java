package B0;

import java.util.ArrayList;
import o5.C1514n;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class S extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f433a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f434b;

    public /* synthetic */ S(int r12, ArrayList r22) {
        this.f433a = r12;
        this.f434b = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r6) {
        switch(this.f433a) {
            case 0: goto L22;
            case 1: goto L17;
            case 2: goto L12;
            default: goto L4;
        };
    L4:
        N r62 = (N) r6;
        ArrayList r02 = this.f434b;
        int r12 = AbstractC1546l.d0(r02);
        if (r12 < 0) goto L11;
        int r32 = 0;
    L7:
        N.f(r62, (O) r02.get(r32), 0, 0);
        if (r32 == r12) goto L11;
        r32 = r32 + 1;
    L11:
        return C1514n.f14137a;
    L12:
        N r63 = (N) r6;
        ArrayList r03 = this.f434b;
        int r13 = r03.size();
        int r33 = 0;
    L13:
        if (r33 >= r13) goto L16;
        N.f(r63, (O) r03.get(r33), 0, 0);
        r33 = r33 + 1;
        goto L13
    L16:
        return C1514n.f14137a;
    L17:
        N r64 = (N) r6;
        ArrayList r04 = this.f434b;
        int r14 = r04.size();
        int r34 = 0;
    L18:
        if (r34 >= r14) goto L21;
        N.d(r64, (O) r04.get(r34), 0, 0);
        r34 = r34 + 1;
        goto L18
    L21:
        return C1514n.f14137a;
    L22:
        N r65 = (N) r6;
        ArrayList r05 = this.f434b;
        int r15 = r05.size();
        int r35 = 0;
    L23:
        if (r35 >= r15) goto L26;
        N.g(r65, (O) r05.get(r35), 0, 0);
        r35 = r35 + 1;
        goto L23
    L26:
        return C1514n.f14137a;
    }
}
