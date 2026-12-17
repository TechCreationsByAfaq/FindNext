package E2;

import android.os.Parcel;
import c5.p0;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class a extends AbstractC1960a {
    public static final e CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f2167a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2168b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2169c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2170d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2171e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2172f;

    /* renamed from: l, reason: collision with root package name */
    public final int f2173l;

    /* renamed from: m, reason: collision with root package name */
    public final Class f2174m;

    /* renamed from: n, reason: collision with root package name */
    public final String f2175n;

    /* renamed from: o, reason: collision with root package name */
    public h f2176o;

    /* renamed from: p, reason: collision with root package name */
    public final D2.a f2177p;

    static {
        CREATOR = new e();
    }

    public a(int r12, int r22, boolean r32, int r42, boolean r52, String r6, int r7, String r8, D2.b r9) {
        this.f2167a = r12;
        this.f2168b = r22;
        this.f2169c = r32;
        this.f2170d = r42;
        this.f2171e = r52;
        this.f2172f = r6;
        this.f2173l = r7;
        if (r8 != null) goto L5;
        this.f2174m = null;
        this.f2175n = null;
    L6:
        if (r9 != null) goto L9;
        this.f2177p = null;
        return;
    L9:
        D2.a r13 = r9.f1561b;
        if (r13 == null) goto L14;
        this.f2177p = r13;
        return;
    L14:
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    L5:
        this.f2174m = d.class;
        this.f2175n = r8;
        goto L6
    }

    public static a b(int r9, String r10) {
        return new a(7, true, 7, true, r10, r9, null);
    }

    public final String toString() {
        p0 r02 = new p0(this);
        r02.b(Integer.valueOf(this.f2167a), "versionCode");
        r02.b(Integer.valueOf(this.f2168b), "typeIn");
        r02.b(Boolean.valueOf(this.f2169c), "typeInArray");
        r02.b(Integer.valueOf(this.f2170d), "typeOut");
        r02.b(Boolean.valueOf(this.f2171e), "typeOutArray");
        r02.b(this.f2172f, "outputFieldName");
        r02.b(Integer.valueOf(this.f2173l), "safeParcelFieldId");
        String r12 = this.f2175n;
        if (r12 != null) goto L5;
        r12 = null;
    L5:
        r02.b(r12, "concreteTypeName");
        Class r13 = this.f2174m;
        if (r13 == null) goto L8;
        r02.b(r13.getCanonicalName(), "concreteType.class");
    L8:
        D2.a r14 = this.f2177p;
        if (r14 == null) goto L12;
        r02.b(r14.getClass().getCanonicalName(), "converterName");
    L12:
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f2167a);
        AbstractC1812s.r(r6, 2, 4);
        r6.writeInt(this.f2168b);
        AbstractC1812s.r(r6, 3, 4);
        r6.writeInt(this.f2169c ? 1 : 0);
        AbstractC1812s.r(r6, 4, 4);
        r6.writeInt(this.f2170d);
        AbstractC1812s.r(r6, 5, 4);
        r6.writeInt(this.f2171e ? 1 : 0);
        AbstractC1812s.m(r6, 6, this.f2172f, false);
        AbstractC1812s.r(r6, 7, 4);
        r6.writeInt(this.f2173l);
        D2.b r12 = null;
        String r22 = this.f2175n;
        if (r22 != null) goto L5;
        r22 = null;
    L5:
        AbstractC1812s.m(r6, 8, r22, false);
        D2.a r23 = this.f2177p;
        if (r23 != null) goto L9;
    L11:
        AbstractC1812s.l(r6, 9, r12, r7, false);
        AbstractC1812s.t(r02, r6);
        return;
    L9:
        if ((r23 instanceof D2.a) == false) goto L14;
        r12 = new D2.b(r23);
        goto L11
    L14:
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    public a(int r22, boolean r32, int r42, boolean r52, String r6, int r7, Class r8) {
        this.f2167a = 1;
        this.f2168b = r22;
        this.f2169c = r32;
        this.f2170d = r42;
        this.f2171e = r52;
        this.f2172f = r6;
        this.f2173l = r7;
        this.f2174m = r8;
        if (r8 != null) goto L5;
        this.f2175n = null;
    L6:
        this.f2177p = null;
        return;
    L5:
        this.f2175n = r8.getCanonicalName();
        goto L6
    }
}
