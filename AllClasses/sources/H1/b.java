package H1;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import o5.C1507g;
import p5.AbstractC1545k;
import p5.AbstractC1547m;
import p5.AbstractC1557w;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f2765a;

    /* renamed from: b, reason: collision with root package name */
    public final x2.i f2766b;

    public b(LinkedHashMap r12, boolean r22) {
        this.f2765a = r12;
        this.f2766b = new x2.i(r22);
    }

    public final Map a() {
        Set r02 = this.f2765a.entrySet();
        int r12 = AbstractC1557w.X(AbstractC1547m.i0(r02));
        if (r12 >= 16) goto L5;
        r12 = 16;
    L5:
        LinkedHashMap r22 = new LinkedHashMap(r12);
        Iterator r03 = r02.iterator();
    L7:
        if (r03.hasNext() == false) goto L13;
        Map.Entry r13 = (Map.Entry) r03.next();
        Object r32 = r13.getValue();
        if ((r32 instanceof byte[]) == false) goto L11;
        Object r14 = r13.getKey();
        byte[] r33 = (byte[]) r32;
        byte[] r34 = Arrays.copyOf(r33, r33.length);
        l.f(r34, "copyOf(this, size)");
        C1507g r42 = new C1507g(r14, r34);
    L12:
        r22.put(r42.f14126a, r42.f14127b);
        goto L7
    L11:
        r42 = new C1507g(r13.getKey(), r13.getValue());
        goto L12
    L13:
        Map r04 = Collections.unmodifiableMap(r22);
        l.f(r04, "unmodifiableMap(map)");
        return r04;
    }

    public final void b() {
        if (((AtomicBoolean) this.f2766b.f16851b).get() == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
    }

    public final void c(e r22) {
        l.g(r22, "key");
        b();
        this.f2765a.remove(r22);
    }

    public final void d(e r22, Object r32) {
        l.g(r22, "key");
        e(r22, r32);
    }

    public final void e(e r32, Object r42) {
        l.g(r32, "key");
        b();
        if (r42 != null) goto L5;
        c(r32);
        return;
    L5:
        boolean r02 = r42 instanceof Set;
        LinkedHashMap r12 = this.f2765a;
        if (r02 == false) goto L9;
        Set r43 = Collections.unmodifiableSet(AbstractC1545k.N0((Set) r42));
        l.f(r43, "unmodifiableSet(set.toSet())");
        r12.put(r32, r43);
        return;
    L9:
        if ((r42 instanceof byte[]) == false) goto L11;
        byte[] r44 = (byte[]) r42;
        byte[] r45 = Arrays.copyOf(r44, r44.length);
        l.f(r45, "copyOf(this, size)");
        r12.put(r32, r45);
        return;
    L11:
        r12.put(r32, r42);
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof b) == true) goto L5;
        return false;
    L5:
        b r72 = (b) r7;
        LinkedHashMap r02 = r72.f2765a;
        LinkedHashMap r22 = this.f2765a;
        if (r02 != r22) goto L9;
        return true;
    L9:
        if (r02.size() == r22.size()) goto L11;
        return false;
    L11:
        LinkedHashMap r73 = r72.f2765a;
        if (r73.isEmpty() == true) goto L29;
        Iterator r74 = r73.entrySet().iterator();
    L16:
        if (r74.hasNext() == false) goto L29;
        Map.Entry r03 = (Map.Entry) r74.next();
        Object r42 = r22.get(r03.getKey());
        if (r42 == null) goto L27;
        Object r04 = r03.getValue();
        if ((r04 instanceof byte[]) == true) goto L22;
        boolean r05 = l.c(r04, r42);
    L28:
        if (r05 == true) goto L16;
        return false;
    L22:
        if ((r42 instanceof byte[]) == false) goto L27;
        if (Arrays.equals((byte[]) r04, (byte[]) r42) == false) goto L27;
        r05 = true;
    L27:
        r05 = false;
    L29:
        return true;
    }

    public final int hashCode() {
        Iterator r02 = this.f2765a.entrySet().iterator();
        int r12 = 0;
    L4:
        if (r02.hasNext() == false) goto L10;
        Object r22 = ((Map.Entry) r02.next()).getValue();
        if ((r22 instanceof byte[]) == false) goto L8;
        int r23 = Arrays.hashCode((byte[]) r22);
    L9:
        r12 = r12 + r23;
        goto L4
    L8:
        r23 = r22.hashCode();
        goto L9
    L10:
        return r12;
    }

    public final String toString() {
        return AbstractC1545k.z0(this.f2765a.entrySet(), ",\n", "{\n", "\n}", a.f2764a, 24);
    }

    public /* synthetic */ b(boolean r22) {
        this(new LinkedHashMap(), r22);
    }
}
