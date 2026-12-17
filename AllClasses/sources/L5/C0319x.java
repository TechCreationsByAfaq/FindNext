package L5;

import S.C0464d;
import S.C0488p;
import a2.W2;
import o5.C1514n;
import s5.C1689c;
import s5.C1691e;
import s5.C1697k;
import s5.InterfaceC1692f;
import s5.InterfaceC1694h;
import s5.InterfaceC1696j;

/* renamed from: L5.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0319x implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3652a;

    public /* synthetic */ C0319x(int r12) {
        this.f3652a = 7;
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        switch(this.f3652a) {
            case 0: goto L53;
            case 1: goto L52;
            case 2: goto L50;
            case 3: goto L47;
            case 4: goto L33;
            case 5: goto L25;
            case 6: goto L23;
            case 7: goto L21;
            case 8: goto L16;
            default: goto L4;
        };
    L4:
        InterfaceC1696j r43 = (InterfaceC1696j) r42;
        InterfaceC1694h r53 = (InterfaceC1694h) r52;
        kotlin.jvm.internal.l.g(r43, "acc");
        kotlin.jvm.internal.l.g(r53, "element");
        InterfaceC1696j r44 = r43.minusKey(r53.getKey());
        C1697k r02 = C1697k.f15469a;
        if (r44 == r02) goto L56;
        C1691e r12 = C1691e.f15463a;
        InterfaceC1692f r22 = (InterfaceC1692f) r44.get(r12);
        if (r22 != null) goto L11;
        C1689c r03 = new C1689c(r53, r44);
    L15:
        return r03;
    L11:
        InterfaceC1696j r45 = r44.minusKey(r12);
        if (r45 == r02) goto L55;
        r03 = new C1689c(r22, new C1689c(r53, r45));
        goto L15
    L55:
        return new C1689c(r22, r53);
    L56:
        return r53;
    L16:
        String r46 = (String) r42;
        InterfaceC1694h r54 = (InterfaceC1694h) r52;
        kotlin.jvm.internal.l.g(r46, "acc");
        kotlin.jvm.internal.l.g(r54, "element");
        if (r46.length() != 0) goto L20;
        return r54.toString();
    L20:
        return r46 + ", " + r54;
    L21:
        ((Integer) r52).getClass();
        W2.g(C0464d.W(1), (C0488p) r42);
        return C1514n.f14137a;
    L23:
        InterfaceC1694h r55 = (InterfaceC1694h) r52;
        return (Q5.v) r42;
    L25:
        F0 r47 = (F0) r42;
        InterfaceC1694h r56 = (InterfaceC1694h) r52;
        if (r47 == null) goto L29;
        return r47;
    L29:
        if ((r56 instanceof F0) == true) goto L58;
        return null;
    L58:
        return (F0) r56;
    L33:
        InterfaceC1694h r57 = (InterfaceC1694h) r52;
        if ((r57 instanceof F0) == true) goto L36;
        return r42;
    L36:
        if ((r42 instanceof Integer) == false) goto L38;
        Integer r48 = (Integer) r42;
    L40:
        if (r48 == null) goto L42;
        int r49 = r48.intValue();
    L43:
        if (r49 != 0) goto L46;
        return r57;
    L46:
        return Integer.valueOf(r49 + 1);
    L42:
        r49 = 1;
        goto L43
    L38:
        r48 = null;
        goto L40
    L47:
        InterfaceC1694h r58 = (InterfaceC1694h) r52;
        return Integer.valueOf(((Integer) r42).intValue() + 1);
    L53:
        Boolean r410 = (Boolean) r42;
        r410.booleanValue();
        InterfaceC1694h r59 = (InterfaceC1694h) r52;
        return r410;
    L50:
        return ((InterfaceC1696j) r42).plus((InterfaceC1694h) r52);
    L52:
        return ((InterfaceC1696j) r42).plus((InterfaceC1694h) r52);
    }

    public /* synthetic */ C0319x(int r12, byte r22) {
        this.f3652a = r12;
    }
}
