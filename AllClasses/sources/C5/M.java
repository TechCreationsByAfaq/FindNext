package c5;

import java.util.List;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: b, reason: collision with root package name */
    public static final C0813a f9896b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0820h f9897c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0813a f9898d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0813a f9899e = null;

    /* renamed from: a, reason: collision with root package name */
    public int f9900a;

    static {
        f9896b = new C0813a("internal:health-checking-config");
        f9897c = new C0820h(5);
        f9898d = new C0813a("internal:has-health-check-producer-listener");
        f9899e = new C0813a("io.grpc.IS_PETIOLE_POLICY");
    }

    public j0 a(J r52) {
        List r02 = r52.f9893a;
        if (r02.isEmpty() == true) goto L5;
    L8:
        int r03 = this.f9900a;
        this.f9900a = r03 + 1;
        if (r03 != 0) goto L11;
        d(r52);
    L11:
        this.f9900a = 0;
        return j0.f9985e;
    L5:
        if (b() == true) goto L8;
        j0 r53 = j0.f9992n.g("NameResolver returned no usable address. addrs=" + r02 + ", attrs=" + r52.f9894b);
        c(r53);
        return r53;
    }

    public boolean b() {
        return false;
    }

    public abstract void c(j0 r12);

    public void d(J r32) {
        int r02 = this.f9900a;
        this.f9900a = r02 + 1;
        if (r02 != 0) goto L5;
        a(r32);
    L5:
        this.f9900a = 0;
    }

    public abstract void f();

    public void e() {
    }
}
