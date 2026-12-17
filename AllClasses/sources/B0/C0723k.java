package b0;

import B.O;
import T3.A;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p5.AbstractC1546l;
import p5.AbstractC1557w;
import s5.AbstractC1693g;

/* renamed from: b0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0723k implements InterfaceC0722j {

    /* renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.m f9458a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f9459b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f9460c;

    /* JADX WARN: Multi-variable type inference failed */
    public C0723k(Map r12, B5.c r22) {
        this.f9458a = (kotlin.jvm.internal.m) r22;
        if (r12 == null) goto L5;
        LinkedHashMap r13 = AbstractC1557w.d0(r12);
    L6:
        this.f9459b = r13;
        this.f9460c = new LinkedHashMap();
        return;
    L5:
        r13 = new LinkedHashMap();
        goto L6
    }

    public final Map a() {
        LinkedHashMap r22 = AbstractC1557w.d0(this.f9459b);
        Iterator r32 = this.f9460c.entrySet().iterator();
    L4:
        if (r32.hasNext() == false) goto L25;
        Map.Entry r42 = (Map.Entry) r32.next();
        String r52 = (String) r42.getKey();
        List r43 = (List) r42.getValue();
        if (r43.size() == 1) goto L7;
        int r6 = r43.size();
        ArrayList r7 = new ArrayList(r6);
        int r8 = 0;
    L15:
        if (r8 >= r6) goto L24;
        Object r9 = ((B5.a) r43.get(r8)).invoke();
        if (r9 == null) goto L23;
        if (b(r9) == true) goto L23;
        throw new IllegalStateException(A.w(r9).toString());
    L23:
        r7.add(r9);
        r8 = r8 + 1;
        goto L15
    L24:
        r22.put(r52, r7);
        goto L4
    L7:
        Object r44 = ((B5.a) r43.get(0)).invoke();
        if (r44 == null) goto L4;
        if (b(r44) == false) goto L13;
        r22.put(r52, AbstractC1546l.b0(new Object[]{r44}));
        goto L4
    L13:
        throw new IllegalStateException(A.w(r44).toString());
    L25:
        return r22;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // b0.InterfaceC0722j
    public final boolean b(Object r22) {
        return ((Boolean) this.f9458a.invoke(r22)).booleanValue();
    }

    @Override // b0.InterfaceC0722j
    public final Object c(String r52) {
        LinkedHashMap r02 = this.f9459b;
        List r12 = (List) r02.remove(r52);
        if (r12 != null) goto L5;
    L10:
        return null;
    L5:
        if (r12.isEmpty() == true) goto L10;
        if (r12.size() <= 1) goto L12;
        r02.put(r52, r12.subList(1, r12.size()));
    L12:
        return r12.get(0);
    }

    @Override // b0.InterfaceC0722j
    public final InterfaceC0721i d(String r42, B5.a r52) {
        int r02 = r42.length();
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L13;
        if (AbstractC1693g.K(r42.charAt(r12)) == false) goto L6;
        r12 = r12 + 1;
        goto L3
    L6:
        LinkedHashMap r03 = this.f9460c;
        Object r13 = r03.get(r42);
        if (r13 != null) goto L9;
        r13 = new ArrayList();
        r03.put(r42, r13);
    L9:
        ((List) r13).add(r52);
        return new O(this, r42, r52);
    L13:
        throw new IllegalArgumentException("Registered key is empty or blank");
    }
}
