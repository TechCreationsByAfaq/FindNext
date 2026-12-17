package v3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import u.AbstractC1756i;
import y3.C1969h;
import y3.C1971j;
import y3.C1972k;
import y3.C1974m;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: f, reason: collision with root package name */
    public static final t f16239f = null;
    public static final t g = null;

    /* renamed from: a, reason: collision with root package name */
    public final List f16240a;

    /* renamed from: b, reason: collision with root package name */
    public List f16241b;

    /* renamed from: c, reason: collision with root package name */
    public C1824A f16242c;

    /* renamed from: d, reason: collision with root package name */
    public final List f16243d;

    /* renamed from: e, reason: collision with root package name */
    public final C1974m f16244e;

    static {
        C1971j r02 = C1971j.f17075b;
        f16239f = new t(1, r02);
        g = new t(2, r02);
    }

    public u(C1974m r12, List r22, List r32) {
        this.f16244e = r12;
        this.f16240a = r32;
        this.f16243d = r22;
    }

    public static u a(C1974m r32) {
        return new u(r32, Collections.emptyList(), Collections.emptyList());
    }

    public final TreeSet b() {
        TreeSet r02 = new TreeSet();
        Iterator r12 = this.f16243d.iterator();
    L4:
        if (r12.hasNext() == false) goto L11;
        Iterator r22 = ((k) r12.next()).c().iterator();
    L7:
        if (r22.hasNext() == false) goto L4;
        j r32 = (j) r22.next();
        if (r32.f() == false) goto L7;
        r02.add(r32.f16211c);
        goto L7
    L11:
        return r02;
    }

    public final synchronized List c() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.f16241b != null) goto L31;
        ArrayList r02 = new ArrayList();     // Catch: Throwable -> L9
        HashSet r12 = new HashSet();     // Catch: Throwable -> L9
        Iterator r22 = this.f16240a.iterator();     // Catch: Throwable -> L9
    L7:
        if (r22.hasNext() == false) goto L12;
        t r32 = (t) r22.next();     // Catch: Throwable -> L9
        r02.add(r32);     // Catch: Throwable -> L9
        r12.add(r32.f16238b.c());     // Catch: Throwable -> L9
        goto L7
    L12:
        if (this.f16240a.size() <= 0) goto L14;
        List r23 = this.f16240a;     // Catch: Throwable -> L9
        int r24 = ((t) r23.get(r23.size() - 1)).f16237a;     // Catch: Throwable -> L9
    L15:
        Iterator r42 = b().iterator();     // Catch: Throwable -> L9
    L17:
        if (r42.hasNext() == false) goto L24;
        C1971j r52 = (C1971j) r42.next();     // Catch: Throwable -> L9
        if (r12.contains(r52.c()) == true) goto L17;
        if (r52.equals(C1971j.f17075b) == true) goto L17;
        r02.add(new t(r24, r52));     // Catch: Throwable -> L9
        goto L17
    L24:
        if (r12.contains(C1971j.f17075b.c()) == false) goto L26;
    L30:
        this.f16241b = Collections.unmodifiableList(r02);     // Catch: Throwable -> L9
        goto L31
    L26:
        if (AbstractC1756i.c(r24, 1) == false) goto L28;
        t r13 = f16239f;     // Catch: Throwable -> L9
    L29:
        r02.add(r13);     // Catch: Throwable -> L9
        goto L30
    L28:
        r13 = g;     // Catch: Throwable -> L9
        goto L29
    L14:
        r24 = 1;
    L31:
        List r03 = this.f16241b;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r03;
    }

    public final boolean d(C1972k r10) {
        if (r10.d() == false) goto L55;
        C1974m r02 = r10.f17077a.f17072a;
        C1974m r22 = this.f16244e;
        if (C1969h.e(r22) == false) goto L7;
        boolean r03 = r22.equals(r02);
    L23:
        if (r03 == false) goto L56;
        Iterator r04 = c().iterator();
    L26:
        if (r04.hasNext() == false) goto L32;
        t r23 = (t) r04.next();
        if (r23.f16238b.equals(C1971j.f17075b) == true) goto L26;
        if (r10.f17081e.h(r23.f16238b) != null) goto L26;
        boolean r05 = false;
    L33:
        if (r05 == false) goto L57;
        Iterator r06 = this.f16243d.iterator();
    L36:
        if (r06.hasNext() == false) goto L40;
        if (((k) r06.next()).d(r10) == true) goto L36;
        boolean r102 = false;
    L41:
        if (r102 == true) goto L43;
        return false;
    L43:
        return true;
    L40:
        r102 = true;
        goto L41
    L57:
        return false;
    L32:
        r05 = true;
        goto L33
    L56:
        return false;
    L7:
        List r32 = r22.f17066a;
        boolean r7 = false;
        if (r32.size() > r02.f17066a.size()) goto L18;
        int r52 = 0;
    L12:
        if (r52 >= r32.size()) goto L17;
        if (r22.g(r52).equals(r02.g(r52)) == false) goto L18;
        r52 = r52 + 1;
        goto L12
    L17:
        r7 = true;
    L18:
        if (r7 == true) goto L20;
    L22:
        r03 = false;
        goto L23
    L20:
        if (r22.f17066a.size() != (r02.f17066a.size() - 1)) goto L22;
        r03 = true;
        goto L23
    L55:
        return false;
    }

    public final boolean e() {
        if (this.f16243d.isEmpty() == false) goto L12;
        List r02 = this.f16240a;
        if (r02.isEmpty() == true) goto L11;
        if (r02.size() == 1) goto L9;
        return false;
    L9:
        if (((t) r02.get(0)).f16238b.equals(C1971j.f17075b) == true) goto L11;
        return false;
    L11:
        return true;
    L12:
        return false;
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 != null) goto L7;
        return false;
    L7:
        if (u.class == r32.getClass()) goto L10;
        return false;
    L10:
        return f().equals(((u) r32).f());
    }

    public final synchronized C1824A f() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f16242c != null) goto L8;
        this.f16242c = g(c());     // Catch: Throwable -> L6
    L8:
        C1824A r02 = this.f16242c;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    }

    public final synchronized C1824A g(List r11) {
        monitor-enter(this);
        C1824A r9 = new C1824A(this.f16244e, null, this.f16243d, r11, -1, null, null);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r9;
    L6:
        th = move-exception;
        throw th;
    }

    public final int hashCode() {
        int r02 = f().hashCode() * 31;
        return AbstractC1756i.e(1) + r02;
    }

    public final String toString() {
        return "Query(target=" + f().toString() + ";limitType=LIMIT_TO_FIRST)";
    }
}
