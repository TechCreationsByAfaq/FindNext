package t3;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.C0924q0;
import java.util.ArrayList;
import java.util.Iterator;
import m3.C1369d;
import v3.F;
import y3.C1969h;
import y3.C1972k;

/* renamed from: t3.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1734v implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final C1714b f15579a;

    /* renamed from: b, reason: collision with root package name */
    public final F f15580b;

    /* renamed from: c, reason: collision with root package name */
    public final FirebaseFirestore f15581c;

    /* renamed from: d, reason: collision with root package name */
    public final C1737y f15582d;

    public C1734v(C1714b r12, F r22, FirebaseFirestore r32) {
        r12.getClass();
        this.f15579a = r12;
        r22.getClass();
        this.f15580b = r22;
        r32.getClass();
        this.f15581c = r32;
        this.f15582d = new C1737y(!r22.f16173f.f13416a.isEmpty(), r22.f16172e);
    }

    public final ArrayList a() {
        F r12 = this.f15580b;
        ArrayList r02 = new ArrayList(r12.f16169b.f17073a.size());
        Iterator r22 = r12.f16169b.f17074b.iterator();
    L3:
        C1369d r32 = (C1369d) r22;
        if (((Iterator) r32.f13415b).hasNext() == false) goto L6;
        C1972k r7 = (C1972k) r32.next();
        boolean r8 = r12.f16172e;
        C1969h r33 = r7.f17077a;
        boolean r9 = r12.f16173f.f13416a.a(r33);
        r02.add(new C1733u(this.f15581c, r7.f17077a, r7, r8, r9));
        goto L3
    L6:
        return r02;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1734v) == true) goto L8;
        return false;
    L8:
        C1734v r53 = (C1734v) r52;
        FirebaseFirestore r12 = r53.f15581c;
        if (this.f15581c.equals(r12) == false) goto L18;
        if (this.f15579a.equals(r53.f15579a) == false) goto L18;
        if (this.f15580b.equals(r53.f15580b) == false) goto L18;
        if (this.f15582d.equals(r53.f15582d) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f15581c.hashCode() * 31;
        int r12 = (this.f15579a.hashCode() + r02) * 31;
        int r03 = (this.f15580b.hashCode() + r12) * 31;
        return this.f15582d.hashCode() + r03;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0924q0(this, (C1369d) this.f15580b.f16169b.f17074b.iterator());
    }
}
