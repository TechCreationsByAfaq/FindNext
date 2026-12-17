package G1;

import a.AbstractC0552a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;
import o5.C1514n;
import p5.AbstractC1545k;
import p5.AbstractC1547m;
import p5.AbstractC1557w;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class i extends AbstractC1789i implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ F1.e f2703a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ H1.b f2704b;

    @Override // B5.f
    public final Object invoke(Object r32, Object r42, Object r52) {
        i r02 = new i(3, (InterfaceC1690d) r52);
        r02.f2703a = (F1.e) r32;
        r02.f2704b = (H1.b) r42;
        return r02.invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r9);
        F1.e r92 = this.f2703a;
        H1.b r03 = this.f2704b;
        Set r12 = r03.a().keySet();
        ArrayList r22 = new ArrayList(AbstractC1547m.i0(r12));
        Iterator r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        r22.add(((H1.e) r13.next()).f2771a);
        goto L4
    L6:
        Map<String, ?> r14 = r92.f2248a.getAll();
        l.f(r14, "prefs.all");
        LinkedHashMap r32 = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> r15 = r14.entrySet().iterator();
    L7:
        boolean r52 = true;
        if (r15.hasNext() == false) goto L14;
        Map.Entry<String, ?> r42 = r15.next();
        String r6 = r42.getKey();
        LinkedHashSet r7 = r92.f2249b;
        if (r7 == null) goto L12;
        r52 = r7.contains(r6);
    L12:
        if (r52 == false) goto L7;
        r32.put(r42.getKey(), r42.getValue());
        goto L7
    L14:
        LinkedHashMap r93 = new LinkedHashMap(AbstractC1557w.X(r32.size()));
        Iterator r16 = r32.entrySet().iterator();
    L16:
        if (r16.hasNext() == false) goto L21;
        Map.Entry r33 = (Map.Entry) r16.next();
        Object r43 = r33.getKey();
        Object r34 = r33.getValue();
        if ((r34 instanceof Set) == false) goto L20;
        r34 = AbstractC1545k.N0((Iterable) r34);
    L20:
        r93.put(r43, r34);
        goto L16
    L21:
        LinkedHashMap r17 = new LinkedHashMap();
        Iterator r94 = r93.entrySet().iterator();
    L23:
        if (r94.hasNext() == false) goto L27;
        Map.Entry r35 = (Map.Entry) r94.next();
        if (r22.contains((String) r35.getKey()) == true) goto L23;
        r17.put(r35.getKey(), r35.getValue());
        goto L23
    L27:
        H1.b r95 = new H1.b(AbstractC1557w.d0(r03.a()), false);
        Iterator r04 = r17.entrySet().iterator();
    L29:
        if (r04.hasNext() == false) goto L49;
        Map.Entry r18 = (Map.Entry) r04.next();
        String r23 = (String) r18.getKey();
        Object r19 = r18.getValue();
        if ((r19 instanceof Boolean) == true) goto L32;
        if ((r19 instanceof Float) == true) goto L35;
        if ((r19 instanceof Integer) == true) goto L38;
        if ((r19 instanceof Long) == true) goto L41;
        if ((r19 instanceof String) == true) goto L44;
        if ((r19 instanceof Set) == false) goto L29;
        H1.e r24 = AbstractC0552a.X(r23);
        l.e(r19, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
        r95.e(r24, (Set) r19);
        goto L29
    L44:
        l.g(r23, "name");
        r95.e(new H1.e(r23), r19);
        goto L29
    L41:
        l.g(r23, "name");
        r95.e(new H1.e(r23), r19);
        goto L29
    L38:
        l.g(r23, "name");
        r95.e(new H1.e(r23), r19);
        goto L29
    L35:
        l.g(r23, "name");
        r95.e(new H1.e(r23), r19);
        goto L29
    L32:
        l.g(r23, "name");
        r95.e(new H1.e(r23), r19);
        goto L29
    L49:
        return new H1.b(AbstractC1557w.d0(r95.a()), true);
    }
}
