package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class i0 extends j0 {
    @Override // androidx.datastore.preferences.protobuf.j0
    public final boolean c(long r22, Object r42) {
        return this.f9258a.getBoolean(r42, r22);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final double d(long r22, Object r42) {
        return this.f9258a.getDouble(r42, r22);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final float e(long r22, Object r42) {
        return this.f9258a.getFloat(r42, r22);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void j(Object r22, long r32, boolean r52) {
        this.f9258a.putBoolean(r22, r32, r52);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void k(Object r22, long r32, byte r52) {
        this.f9258a.putByte(r22, r32, r52);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void l(Object r7, long r8, double r10) {
        this.f9258a.putDouble(r7, r8, r10);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final void m(Object r22, long r32, float r52) {
        this.f9258a.putFloat(r22, r32, r52);
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final boolean q() {
        if (super.q() == true) goto L10;
        return false;
    L10:
        Class<?> r42 = this.f9258a.getClass();     // Catch: Throwable -> L7
        Class<?> r7 = Long.TYPE;     // Catch: Throwable -> L7
        r42.getMethod("getByte", new Class[]{Object.class, r7});     // Catch: Throwable -> L7
        r42.getMethod("putByte", new Class[]{Object.class, r7, Byte.TYPE});     // Catch: Throwable -> L7
        r42.getMethod("getBoolean", new Class[]{Object.class, r7});     // Catch: Throwable -> L7
        r42.getMethod("putBoolean", new Class[]{Object.class, r7, Boolean.TYPE});     // Catch: Throwable -> L7
        r42.getMethod("getFloat", new Class[]{Object.class, r7});     // Catch: Throwable -> L7
        r42.getMethod("putFloat", new Class[]{Object.class, r7, Float.TYPE});     // Catch: Throwable -> L7
        r42.getMethod("getDouble", new Class[]{Object.class, r7});     // Catch: Throwable -> L7
        r42.getMethod("putDouble", new Class[]{Object.class, r7, Double.TYPE});     // Catch: Throwable -> L7
        return true;
    L7:
        th = move-exception;
        k0.a(th);
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.j0
    public final boolean r() {
        Unsafe r7 = this.f9258a;
        if (r7 != null) goto L18;
    L15:
        return false;
    L18:
        Class<?> r72 = r7.getClass();     // Catch: Throwable -> L13
        r72.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L13
        Class<?> r8 = Long.TYPE;     // Catch: Throwable -> L13
        r72.getMethod("getLong", new Class[]{Object.class, r8});     // Catch: Throwable -> L13
        if (k0.g() == null) goto L15;
        Class<?> r73 = this.f9258a.getClass();     // Catch: Throwable -> L10
        r73.getMethod("getByte", new Class[]{r8});     // Catch: Throwable -> L10
        r73.getMethod("putByte", new Class[]{r8, Byte.TYPE});     // Catch: Throwable -> L10
        r73.getMethod("getInt", new Class[]{r8});     // Catch: Throwable -> L10
        r73.getMethod("putInt", new Class[]{r8, Integer.TYPE});     // Catch: Throwable -> L10
        r73.getMethod("getLong", new Class[]{r8});     // Catch: Throwable -> L10
        r73.getMethod("putLong", new Class[]{r8, r8});     // Catch: Throwable -> L10
        r73.getMethod("copyMemory", new Class[]{r8, r8, r8});     // Catch: Throwable -> L10
        r73.getMethod("copyMemory", new Class[]{Object.class, r8, Object.class, r8, r8});     // Catch: Throwable -> L10
        return true;
    L10:
        th = move-exception;
        k0.a(th);
        return false;
    L13:
        th = move-exception;
        k0.a(th);
        goto L15
    }
}
