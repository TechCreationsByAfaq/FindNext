package p5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import o5.C1507g;

/* renamed from: p5.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1557w extends D5.b {
    public static Object V(Object r22, Map r32) {
        kotlin.jvm.internal.l.g(r32, "<this>");
        if ((r32 instanceof InterfaceC1556v) == true) goto L14;
        Object r02 = r32.get(r22);
        if (r02 != null) goto L13;
        if (r32.containsKey(r22) == true) goto L13;
        throw new NoSuchElementException("Key " + r22 + " is missing in the map.");
    L13:
        return r02;
    L14:
        return ((InterfaceC1556v) r32).d();
    }

    public static HashMap W(C1507g... r22) {
        HashMap r02 = new HashMap(X(r22.length));
        b0(r02, r22);
        return r02;
    }

    public static int X(int r12) {
        if (r12 >= 0) goto L5;
        return r12;
    L5:
        if (r12 >= 3) goto L8;
        return r12 + 1;
    L8:
        if (r12 < 1073741824) goto L13;
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L13:
        return (int) ((r12 / 0.75f) + 1.0f);
    }

    public static Map Y(C1507g r12) {
        kotlin.jvm.internal.l.g(r12, "pair");
        Map r13 = Collections.singletonMap(r12.f14126a, r12.f14127b);
        kotlin.jvm.internal.l.f(r13, "singletonMap(...)");
        return r13;
    }

    public static Map Z(C1507g... r22) {
        if (r22.length <= 0) goto L6;
        LinkedHashMap r02 = new LinkedHashMap(X(r22.length));
        b0(r02, r22);
        return r02;
    L6:
        return C1554t.f14915a;
    }

    public static LinkedHashMap a0(C1507g... r22) {
        LinkedHashMap r02 = new LinkedHashMap(X(r22.length));
        b0(r02, r22);
        return r02;
    }

    public static final void b0(HashMap r42, C1507g[] r52) {
        int r02 = r52.length;
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L5;
        C1507g r22 = r52[r12];
        r42.put(r22.f14126a, r22.f14127b);
        r12 = r12 + 1;
        goto L3
    }

    public static Map c0(ArrayList r32) {
        C1554t r02 = C1554t.f14915a;
        int r12 = r32.size();
        if (r12 != 0) goto L5;
        return r02;
    L5:
        if (r12 == 1) goto L11;
        LinkedHashMap r03 = new LinkedHashMap(X(r32.size()));
        Iterator r33 = r32.iterator();
    L8:
        if (r33.hasNext() == false) goto L14;
        C1507g r13 = (C1507g) r33.next();
        r03.put(r13.f14126a, r13.f14127b);
        goto L8
    L14:
        return r03;
    L11:
        return Y((C1507g) r32.get(0));
    }

    public static LinkedHashMap d0(Map r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        return new LinkedHashMap(r12);
    }

    public static final Map e0(LinkedHashMap r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        Map.Entry r13 = (Map.Entry) r12.entrySet().iterator().next();
        Map r14 = Collections.singletonMap(r13.getKey(), r13.getValue());
        kotlin.jvm.internal.l.f(r14, "with(...)");
        return r14;
    }
}
