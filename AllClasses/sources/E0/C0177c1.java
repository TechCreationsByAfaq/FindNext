package E0;

import java.util.List;
import r.AbstractC1602k;
import r.C1609r;
import r.C1610s;

/* renamed from: E0.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0177c1 {

    /* renamed from: a, reason: collision with root package name */
    public final K0.j f2026a;

    /* renamed from: b, reason: collision with root package name */
    public final C1610s f2027b;

    public C0177c1(K0.o r52, C1609r r6) {
        this.f2026a = r52.f3377d;
        int[] r02 = AbstractC1602k.f15032a;
        this.f2027b = new C1610s();
        List r53 = K0.o.h(r52, 4);
        int r03 = r53.size();
        int r12 = 0;
    L3:
        if (r12 >= r03) goto L8;
        K0.o r22 = (K0.o) r53.get(r12);
        if (r6.b(r22.g) == false) goto L7;
        this.f2027b.a(r22.g);
    L7:
        r12 = r12 + 1;
        goto L3
    }
}
