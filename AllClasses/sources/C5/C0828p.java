package c5;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: c5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0828p implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public static final C0820h f10024d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final long f10025e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static final long f10026f = 0;

    /* renamed from: l, reason: collision with root package name */
    public static final long f10027l = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C0820h f10028a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10029b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f10030c;

    static {
        f10024d = new C0820h(3);
        long r02 = TimeUnit.DAYS.toNanos(36500);
        f10025e = r02;
        f10026f = -r02;
        f10027l = TimeUnit.SECONDS.toNanos(1);
    }

    public C0828p(long r8) {
        C0820h r02 = f10024d;
        long r12 = System.nanoTime();
        this.f10028a = r02;
        long r82 = Math.min(f10025e, Math.max(f10026f, r8));
        this.f10029b = r12 + r82;
        if (r82 > 0) goto L5;
        boolean r83 = true;
    L6:
        this.f10030c = r83;
        return;
    L5:
        r83 = false;
        goto L6
    }

    public final boolean a() {
        if (this.f10030c == true) goto L9;
        long r22 = this.f10029b;
        this.f10028a.getClass();
        if ((r22 - System.nanoTime()) > 0) goto L7;
        this.f10030c = true;
        goto L9
    L7:
        return false;
    L9:
        return true;
    }

    public final long b(TimeUnit r7) {
        this.f10028a.getClass();
        long r02 = System.nanoTime();
        if (this.f10030c == true) goto L8;
        if ((this.f10029b - r02) > 0) goto L8;
        this.f10030c = true;
    L8:
        return r7.convert(this.f10029b - r02, TimeUnit.NANOSECONDS);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r52) {
        C0828p r53 = (C0828p) r52;
        C0820h r02 = r53.f10028a;
        C0820h r12 = this.f10028a;
        if (r12 != r02) goto L12;
        long r03 = this.f10029b - r53.f10029b;
        if (r03 >= 0) goto L7;
        return -1;
    L7:
        if (r03 <= 0) goto L9;
        return 1;
    L9:
        return 0;
    L12:
        throw new AssertionError("Tickers (" + r12 + " and " + r53.f10028a + ") don't match. Custom Ticker should only be used in tests!");
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0828p) == true) goto L8;
        return false;
    L8:
        C0828p r82 = (C0828p) r8;
        C0820h r12 = this.f10028a;
        if (r12 != null) goto L14;
        if (r82.f10028a == null) goto L17;
    L15:
        return false;
    L17:
        if (this.f10029b == r82.f10029b) goto L19;
        return false;
    L19:
        return true;
    L14:
        if (r12 == r82.f10028a) goto L17;
        goto L15
    }

    public final int hashCode() {
        return Arrays.asList(new Object[]{this.f10028a, Long.valueOf(this.f10029b)}).hashCode();
    }

    public final String toString() {
        long r02 = b(TimeUnit.NANOSECONDS);
        long r22 = Math.abs(r02);
        long r42 = f10027l;
        long r23 = r22 / r42;
        long r6 = Math.abs(r02) % r42;
        StringBuilder r43 = new StringBuilder();
        if (r02 >= 0) goto L5;
        r43.append('-');
    L5:
        r43.append(r23);
        if (r6 <= 0) goto L8;
        r43.append(String.format(Locale.US, ".%09d", new Object[]{Long.valueOf(r6)}));
    L8:
        r43.append("s from now");
        C0820h r03 = f10024d;
        C0820h r12 = this.f10028a;
        if (r12 == r03) goto L12;
        r43.append(" (ticker=" + r12 + ")");
    L12:
        return r43.toString();
    }
}
