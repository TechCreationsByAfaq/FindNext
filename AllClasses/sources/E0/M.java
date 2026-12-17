package E0;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import y3.AbstractC1976o;
import y3.C1971j;
import y3.C1972k;

/* loaded from: classes.dex */
public final class M implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1870a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1871b;

    public /* synthetic */ M(Object r12, int r22) {
        this.f1870a = r22;
        this.f1871b = r12;
    }

    @Override // java.util.Comparator
    public final int compare(Object r8, Object r9) {
        switch(this.f1870a) {
            case 0: goto L29;
            case 1: goto L24;
            case 2: goto L19;
            default: goto L4;
        };
    L4:
        C1972k r82 = (C1972k) r8;
        C1972k r92 = (C1972k) r9;
        Iterator r02 = ((List) this.f1871b).iterator();
    L5:
        int r22 = 0;
        if (r02.hasNext() == false) goto L18;
        v3.t r12 = (v3.t) r02.next();
        r12.getClass();
        C1971j r32 = C1971j.f17075b;
        C1971j r42 = r12.f16238b;
        boolean r33 = r42.equals(r32);
        int r13 = r12.f16237a;
        if (r33 == false) goto L11;
        int r14 = f5.f.n(r13);
        int r23 = r82.f17077a.a(r92.f17077a);
    L10:
        r22 = r23 * r14;
        if (r22 == 0) goto L5;
    L11:
        T3.t0 r34 = r82.f17081e.h(r42);
        T3.t0 r43 = r92.f17081e.h(r42);
        if (r34 == null) goto L15;
        if (r43 == null) goto L15;
        boolean r52 = true;
    L16:
        D5.b.B(r52, "Trying to compare documents on fields that don't exist.", new Object[0]);
        r14 = f5.f.n(r13);
        r23 = AbstractC1976o.b(r34, r43);
    L15:
        r52 = false;
    L18:
        return r22;
    L19:
        c5.h0 r03 = (c5.h0) this.f1871b;
        int r15 = r03.e(r8) - r03.e(r9);
        if (r15 == 0) goto L23;
        return r15;
    L23:
        return r8.getClass().getName().compareTo(r9.getClass().getName());
    L24:
        int r04 = ((M) this.f1871b).compare(r8, r9);
        if (r04 == 0) goto L28;
        return r04;
    L28:
        return K2.h.o(Integer.valueOf(((K0.o) r8).g), Integer.valueOf(((K0.o) r9).g));
    L29:
        int r05 = ((Comparator) this.f1871b).compare(r8, r9);
        if (r05 == 0) goto L33;
        return r05;
    L33:
        return D0.F.f1050Q.compare(((K0.o) r8).f3376c, ((K0.o) r9).f3376c);
    }

    public M(Comparator r22) {
        this.f1870a = 0;
        this.f1871b = r22;
    }

    public M(List r52) {
        this.f1870a = 3;
        Iterator r02 = r52.iterator();
    L3:
        boolean r22 = false;
    L5:
        if (r02.hasNext() == false) goto L11;
        v3.t r32 = (v3.t) r02.next();
        if (r22 == true) goto L10;
        if (r32.f16238b.equals(C1971j.f17075b) == false) goto L3;
    L10:
        r22 = true;
        goto L5
    L11:
        if (r22 == false) goto L15;
        this.f1871b = r52;
        return;
    L15:
        throw new IllegalArgumentException("QueryComparator needs to have a key ordering");
    }
}
