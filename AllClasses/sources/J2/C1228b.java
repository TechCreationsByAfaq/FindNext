package j2;

import b2.EnumC0731d;
import java.util.HashMap;
import m2.InterfaceC1365a;

/* renamed from: j2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1228b {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1365a f12692a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f12693b;

    public C1228b(InterfaceC1365a r12, HashMap r22) {
        this.f12692a = r12;
        this.f12693b = r22;
    }

    public final long a(EnumC0731d r9, long r10, int r12) {
        long r102 = r10 - this.f12692a.b();
        C1229c r92 = (C1229c) this.f12693b.get(r9);
        long r02 = r92.f12694a;
        int r122 = r12 - 1;
        if (r02 <= 1) goto L5;
        long r22 = r02;
    L7:
        return Math.min(Math.max((long) ((Math.pow(3.0d, r122) * r02) * Math.max(1.0d, Math.log(10000.0d) / Math.log(r22 * r122))), r102), r92.f12695b);
    L5:
        r22 = 2;
        goto L7
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1228b) == false) goto L14;
        C1228b r53 = (C1228b) r52;
        InterfaceC1365a r12 = r53.f12692a;
        if (this.f12692a.equals(r12) == false) goto L13;
        if (this.f12693b.equals(r53.f12693b) == false) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public final int hashCode() {
        return ((this.f12692a.hashCode() ^ 1000003) * 1000003) ^ this.f12693b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f12692a + ", values=" + this.f12693b + "}";
    }
}
