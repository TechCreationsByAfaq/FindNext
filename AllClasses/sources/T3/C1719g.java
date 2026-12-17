package t3;

import T3.t0;
import c3.C0803o;
import com.google.firebase.firestore.FirebaseFirestore;
import y3.C1969h;
import y3.C1972k;

/* renamed from: t3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1719g {

    /* renamed from: a, reason: collision with root package name */
    public final FirebaseFirestore f15549a;

    /* renamed from: b, reason: collision with root package name */
    public final C1969h f15550b;

    /* renamed from: c, reason: collision with root package name */
    public final C1972k f15551c;

    /* renamed from: d, reason: collision with root package name */
    public final C1737y f15552d;

    public C1719g(FirebaseFirestore r12, C1969h r22, C1972k r32, boolean r42, boolean r52) {
        r12.getClass();
        this.f15549a = r12;
        r22.getClass();
        this.f15550b = r22;
        this.f15551c = r32;
        this.f15552d = new C1737y(r52, r42);
    }

    public static Object a(Object r22, String r32, Class r42) {
        if (r22 != null) goto L6;
        return null;
    L6:
        if (r42.isInstance(r22) == true) goto L8;
        StringBuilder r33 = S0.r.v("Field '", r32, "' is not a ");
        r33.append(r42.getName());
        throw new RuntimeException(r33.toString());
    L8:
        return r42.cast(r22);
    }

    public final String b(String r52) {
        C1722j r02 = C1722j.a(r52);
        C1972k r12 = this.f15551c;
        if (r12 == null) goto L7;
        t0 r03 = r12.f17081e.h(r02.f15554a);
        if (r03 == null) goto L7;
        Object r04 = new L3.c(this.f15549a, 29).o(r03);
    L9:
        return (String) a(r04, r52, String.class);
    L7:
        r04 = null;
        goto L9
    }

    public final C0803o c(String r52) {
        C1722j r02 = C1722j.a(r52);
        C1972k r12 = this.f15551c;
        if (r12 == null) goto L7;
        t0 r03 = r12.f17081e.h(r02.f15554a);
        if (r03 == null) goto L7;
        Object r04 = new L3.c(this.f15549a, 29).o(r03);
    L9:
        return (C0803o) a(r04, r52, C0803o.class);
    L7:
        r04 = null;
        goto L9
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1719g) == true) goto L8;
        return false;
    L8:
        C1719g r53 = (C1719g) r52;
        FirebaseFirestore r12 = r53.f15549a;
        if (this.f15549a.equals(r12) == false) goto L23;
        if (this.f15550b.equals(r53.f15550b) == false) goto L23;
        if (this.f15552d.equals(r53.f15552d) == false) goto L23;
        C1972k r54 = r53.f15551c;
        C1972k r13 = this.f15551c;
        if (r13 != null) goto L18;
        if (r54 != null) goto L23;
        return true;
    L18:
        if (r54 == null) goto L23;
        if (r13.f17081e.equals(r54.f17081e) == false) goto L23;
        return true;
    L23:
        return false;
    }

    public final int hashCode() {
        int r12 = (this.f15550b.f17072a.hashCode() + (this.f15549a.hashCode() * 31)) * 31;
        int r02 = 0;
        C1972k r22 = this.f15551c;
        if (r22 == null) goto L5;
        int r32 = r22.f17077a.f17072a.hashCode();
    L6:
        int r13 = (r12 + r32) * 31;
        if (r22 == null) goto L10;
        r02 = r22.f17081e.hashCode();
    L10:
        return this.f15552d.hashCode() + ((r13 + r02) * 31);
    L5:
        r32 = 0;
        goto L6
    }

    public final String toString() {
        return "DocumentSnapshot{key=" + this.f15550b + ", metadata=" + this.f15552d + ", doc=" + this.f15551c + '}';
    }
}
