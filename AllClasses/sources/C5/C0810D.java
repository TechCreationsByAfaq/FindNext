package c5;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: c5.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0810D {

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicLong f9876d = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f9877a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9878b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9879c;

    static {
        f9876d = new AtomicLong();
    }

    public C0810D(String r32, String r42, long r52) {
        v0.c.t(r32, "typeName");
        v0.c.p("empty type", !r32.isEmpty());
        this.f9877a = r32;
        this.f9878b = r42;
        this.f9879c = r52;
    }

    public static C0810D a(Class r32, String r42) {
        String r02 = r32.getSimpleName();
        if (r02.isEmpty() == false) goto L7;
        r02 = r32.getName().substring(r32.getPackage().getName().length() + 1);
    L7:
        return new C0810D(r02, r42, f9876d.incrementAndGet());
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(this.f9877a + "<" + this.f9879c + ">");
        String r12 = this.f9878b;
        if (r12 == null) goto L6;
        r02.append(": (");
        r02.append(r12);
        r02.append(')');
    L6:
        return r02.toString();
    }
}
