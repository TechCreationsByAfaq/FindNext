package S;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import r0.C1613A;
import r0.C1632j;
import r0.C1633k;
import r0.C1634l;
import r0.C1635m;
import r0.C1636n;
import r0.C1638p;

/* loaded from: classes.dex */
public final class P0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6390a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f6391b;

    public P0(int r22) {
        this.f6390a = r22;
        switch(r22) {
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        this.f6391b = new ArrayList();
        return;
    L6:
        this.f6391b = new ArrayList(32);
        return;
    L8:
        this.f6391b = new ArrayList(2);
        return;
    L10:
        this.f6391b = new ArrayList(20);
        return;
    L12:
        this.f6391b = new ArrayList();
    }

    public void a(Object r42) {
        if (r42 != null) goto L4;
        return;
    L4:
        boolean r02 = r42 instanceof Object[];
        ArrayList r12 = this.f6391b;
        if (r02 == false) goto L10;
        Object[] r43 = (Object[]) r42;
        if (r43.length <= 0) goto L24;
        r12.ensureCapacity(r12.size() + r43.length);
        Collections.addAll(r12, r43);
        return;
    L24:
        return;
    L10:
        if ((r42 instanceof Collection) == false) goto L13;
        r12.addAll((Collection) r42);
        return;
    L13:
        if ((r42 instanceof Iterable) == false) goto L19;
        Iterator r44 = ((Iterable) r42).iterator();
    L16:
        if (r44.hasNext() == false) goto L31;
        r12.add(r44.next());
        goto L16
    L31:
        return;
    L19:
        if ((r42 instanceof Iterator) == false) goto L26;
        Iterator r45 = (Iterator) r42;
    L22:
        if (r45.hasNext() == false) goto L32;
        r12.add(r45.next());
        goto L22
    L32:
        return;
    L26:
        throw new UnsupportedOperationException("Don't know how to spread " + r42.getClass());
    }

    public void b(Object r32, String r42) {
        this.f6391b.add(r42 + "=" + r32);
    }

    public void c() {
        this.f6391b.add(C1632j.f15217c);
    }

    public void d(float r10, float r11, float r12, float r13, float r14, float r15) {
        this.f6391b.add(new C1633k(r10, r11, r12, r13, r14, r15));
    }

    public void e(float r10, float r11, float r12, float r13, float r14, float r15) {
        this.f6391b.add(new r0.s(r10, r11, r12, r13, r14, r15));
    }

    public void f(float r32) {
        this.f6391b.add(new C1634l(r32));
    }

    public void g(float r32) {
        this.f6391b.add(new r0.t(r32));
    }

    public void h(float r32, float r42) {
        this.f6391b.add(new C1635m(r32, r42));
    }

    public void i(float r32, float r42) {
        this.f6391b.add(new r0.u(r32, r42));
    }

    public void j(float r32, float r42) {
        this.f6391b.add(new C1636n(r32, r42));
    }

    public void k(float r32, float r42, float r52, float r6) {
        this.f6391b.add(new C1638p(r32, r42, r52, r6));
    }

    public void l(float r32, float r42, float r52, float r6) {
        this.f6391b.add(new r0.x(r32, r42, r52, r6));
    }

    public void m(float r32) {
        this.f6391b.add(new C1613A(r32));
    }

    public void n(float r32) {
        this.f6391b.add(new r0.z(r32));
    }

    public String toString() {
        switch(this.f6390a) {
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return this.f6391b.toString();
    }
}
