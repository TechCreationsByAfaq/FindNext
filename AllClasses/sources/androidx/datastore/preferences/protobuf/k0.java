package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f9259a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f9260b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final j0 f9261c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f9262d = false;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f9263e = false;

    /* renamed from: f, reason: collision with root package name */
    public static final long f9264f = 0;
    public static final boolean g = false;

    static {
        Unsafe r02 = i();
        f9259a = r02;
        f9260b = AbstractC0662c.f9223a;
        boolean r12 = h(Long.TYPE);
        boolean r22 = h(Integer.TYPE);
        j0 r32 = null;
        if (r02 != null) goto L6;
    L12:
        f9261c = r32;
        boolean r03 = false;
        if (r32 != null) goto L15;
        boolean r13 = false;
    L16:
        f9262d = r13;
        if (r32 != null) goto L19;
        boolean r14 = false;
    L20:
        f9263e = r14;
        f9264f = e(byte[].class);
        e(boolean[].class);
        f(boolean[].class);
        e(int[].class);
        f(int[].class);
        e(long[].class);
        f(long[].class);
        e(float[].class);
        f(float[].class);
        e(double[].class);
        f(double[].class);
        e(Object[].class);
        f(Object[].class);
        Field r15 = g();
        if (r15 == null) goto L26;
        if (r32 == null) goto L26;
        r32.i(r15);
    L26:
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) goto L28;
        r03 = true;
    L28:
        g = r03;
        return;
    L19:
        r14 = r32.q();
        goto L20
    L15:
        r13 = r32.r();
        goto L16
    L6:
        if (AbstractC0662c.a() == false) goto L11;
        if (r12 == false) goto L9;
        r32 = new h0(r02, 1);
        goto L12
    L9:
        if (r22 == false) goto L12;
        r32 = new h0(r02, 0);
        goto L12
    L11:
        r32 = new i0(r02);
        goto L12
    }

    public static void a(Throwable r42) {
        Logger.getLogger(k0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + r42);
    }

    public static boolean b(long r32, Object r52) {
        j0 r22 = f9261c;
        if (((byte) ((r22.f((-4) & r32, r52) >>> ((int) (((~r32) & 3) << 3))) & 255)) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean c(long r32, Object r52) {
        j0 r22 = f9261c;
        if (((byte) ((r22.f((-4) & r32, r52) >>> ((int) ((r32 & 3) << 3))) & 255)) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static Object d(Class r12) {
        return f9259a.allocateInstance(r12);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public static int e(Class r12) {
        if (f9263e == true) goto L7;
        return -1;
    L7:
        return f9261c.a(r12);
    }

    public static void f(Class r12) {
        if (f9263e == false) goto L6;
        f9261c.b(r12);
        return;
    }

    public static Field g() {
        if (AbstractC0662c.a() == false) goto L21;
        Field r02 = Buffer.class.getDeclaredField("effectiveDirectAddress");     // Catch: Throwable -> L7
    L8:
        if (r02 == null) goto L21;
        return r02;
    L7:
        r02 = null;
    L21:
        Field r03 = Buffer.class.getDeclaredField("address");     // Catch: Throwable -> L13
    L14:
        if (r03 != null) goto L16;
        return null;
    L16:
        if (r03.getType() == Long.TYPE) goto L18;
        return null;
    L18:
        return r03;
    L13:
        r03 = null;
        goto L14
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean h(Class r11) {
        if (AbstractC0662c.a() == true) goto L8;
        return false;
    L8:
        Class r52 = f9260b;     // Catch: Throwable -> L7
        Class r8 = Boolean.TYPE;     // Catch: Throwable -> L7
        r52.getMethod("peekLong", new Class[]{r11, r8});     // Catch: Throwable -> L7
        r52.getMethod("pokeLong", new Class[]{r11, Long.TYPE, r8});     // Catch: Throwable -> L7
        Class r9 = Integer.TYPE;     // Catch: Throwable -> L7
        r52.getMethod("pokeInt", new Class[]{r11, r9, r8});     // Catch: Throwable -> L7
        r52.getMethod("peekInt", new Class[]{r11, r8});     // Catch: Throwable -> L7
        r52.getMethod("pokeByte", new Class[]{r11, Byte.TYPE});     // Catch: Throwable -> L7
        r52.getMethod("peekByte", new Class[]{r11});     // Catch: Throwable -> L7
        r52.getMethod("pokeByteArray", new Class[]{r11, byte[].class, r9, r9});     // Catch: Throwable -> L7
        r52.getMethod("peekByteArray", new Class[]{r11, byte[].class, r9, r9});     // Catch: Throwable -> L7
        return true;
    L7:
        return false;
    }

    public static Unsafe i() {
        return (Unsafe) AccessController.doPrivileged(new g0());
    L4:
        return null;
    }

    public static void j(byte[] r22, long r32, byte r52) {
        long r02 = f9264f + r32;
        f9261c.k(r22, r02, r52);
    }

    public static void k(Object r42, long r52, byte r7) {
        long r02 = (-4) & r52;
        int r22 = f9261c.f(r02, r42);
        int r53 = ((~((int) r52)) & 3) << 3;
        int r23 = r22 & (~(255 << r53));
        m(r42, ((255 & r7) << r53) | r23, r02);
    }

    public static void l(Object r42, long r52, byte r7) {
        long r02 = (-4) & r52;
        int r53 = (((int) r52) & 3) << 3;
        int r22 = f9261c.f(r02, r42) & (~(255 << r53));
        m(r42, ((255 & r7) << r53) | r22, r02);
    }

    public static void m(Object r12, int r22, long r32) {
        f9261c.n(r12, r22, r32);
    }

    public static void n(Object r6, long r7, long r9) {
        f9261c.o(r6, r7, r9);
    }

    public static void o(Object r12, long r22, Object r42) {
        f9261c.p(r12, r22, r42);
    }
}
