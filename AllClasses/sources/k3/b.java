package k3;

import B3.C0091p;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f12921a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f12922b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f12923c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12924d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12925e;

    /* renamed from: f, reason: collision with root package name */
    public final d f12926f;
    public final Set g;

    public b(String r12, Set r22, Set r32, int r42, int r52, d r6, Set r7) {
        this.f12921a = r12;
        this.f12922b = Collections.unmodifiableSet(r22);
        this.f12923c = Collections.unmodifiableSet(r32);
        this.f12924d = r42;
        this.f12925e = r52;
        this.f12926f = r6;
        this.g = Collections.unmodifiableSet(r7);
    }

    public static C1266a a(Class r22) {
        return new C1266a(r22, new Class[0]);
    }

    public static b b(Object r10, Class r11, Class... r12) {
        HashSet r02 = new HashSet();
        HashSet r13 = new HashSet();
        HashSet r9 = new HashSet();
        r02.add(r.a(r11));
        int r112 = r12.length;
        int r22 = 0;
    L3:
        if (r22 >= r112) goto L6;
        Class r32 = r12[r22];
        v0.c.u(r32, "Null interface");
        r02.add(r.a(r32));
        r22 = r22 + 1;
        goto L3
    L6:
        return new b(null, new HashSet(r02), new HashSet(r13), 0, 0, new C0091p(r10, 19), r9);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f12922b.toArray()) + ">{" + this.f12924d + ", type=" + this.f12925e + ", deps=" + Arrays.toString(this.f12923c.toArray()) + "}";
    }
}
