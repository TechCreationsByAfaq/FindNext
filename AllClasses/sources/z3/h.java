package z3;

import T3.t0;
import c3.C0803o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import y3.C1969h;
import y3.C1971j;
import y3.C1972k;
import y3.C1973l;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public final C1969h f17143a;

    /* renamed from: b, reason: collision with root package name */
    public final m f17144b;

    /* renamed from: c, reason: collision with root package name */
    public final List f17145c;

    public h(C1969h r22, m r32) {
        this(r22, r32, new ArrayList());
    }

    public static h c(C1972k r6, f r7) {
        if (r6.c() == false) goto L29;
        if (r7 != null) goto L6;
    L8:
        C1969h r02 = r6.f17077a;
        if (r7 == null) goto L11;
        C1973l r62 = r6.f17081e;
        C1973l r12 = new C1973l();
        HashSet r22 = new HashSet();
        Iterator r72 = r7.f17140a.iterator();
    L18:
        if (r72.hasNext() == false) goto L28;
        C1971j r32 = (C1971j) r72.next();
        if (r22.contains(r32) == true) goto L18;
        if (r62.h(r32) == null) goto L24;
    L26:
        r12.i(r62.h(r32), r32);
        r22.add(r32);
        goto L18
    L24:
        if (r32.f17066a.size() <= 1) goto L26;
        r32 = (C1971j) r32.j();
        goto L26
    L28:
        return new l(r02, r12, new f(r22), m.f17155c);
    L11:
        if (r6.e() == false) goto L15;
        return new e(r02, m.f17155c);
    L15:
        return new o(r02, r6.f17081e, m.f17155c, new ArrayList());
    L6:
        if (r7.f17140a.isEmpty() == false) goto L8;
        return null;
    L29:
        return null;
    }

    public abstract f a(C1972k r12, f r22, C0803o r32);

    public abstract void b(C1972k r12, j r22);

    public abstract f d();

    public final boolean e(h r32) {
        C1969h r02 = r32.f17143a;
        if (this.f17143a.equals(r02) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f17144b.equals(r32.f17144b) == false) goto L7;
        return true;
    }

    public final int f() {
        int r02 = this.f17143a.f17072a.hashCode() * 31;
        return this.f17144b.hashCode() + r02;
    }

    public final String g() {
        return "key=" + this.f17143a + ", precondition=" + this.f17144b;
    }

    public final HashMap h(C0803o r6, C1972k r7) {
        List r12 = this.f17145c;
        HashMap r02 = new HashMap(r12.size());
        Iterator r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        g r22 = (g) r13.next();
        p r32 = r22.f17142b;
        C1973l r42 = r7.f17081e;
        C1971j r23 = r22.f17141a;
        r02.put(r23, r32.c(r42.h(r23), r6));
        goto L4
    L6:
        return r02;
    }

    public final HashMap i(C1972k r9, ArrayList r10) {
        List r22 = this.f17145c;
        HashMap r12 = new HashMap(r22.size());
        int r52 = 0;
        if (r22.size() != r10.size()) goto L5;
        boolean r32 = true;
    L6:
        D5.b.B(r32, "server transform count (%d) should match field transform count (%d)", new Object[]{Integer.valueOf(r10.size()), Integer.valueOf(r22.size())});
    L8:
        if (r52 >= r10.size()) goto L10;
        g r33 = (g) r22.get(r52);
        p r42 = r33.f17142b;
        C1973l r6 = r9.f17081e;
        C1971j r34 = r33.f17141a;
        r12.put(r34, r42.b(r6.h(r34), (t0) r10.get(r52)));
        r52 = r52 + 1;
        goto L8
    L10:
        return r12;
    L5:
        r32 = false;
        goto L6
    }

    public final void j(C1972k r32) {
        D5.b.B(r32.f17077a.equals(this.f17143a), "Can only apply a mutation to a document with the same key", new Object[0]);
    }

    public h(C1969h r12, m r22, List r32) {
        this.f17143a = r12;
        this.f17144b = r22;
        this.f17145c = r32;
    }
}
