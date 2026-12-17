package K0;

import E0.Y;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import o5.InterfaceC1503c;

/* loaded from: classes.dex */
public final class j implements Iterable, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f3366a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3367b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3368c;

    public j() {
        this.f3366a = new LinkedHashMap();
    }

    public final boolean c(u r22) {
        return this.f3366a.containsKey(r22);
    }

    public final Object e(u r42) {
        Object r02 = this.f3366a.get(r42);
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new IllegalStateException("Key not present: " + r42 + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof j) == true) goto L8;
        return false;
    L8:
        j r53 = (j) r52;
        if (kotlin.jvm.internal.l.c(this.f3366a, r53.f3366a) == true) goto L12;
        return false;
    L12:
        if (this.f3367b == r53.f3367b) goto L15;
        return false;
    L15:
        if (this.f3368c == r53.f3368c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f3366a.hashCode() * 31;
        int r22 = 1237;
        if (this.f3367b == false) goto L5;
        int r12 = 1231;
    L6:
        int r03 = (r02 + r12) * 31;
        if (this.f3368c == false) goto L10;
        r22 = 1231;
    L10:
        return r03 + r22;
    L5:
        r12 = 1237;
        goto L6
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f3366a.entrySet().iterator();
    }

    public final void k(u r52, Object r6) {
        boolean r02 = r6 instanceof a;
        LinkedHashMap r12 = this.f3366a;
        if (r02 == true) goto L5;
    L13:
        r12.put(r52, r6);
        return;
    L5:
        if (r12.containsKey(r52) == false) goto L13;
        Object r03 = r12.get(r52);
        kotlin.jvm.internal.l.e(r03, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        a r04 = (a) r03;
        a r62 = (a) r6;
        String r32 = r62.f3330a;
        if (r32 != null) goto L9;
        r32 = r04.f3330a;
    L9:
        InterfaceC1503c r63 = r62.f3331b;
        if (r63 != null) goto L12;
        r63 = r04.f3331b;
    L12:
        r12.put(r52, new a(r32, r63));
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        if (this.f3367b == false) goto L5;
        r02.append("mergeDescendants=true");
        String r12 = ", ";
    L7:
        if (this.f3368c == false) goto L9;
        r02.append(r12);
        r02.append("isClearingSemantics=true");
        r12 = ", ";
    L9:
        Iterator r32 = this.f3366a.entrySet().iterator();
    L11:
        if (r32.hasNext() == false) goto L14;
        Map.Entry r42 = (Map.Entry) r32.next();
        u r52 = (u) r42.getKey();
        Object r43 = r42.getValue();
        r02.append(r12);
        r02.append(r52.f3428a);
        r02.append(" : ");
        r02.append(r43);
        r12 = ", ";
        goto L11
    L14:
        return Y.z(this) + "{ " + r02 + " }";
    L5:
        r12 = "";
        goto L7
    }
}
