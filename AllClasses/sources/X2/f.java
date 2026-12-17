package X2;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7296a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7297b;

    /* renamed from: c, reason: collision with root package name */
    public long f7298c;

    public /* synthetic */ f(int r12) {
        this.f7296a = r12;
    }

    public long a(TimeUnit r52) {
        if (this.f7297b == false) goto L5;
        long r02 = System.nanoTime() - this.f7298c;
    L7:
        return r52.convert(r02, TimeUnit.NANOSECONDS);
    L5:
        r02 = 0;
        goto L7
    }

    public void b() {
        v0.c.z("This stopwatch is already running.", !this.f7297b);
        this.f7297b = true;
        this.f7298c = System.nanoTime();
    }

    public String toString() {
        switch(this.f7296a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        if (this.f7297b == false) goto L9;
        long r32 = System.nanoTime() - this.f7298c;
    L10:
        TimeUnit r02 = TimeUnit.DAYS;
        TimeUnit r52 = TimeUnit.NANOSECONDS;
        if (r02.convert(r32, r52) > 0) goto L29;
        r02 = TimeUnit.HOURS;
        if (r02.convert(r32, r52) > 0) goto L29;
        r02 = TimeUnit.MINUTES;
        if (r02.convert(r32, r52) > 0) goto L29;
        r02 = TimeUnit.SECONDS;
        if (r02.convert(r32, r52) > 0) goto L29;
        r02 = TimeUnit.MILLISECONDS;
        if (r02.convert(r32, r52) > 0) goto L29;
        r02 = TimeUnit.MICROSECONDS;
        if (r02.convert(r32, r52) > 0) goto L29;
        r02 = r52;
    L29:
        double r12 = r32 / r52.convert(1, r02);
        StringBuilder r33 = new StringBuilder();
        int r42 = d.f7294a;
        r33.append(String.format(Locale.ROOT, "%.4g", new Object[]{Double.valueOf(r12)}));
        r33.append(" ");
        switch(e.f7295a[r02.ordinal()]) {
            case 1: goto L39;
            case 2: goto L38;
            case 3: goto L37;
            case 4: goto L36;
            case 5: goto L35;
            case 6: goto L34;
            case 7: goto L33;
            default: goto L32;
        };
    L33:
        String r03 = "d";
    L40:
        r33.append(r03);
        return r33.toString();
    L34:
        r03 = "h";
        goto L40
    L35:
        r03 = "min";
        goto L40
    L36:
        r03 = "s";
        goto L40
    L37:
        r03 = "ms";
        goto L40
    L38:
        r03 = "μs";
        goto L40
    L39:
        r03 = "ns";
        goto L40
    L32:
        throw new AssertionError();
    L9:
        r32 = 0;
        goto L10
    }

    public f(long r22, boolean r42) {
        this.f7296a = 1;
        this.f7297b = r42;
        this.f7298c = r22;
    }
}
