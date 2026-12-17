package e5;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class M1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f11342a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11343b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11344c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicInteger f11345d;

    public M1(float r32, float r42) {
        AtomicInteger r02 = new AtomicInteger();
        this.f11345d = r02;
        this.f11344c = (int) (r42 * 1000.0f);
        int r33 = (int) (r32 * 1000.0f);
        this.f11342a = r33;
        this.f11343b = r33 / 2;
        r02.set(r33);
    }

    public final boolean a() {
    L2:
        AtomicInteger r02 = this.f11345d;
        int r12 = r02.get();
        if (r12 == 0) goto L4;
        int r32 = r12 - 1000;
        if (r02.compareAndSet(r12, Math.max(r32, 0)) == false) goto L2;
        if (r32 <= this.f11343b) goto L14;
        return true;
    L14:
        return false;
    L4:
        return false;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof M1) == true) goto L8;
        return false;
    L8:
        M1 r53 = (M1) r52;
        int r12 = r53.f11342a;
        if (this.f11342a != r12) goto L14;
        if (this.f11344c != r53.f11344c) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f11342a), Integer.valueOf(this.f11344c)});
    }
}
