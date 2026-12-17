package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class K0 {

    /* renamed from: a, reason: collision with root package name */
    public final Unsafe f10726a;

    public K0(Unsafe r12) {
        this.f10726a = r12;
    }

    public final int a(Class r22) {
        return this.f10726a.arrayBaseOffset(r22);
    }

    public final int b(Class r22) {
        return this.f10726a.arrayIndexScale(r22);
    }

    public abstract void c(long r12, byte[] r32, long r42, long r6);

    public abstract boolean d(long r12, Object r32);

    public abstract byte e(long r12);

    public abstract byte f(long r12, Object r32);

    public abstract double g(long r12, Object r32);

    public abstract float h(long r12, Object r32);

    public final int i(long r22, Object r42) {
        return this.f10726a.getInt(r42, r22);
    }

    public final long j(long r22, Object r42) {
        return this.f10726a.getLong(r42, r22);
    }

    public final Object k(long r22, Object r42) {
        return this.f10726a.getObject(r42, r22);
    }

    public final long l(Field r32) {
        return this.f10726a.objectFieldOffset(r32);
    }

    public abstract void m(Object r12, long r22, boolean r42);

    public abstract void n(Object r12, long r22, byte r42);

    public abstract void o(Object r12, long r22, double r42);

    public abstract void p(Object r12, long r22, float r42);

    public final void q(Object r22, int r32, long r42) {
        this.f10726a.putInt(r22, r42, r32);
    }

    public final void r(Object r7, long r8, long r10) {
        this.f10726a.putLong(r7, r8, r10);
    }

    public final void s(Object r22, long r32, Object r52) {
        this.f10726a.putObject(r22, r32, r52);
    }

    public boolean t() {
        Unsafe r52 = this.f10726a;
        if (r52 != null) goto L10;
        return false;
    L10:
        Class<?> r53 = r52.getClass();     // Catch: Throwable -> L7
        r53.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L7
        r53.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L7
        r53.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L7
        Class<?> r7 = Long.TYPE;     // Catch: Throwable -> L7
        r53.getMethod("getInt", new Class[]{Object.class, r7});     // Catch: Throwable -> L7
        r53.getMethod("putInt", new Class[]{Object.class, r7, Integer.TYPE});     // Catch: Throwable -> L7
        r53.getMethod("getLong", new Class[]{Object.class, r7});     // Catch: Throwable -> L7
        r53.getMethod("putLong", new Class[]{Object.class, r7, r7});     // Catch: Throwable -> L7
        r53.getMethod("getObject", new Class[]{Object.class, r7});     // Catch: Throwable -> L7
        r53.getMethod("putObject", new Class[]{Object.class, r7, Object.class});     // Catch: Throwable -> L7
        return true;
    L7:
        th = move-exception;
        L0.a(th);
        return false;
    }

    public abstract boolean u();
}
