package R0;

import S0.r;
import java.util.List;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class k implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final k f6244b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final k f6245c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final k f6246d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final k f6247e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final k f6248f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final k f6249l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final List f6250m = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f6251a;

    static {
        k r02 = new k(100);
        k r12 = new k(200);
        k r22 = new k(300);
        k r32 = new k(400);
        k r42 = new k(500);
        k r52 = new k(600);
        f6244b = r52;
        k r6 = new k(700);
        k r7 = new k(800);
        k r8 = new k(900);
        f6245c = r32;
        f6246d = r42;
        f6247e = r52;
        f6248f = r6;
        f6249l = r7;
        f6250m = AbstractC1546l.e0(new k[]{r02, r12, r22, r32, r42, r52, r6, r7, r8});
    }

    public k(int r22) {
        this.f6251a = r22;
        if (1 > r22) goto L8;
        if (r22 >= 1001) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(f5.f.q(r22, "Font weight can be in range [1, 1000]. Current value: ").toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r22) {
        return kotlin.jvm.internal.l.h(this.f6251a, ((k) r22).f6251a);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof k) == true) goto L8;
        return false;
    L8:
        int r43 = ((k) r42).f6251a;
        if (this.f6251a == r43) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f6251a;
    }

    public final String toString() {
        return r.t(new StringBuilder("FontWeight(weight="), this.f6251a, ')');
    }
}
