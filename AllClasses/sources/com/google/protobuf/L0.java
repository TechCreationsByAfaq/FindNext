package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class L0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f10727a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Class f10728b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final K0 f10729c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f10730d = false;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f10731e = false;

    /* renamed from: f, reason: collision with root package name */
    public static final long f10732f = 0;
    public static final long g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f10733h = false;

    static {
        Unsafe r02 = j();
        f10727a = r02;
        f10728b = AbstractC0895c.f10790a;
        boolean r12 = f(Long.TYPE);
        boolean r22 = f(Integer.TYPE);
        K0 r32 = null;
        if (r02 != null) goto L6;
    L12:
        f10729c = r32;
        boolean r03 = false;
        if (r32 != null) goto L15;
        boolean r13 = false;
    L16:
        f10730d = r13;
        if (r32 != null) goto L19;
        boolean r14 = false;
    L20:
        f10731e = r14;
        f10732f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field r15 = e();
        if (r15 == null) goto L25;
        if (r32 == null) goto L25;
        long r16 = r32.l(r15);
    L26:
        g = r16;
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) goto L29;
        r03 = true;
    L29:
        f10733h = r03;
        return;
    L25:
        r16 = -1;
        goto L26
    L19:
        r14 = r32.t();
        goto L20
    L15:
        r13 = r32.u();
        goto L16
    L6:
        if (AbstractC0895c.a() == false) goto L11;
        if (r12 == false) goto L9;
        r32 = new I0(r02, 1);
        goto L12
    L9:
        if (r22 == false) goto L12;
        r32 = new I0(r02, 0);
        goto L12
    L11:
        r32 = new J0(r02);
        goto L12
    }

    public static void a(Throwable r42) {
        Logger.getLogger(L0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + r42);
    }

    public static Object b(Class r12) {
        return f10727a.allocateInstance(r12);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public static int c(Class r12) {
        if (f10731e == true) goto L7;
        return -1;
    L7:
        return f10729c.a(r12);
    }

    public static void d(Class r12) {
        if (f10731e == false) goto L6;
        f10729c.b(r12);
        return;
    }

    public static Field e() {
        if (AbstractC0895c.a() == false) goto L21;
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
    public static boolean f(Class r11) {
        if (AbstractC0895c.a() == true) goto L8;
        return false;
    L8:
        Class r52 = f10728b;     // Catch: Throwable -> L7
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

    public static byte g(byte[] r22, long r32) {
        long r02 = f10732f + r32;
        return f10729c.f(r02, r22);
    }

    public static byte h(long r32, Object r52) {
        K0 r22 = f10729c;
        return (byte) ((r22.i((-4) & r32, r52) >>> ((int) (((~r32) & 3) << 3))) & 255);
    }

    public static byte i(long r32, Object r52) {
        K0 r22 = f10729c;
        return (byte) ((r22.i((-4) & r32, r52) >>> ((int) ((r32 & 3) << 3))) & 255);
    }

    public static Unsafe j() {
        return (Unsafe) AccessController.doPrivileged(new H0());
    L4:
        return null;
    }

    public static void k(Object r12, long r22, boolean r42) {
        f10729c.m(r12, r22, r42);
    }

    public static void l(byte[] r22, long r32, byte r52) {
        long r02 = f10732f + r32;
        f10729c.n(r22, r02, r52);
    }

    public static void m(Object r42, long r52, byte r7) {
        long r02 = (-4) & r52;
        int r22 = f10729c.i(r02, r42);
        int r53 = ((~((int) r52)) & 3) << 3;
        int r23 = r22 & (~(255 << r53));
        q(r42, ((255 & r7) << r53) | r23, r02);
    }

    public static void n(Object r42, long r52, byte r7) {
        long r02 = (-4) & r52;
        int r53 = (((int) r52) & 3) << 3;
        int r22 = f10729c.i(r02, r42) & (~(255 << r53));
        q(r42, ((255 & r7) << r53) | r22, r02);
    }

    public static void o(Object r6, long r7, double r9) {
        f10729c.o(r6, r7, r9);
    }

    public static void p(Object r12, long r22, float r42) {
        f10729c.p(r12, r22, r42);
    }

    public static void q(Object r12, int r22, long r32) {
        f10729c.q(r12, r22, r32);
    }

    public static void r(Object r6, long r7, long r9) {
        f10729c.r(r6, r7, r9);
    }

    public static void s(Object r12, long r22, Object r42) {
        f10729c.s(r12, r22, r42);
    }
}
