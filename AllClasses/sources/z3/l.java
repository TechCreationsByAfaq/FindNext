package z3;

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
import y3.C1975n;

/* loaded from: classes.dex */
public final class l extends h {

    /* renamed from: d, reason: collision with root package name */
    public final C1973l f17153d;

    /* renamed from: e, reason: collision with root package name */
    public final f f17154e;

    public l(C1969h r7, C1973l r8, f r9, m r10) {
        this(r7, r8, r9, r10, new ArrayList());
    }

    @Override // z3.h
    public final f a(C1972k r32, f r42, C0803o r52) {
        j(r32);
        if (this.f17144b.a(r32) == true) goto L5;
        return r42;
    L5:
        HashMap r53 = h(r52, r32);
        HashMap r02 = k();
        C1973l r12 = r32.f17081e;
        r12.j(r02);
        r12.j(r53);
        r32.a(r32.f17079c, r32.f17081e);
        r32.f17082f = 1;
        r32.f17079c = C1975n.f17088b;
        if (r42 != null) goto L9;
        return null;
    L9:
        HashSet r33 = new HashSet(r42.f17140a);
        r33.addAll(this.f17154e.f17140a);
        ArrayList r43 = new ArrayList();
        Iterator r54 = this.f17145c.iterator();
    L11:
        if (r54.hasNext() == false) goto L13;
        r43.add(((g) r54.next()).f17141a);
        goto L11
    L13:
        r33.addAll(r43);
        return new f(r33);
    }

    @Override // z3.h
    public final void b(C1972k r52, j r6) {
        j(r52);
        if (this.f17144b.a(r52) == true) goto L6;
        r52.f17079c = r6.f17150a;
        r52.f17078b = 4;
        r52.f17081e = new C1973l();
        r52.f17082f = 2;
        return;
    L6:
        HashMap r02 = i(r52, r6.f17151b);
        C1973l r22 = r52.f17081e;
        r22.j(k());
        r22.j(r02);
        C1973l r03 = r52.f17081e;
        r52.a(r6.f17150a, r03);
        r52.f17082f = 2;
    }

    @Override // z3.h
    public final f d() {
        return this.f17154e;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L19:
        return false;
    L8:
        if (l.class != r52.getClass()) goto L19;
        l r53 = (l) r52;
        if (e(r53) == false) goto L18;
        if (this.f17153d.equals(r53.f17153d) == false) goto L18;
        if (this.f17145c.equals(r53.f17145c) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        int r02 = f() * 31;
        return this.f17153d.hashCode() + r02;
    }

    public final HashMap k() {
        HashMap r02 = new HashMap();
        Iterator r12 = this.f17154e.f17140a.iterator();
    L4:
        if (r12.hasNext() == false) goto L8;
        C1971j r22 = (C1971j) r12.next();
        if (r22.h() == true) goto L4;
        r02.put(r22, this.f17153d.h(r22));
        goto L4
    L8:
        return r02;
    }

    public final String toString() {
        return "PatchMutation{" + g() + ", mask=" + this.f17154e + ", value=" + this.f17153d + "}";
    }

    public l(C1969h r12, C1973l r22, f r32, m r42, List r52) {
        super(r12, r42, r52);
        this.f17153d = r22;
        this.f17154e = r32;
    }
}
