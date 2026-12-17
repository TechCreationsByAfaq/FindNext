package G1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import o5.C1514n;
import p5.AbstractC1547m;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class j extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2705a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set f2706b;

    public j(Set r12, InterfaceC1690d r22) {
        this.f2706b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        j r02 = new j(this.f2706b, r42);
        r02.f2705a = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((j) create((H1.b) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r52);
        Set r53 = ((H1.b) this.f2705a).a().keySet();
        ArrayList r03 = new ArrayList(AbstractC1547m.i0(r53));
        Iterator r54 = r53.iterator();
    L4:
        if (r54.hasNext() == false) goto L6;
        r03.add(((H1.e) r54.next()).f2771a);
        goto L4
    L6:
        LinkedHashSet r55 = k.f2707a;
        boolean r12 = true;
        Set r22 = this.f2706b;
        if (r22 == r55) goto L20;
        Set r23 = r22;
        if ((r23 instanceof Collection) == true) goto L12;
    L14:
        Iterator r56 = r23.iterator();
    L16:
        if (r56.hasNext() == false) goto L13;
        if (r03.contains((String) r56.next()) == true) goto L16;
    L13:
        r12 = false;
        goto L20
    L12:
        if (r23.isEmpty() == false) goto L14;
    L20:
        return Boolean.valueOf(r12);
    }
}
