package e5;

import c5.AbstractC0811E;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class e2 implements InterfaceC1094y, a2, c5.V, c5.Y {

    /* renamed from: b, reason: collision with root package name */
    public static final e2 f11660b = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11661a;

    static {
        f11660b = new e2(0);
    }

    public /* synthetic */ e2(int r12) {
        this.f11661a = r12;
    }

    public static V g() {
        V r02 = new V();
        r02.f11525a = new Random();
        long r12 = TimeUnit.SECONDS.toNanos(1);
        r02.f11526b = TimeUnit.MINUTES.toNanos(2);
        r02.f11527c = 1.6d;
        r02.f11528d = 0.2d;
        r02.f11529e = r12;
        return r02;
    }

    @Override // c5.Y
    /* renamed from: a */
    public byte[] mo4a(Object r22) {
        switch(this.f11661a) {
            case 11: goto L7;
            default: goto L4;
        };
    L4:
        Integer r23 = (Integer) r22;
        throw new UnsupportedOperationException();
    L7:
        return (byte[]) r22;
    }

    @Override // e5.InterfaceC1094y
    public int b(AbstractC1032d r22, int r32, Object r42, int r52) {
        switch(this.f11661a) {
            case 2: goto L12;
            case 3: goto L10;
            case 4: goto L8;
            case 5: goto L6;
            default: goto L4;
        };
    L4:
        r22.f((OutputStream) r42, r32);
        return 0;
    L6:
        ByteBuffer r43 = (ByteBuffer) r42;
        int r53 = r43.limit();
        r43.limit(r43.position() + r32);
        r22.h(r43);
        r43.limit(r53);
        return 0;
    L8:
        r22.k((byte[]) r42, r52, r32);
        return r52 + r32;
    L10:
        Void r44 = (Void) r42;
        r22.p(r32);
        return 0;
    L12:
        Void r45 = (Void) r42;
        return r22.m();
    }

    @Override // e5.a2
    public Object c() {
        switch(this.f11661a) {
            case 8: goto L17;
            default: goto L4;
        };
    L4:
        ScheduledExecutorService r22 = Executors.newScheduledThreadPool(1, AbstractC1033d0.e("grpc-timer-%d"));
        r22.getClass().getMethod("setRemoveOnCancelPolicy", new Class[]{Boolean.TYPE}).invoke(r22, new Object[]{Boolean.TRUE});     // Catch: Exception -> L7 RuntimeException -> L9 NoSuchMethodException -> L18
    L9:
        e = move-exception;
        throw e;
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    L15:
        return Executors.unconfigurableScheduledExecutorService(r22);
    L17:
        return Executors.newCachedThreadPool(AbstractC1033d0.e("grpc-default-executor-%d"));
    }

    @Override // c5.Y
    public Object d(byte[] r42) {
        switch(this.f11661a) {
            case 11: goto L10;
            default: goto L5;
        };
    L10:
        return r42;
    L5:
        if (r42.length < 3) goto L9;
        return Integer.valueOf((r42[2] - 48) + (((r42[1] - 48) * 10) + ((r42[0] - 48) * 100)));
    L9:
        throw new NumberFormatException("Malformed status code ".concat(new String(r42, AbstractC0811E.f9880a)));
    }

    public long e() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    @Override // e5.a2
    public void f(Object r22) {
        switch(this.f11661a) {
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        ((ScheduledExecutorService) r22).shutdown();
        return;
    L6:
        ((ExecutorService) ((Executor) r22)).shutdown();
    }

    @Override // c5.V
    public Object h(String r52) {
        if (r52.length() <= 0) goto L5;
        boolean r02 = true;
    L6:
        v0.c.p("empty timeout", r02);
        if (r52.length() > 9) goto L9;
        boolean r03 = true;
    L10:
        v0.c.p("bad timeout format", r03);
        long r04 = Long.parseLong(r52.substring(0, r52.length() - 1));
        char r53 = r52.charAt(r52.length() - 1);
        if (r53 == 'H') goto L30;
        if (r53 == 'M') goto L35;
        if (r53 == 'S') goto L34;
        if (r53 == 'u') goto L33;
        if (r53 == 'm') goto L32;
        if (r53 != 'n') goto L24;
        return Long.valueOf(r04);
    L24:
        throw new IllegalArgumentException("Invalid timeout unit: " + r53);
    L32:
        return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(r04));
    L33:
        return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(r04));
    L34:
        return Long.valueOf(TimeUnit.SECONDS.toNanos(r04));
    L35:
        return Long.valueOf(TimeUnit.MINUTES.toNanos(r04));
    L30:
        return Long.valueOf(TimeUnit.HOURS.toNanos(r04));
    L9:
        r03 = false;
        goto L10
    L5:
        r02 = false;
        goto L6
    }

    public String toString() {
        switch(this.f11661a) {
            case 8: goto L6;
            default: goto L5;
        };
    L6:
        return "grpc-default-executor";
    L5:
        return super.toString();
    }

    @Override // c5.V
    public String a(Object r6) {
        Long r62 = (Long) r6;
        TimeUnit r02 = TimeUnit.NANOSECONDS;
        if (r62.longValue() < 0) goto L22;
        if (r62.longValue() >= 100000000) goto L8;
        return r62 + "n";
    L8:
        if (r62.longValue() >= 100000000000L) goto L11;
        return r02.toMicros(r62.longValue()) + "u";
    L11:
        if (r62.longValue() >= 100000000000000L) goto L14;
        return r02.toMillis(r62.longValue()) + "m";
    L14:
        if (r62.longValue() >= 100000000000000000L) goto L17;
        return r02.toSeconds(r62.longValue()) + "S";
    L17:
        if (r62.longValue() >= 6000000000000000000L) goto L20;
        return r02.toMinutes(r62.longValue()) + "M";
    L20:
        return r02.toHours(r62.longValue()) + "H";
    L22:
        throw new IllegalArgumentException("Timeout too small");
    }
}
