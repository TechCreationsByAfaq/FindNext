package v3;

import T3.t0;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import y3.AbstractC1976o;
import y3.C1971j;
import y3.C1972k;

/* loaded from: classes.dex */
public class j extends k {

    /* renamed from: a, reason: collision with root package name */
    public final i f16209a;

    /* renamed from: b, reason: collision with root package name */
    public final t0 f16210b;

    /* renamed from: c, reason: collision with root package name */
    public final C1971j f16211c;

    public j(C1971j r12, i r22, t0 r32) {
        this.f16211c = r12;
        this.f16209a = r22;
        this.f16210b = r32;
    }

    public static j e(C1971j r6, i r7, t0 r8) {
        boolean r02 = r6.equals(C1971j.f17075b);
        i r12 = i.f16204n;
        i r22 = i.f16203m;
        i r32 = i.f16206p;
        i r42 = i.f16205o;
        if (r02 == false) goto L16;
        if (r7 == r42) goto L6;
        if (r7 == r32) goto L9;
        if (r7 == r22) goto L13;
        if (r7 == r12) goto L13;
        boolean r03 = true;
    L14:
        D5.b.B(r03, r7.f16208a.concat("queries don't make sense on document keys"), new Object[0]);
        return new q(r6, r7, r8);
    L13:
        r03 = false;
        goto L14
    L9:
        return new q(r6, r8, 1);
    L6:
        return new q(r6, r8, 0);
    L16:
        if (r7 == r22) goto L18;
        if (r7 != r42) goto L22;
        p r72 = new p(r6, r42, r8);
        D5.b.B(AbstractC1976o.f(r8), "InFilter expects an ArrayValue", new Object[0]);
        return r72;
    L22:
        if (r7 != r12) goto L25;
        C1825a r73 = new C1825a(r6, r12, r8, 0);
        D5.b.B(AbstractC1976o.f(r8), "ArrayContainsAnyFilter expects an ArrayValue", new Object[0]);
        return r73;
    L25:
        if (r7 != r32) goto L29;
        C1825a r74 = new C1825a(r6, r32, r8, 2);
        D5.b.B(AbstractC1976o.f(r8), "NotInFilter expects an ArrayValue", new Object[0]);
        return r74;
    L29:
        return new j(r6, r7, r8);
    L18:
        return new C1825a(r6, r22, r8, 1);
    }

    @Override // v3.k
    public final String a() {
        StringBuilder r02 = new StringBuilder();
        r02.append(this.f16211c.c());
        r02.append(this.f16209a.f16208a);
        t0 r12 = AbstractC1976o.f17090a;
        StringBuilder r13 = new StringBuilder();
        AbstractC1976o.a(r13, this.f16210b);
        r02.append(r13.toString());
        return r02.toString();
    }

    @Override // v3.k
    public final List b() {
        return Collections.singletonList(this);
    }

    @Override // v3.k
    public final List c() {
        return Collections.singletonList(this);
    }

    @Override // v3.k
    public boolean d(C1972k r6) {
        t0 r62 = r6.f17081e.h(this.f16211c);
        i r02 = i.f16200e;
        t0 r32 = this.f16210b;
        if (this.f16209a != r02) goto L11;
        if (r62 != null) goto L6;
        return false;
    L6:
        if (r62.S() == false) goto L8;
        return false;
    L8:
        if (g(AbstractC1976o.b(r62, r32)) == true) goto L10;
        return false;
    L10:
        return true;
    L11:
        if (r62 != null) goto L13;
        return false;
    L13:
        if (AbstractC1976o.k(r62) == AbstractC1976o.k(r32)) goto L15;
        return false;
    L15:
        if (g(AbstractC1976o.b(r62, r32)) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final boolean equals(Object r42) {
        if (r42 != null) goto L5;
        return false;
    L5:
        if ((r42 instanceof j) == false) goto L19;
        j r43 = (j) r42;
        if (this.f16209a == r43.f16209a) goto L10;
        return false;
    L10:
        if (this.f16211c.equals(r43.f16211c) == true) goto L12;
        return false;
    L12:
        if (this.f16210b.equals(r43.f16210b) == false) goto L18;
        return true;
    L18:
        return false;
    L19:
        return false;
    }

    public final boolean f() {
        return Arrays.asList(new i[]{i.f16197b, i.f16198c, i.f16201f, i.f16202l, i.f16200e, i.f16206p}).contains(this.f16209a);
    }

    public final boolean g(int r6) {
        i r22 = this.f16209a;
        int r32 = r22.ordinal();
        if (r32 == 0) goto L35;
        if (r32 != 1) goto L6;
        if (r6 > 0) goto L34;
        return true;
    L34:
        return false;
    L6:
        if (r32 != 2) goto L8;
        if (r6 != 0) goto L30;
        return true;
    L30:
        return false;
    L8:
        if (r32 != 3) goto L10;
        if (r6 == 0) goto L26;
        return true;
    L26:
        return false;
    L10:
        if (r32 != 4) goto L12;
        if (r6 <= 0) goto L22;
        return true;
    L22:
        return false;
    L12:
        if (r32 != 5) goto L17;
        if (r6 < 0) goto L16;
        return true;
    L16:
        return false;
    L17:
        D5.b.r("Unknown FieldFilter operator: %s", new Object[]{r22});
        throw null;
    L35:
        if (r6 >= 0) goto L38;
        return true;
    L38:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.f16209a.hashCode() + 1147) * 31;
        int r12 = (this.f16211c.hashCode() + r02) * 31;
        return this.f16210b.hashCode() + r12;
    }

    public final String toString() {
        return a();
    }
}
