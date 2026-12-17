package e5;

import c5.AbstractC0819g;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class r implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final long f11764a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1076s f11765b;

    public r(C1076s r12, long r22) {
        this.f11765b = r12;
        this.f11764a = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S.P0 r12 = new S.P0(1);
        C1076s r32 = this.f11765b;
        r32.j.h(r12);
        long r42 = this.f11764a;
        long r6 = Math.abs(r42);
        TimeUnit r8 = TimeUnit.SECONDS;
        long r62 = r6 / r8.toNanos(1);
        long r11 = Math.abs(r42) % r8.toNanos(1);
        StringBuilder r82 = new StringBuilder("deadline exceeded after ");
        if (r42 >= 0) goto L5;
        r82.append('-');
    L5:
        r82.append(r62);
        Locale r43 = Locale.US;
        r82.append(String.format(r43, ".%09d", new Object[]{Long.valueOf(r11)}));
        r82.append("s. ");
        if (((Long) r32.f11782i.a(AbstractC0819g.f9955a)) != null) goto L8;
        double r52 = 0.0d;
    L9:
        r82.append(String.format(r43, "Name resolution delay %.9f seconds. ", new Object[]{Double.valueOf(r52)}));
        r82.append(r12);
        r32.j.i(c5.j0.f9987h.a(r82.toString()));
        return;
    L8:
        r52 = r5.longValue() / C1076s.f11774r;
        goto L9
    }
}
