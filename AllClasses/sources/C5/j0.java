package c5;

import d4.AbstractC0984a;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: d, reason: collision with root package name */
    public static final List f9984d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final j0 f9985e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final j0 f9986f = null;
    public static final j0 g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final j0 f9987h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final j0 f9988i = null;
    public static final j0 j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final j0 f9989k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final j0 f9990l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final j0 f9991m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final j0 f9992n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final X f9993o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final X f9994p = null;

    /* renamed from: a, reason: collision with root package name */
    public final i0 f9995a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9996b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f9997c;

    static {
        TreeMap r02 = new TreeMap();
        i0[] r12 = i0.values();
        int r22 = r12.length;
        int r42 = 0;
    L3:
        if (r42 >= r22) goto L9;
        i0 r52 = r12[r42];
        j0 r6 = (j0) r02.put(Integer.valueOf(r52.f9980a), new j0(r52, null, null));
        if (r6 != null) goto L8;
        r42 = r42 + 1;
        goto L3
    L8:
        throw new IllegalStateException("Code value duplication between " + r6.f9995a.name() + " & " + r52.name());
    L9:
        f9984d = Collections.unmodifiableList(new ArrayList(r02.values()));
        f9985e = i0.f9962c.a();
        f9986f = i0.f9963d.a();
        g = i0.f9964e.a();
        i0.f9965f.a();
        f9987h = i0.f9966l.a();
        i0.f9967m.a();
        i0.f9968n.a();
        f9988i = i0.f9969o.a();
        j = i0.f9978x.a();
        f9989k = i0.f9970p.a();
        f9990l = i0.f9971q.a();
        i0.f9972r.a();
        i0.f9973s.a();
        i0.f9974t.a();
        f9991m = i0.f9975u.a();
        f9992n = i0.f9976v.a();
        i0.f9977w.a();
        f9993o = new X("grpc-status", false, new C0820h(10));
        f9994p = new X("grpc-message", false, new C0820h(1));
    }

    public j0(i0 r22, String r32, Throwable r42) {
        v0.c.t(r22, "code");
        this.f9995a = r22;
        this.f9996b = r32;
        this.f9997c = r42;
    }

    public static String b(j0 r22) {
        String r02 = r22.f9996b;
        i0 r12 = r22.f9995a;
        if (r02 != null) goto L7;
        return r12.toString();
    L7:
        return r12 + ": " + r22.f9996b;
    }

    public static j0 c(int r22) {
        if (r22 < 0) goto L9;
        List r02 = f9984d;
        if (r22 >= r02.size()) goto L9;
        return (j0) r02.get(r22);
    L9:
        return g.g("Unknown code " + r22);
    }

    public static j0 d(Throwable r22) {
        v0.c.t(r22, "t");
        Throwable r02 = r22;
    L3:
        if (r02 == null) goto L14;
        if ((r02 instanceof k0) == true) goto L7;
        if ((r02 instanceof l0) == true) goto L11;
        r02 = r02.getCause();
        goto L3
    L11:
        return ((l0) r02).f10008a;
    L7:
        return ((k0) r02).f10004a;
    L14:
        return g.f(r22);
    }

    public final j0 a(String r6) {
        if (r6 != null) goto L4;
        return this;
    L4:
        Throwable r02 = this.f9997c;
        i0 r12 = this.f9995a;
        String r22 = this.f9996b;
        if (r22 != null) goto L9;
        return new j0(r12, r6, r02);
    L9:
        return new j0(r12, r22 + "\n" + r6, r02);
    }

    public final boolean e() {
        if (i0.f9962c != this.f9995a) goto L5;
        return true;
    L5:
        return false;
    }

    public final j0 f(Throwable r42) {
        if (AbstractC1693g.x(this.f9997c, r42) == false) goto L6;
        return this;
    L6:
        return new j0(this.f9995a, this.f9996b, r42);
    }

    public final j0 g(String r42) {
        if (AbstractC1693g.x(this.f9996b, r42) == false) goto L6;
        return this;
    L6:
        return new j0(this.f9995a, r42, this.f9997c);
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f9995a.name(), "code");
        r02.a(this.f9996b, "description");
        Throwable r12 = this.f9997c;
        Object r13 = r12;
        if (r12 == null) goto L5;
        Object r22 = X2.g.f7299a;
        StringWriter r23 = new StringWriter();
        r12.printStackTrace(new PrintWriter(r23));
        r13 = r23.toString();
    L5:
        r02.a(r13, "cause");
        return r02.toString();
    }
}
