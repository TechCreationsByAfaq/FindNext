package P;

import O5.InterfaceC0383i;
import o5.C1514n;
import s5.InterfaceC1690d;
import z.C1981a;
import z.C1982b;

/* renamed from: P.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0425p implements InterfaceC0383i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5363a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0.q f5364b;

    public /* synthetic */ C0425p(c0.q r12, int r22) {
        this.f5363a = r22;
        this.f5364b = r12;
    }

    @Override // O5.InterfaceC0383i
    public final Object b(Object r22, InterfaceC1690d r32) {
        switch(this.f5363a) {
            case 0: goto L36;
            default: goto L4;
        };
    L4:
        z.i r23 = (z.i) r22;
        boolean r33 = r23 instanceof z.g;
        c0.q r02 = this.f5364b;
        if (r33 == false) goto L8;
        r02.add(r23);
    L35:
        return C1514n.f14137a;
    L8:
        if ((r23 instanceof z.h) == false) goto L11;
        r02.remove(((z.h) r23).f17127a);
        goto L35
    L11:
        if ((r23 instanceof z.d) == false) goto L14;
        r02.add(r23);
        goto L35
    L14:
        if ((r23 instanceof z.e) == false) goto L17;
        r02.remove(((z.e) r23).f17123a);
        goto L35
    L17:
        if ((r23 instanceof z.l) == false) goto L20;
        r02.add(r23);
        goto L35
    L20:
        if ((r23 instanceof z.m) == false) goto L23;
        r02.remove(((z.m) r23).f17131a);
        goto L35
    L23:
        if ((r23 instanceof z.k) == false) goto L26;
        r02.remove(((z.k) r23).f17129a);
        goto L35
    L26:
        if ((r23 instanceof C1982b) == false) goto L29;
        r02.add(r23);
        goto L35
    L29:
        if ((r23 instanceof z.c) == false) goto L32;
        r02.remove(((z.c) r23).f17122a);
        goto L35
    L32:
        if ((r23 instanceof C1981a) == false) goto L35;
        r02.remove(((C1981a) r23).f17121a);
        goto L35
    L36:
        z.i r24 = (z.i) r22;
        boolean r34 = r24 instanceof z.g;
        c0.q r03 = this.f5364b;
        if (r34 == false) goto L40;
        r03.add(r24);
    L58:
        return C1514n.f14137a;
    L40:
        if ((r24 instanceof z.h) == false) goto L43;
        r03.remove(((z.h) r24).f17127a);
        goto L58
    L43:
        if ((r24 instanceof z.d) == false) goto L46;
        r03.add(r24);
        goto L58
    L46:
        if ((r24 instanceof z.e) == false) goto L49;
        r03.remove(((z.e) r24).f17123a);
        goto L58
    L49:
        if ((r24 instanceof z.l) == false) goto L52;
        r03.add(r24);
        goto L58
    L52:
        if ((r24 instanceof z.m) == false) goto L55;
        r03.remove(((z.m) r24).f17131a);
        goto L58
    L55:
        if ((r24 instanceof z.k) == false) goto L58;
        r03.remove(((z.k) r24).f17129a);
        goto L58
    }
}
