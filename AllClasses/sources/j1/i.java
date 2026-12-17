package j1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import i1.C1189f;
import i1.C1190g;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import o1.C1494f;
import r.C1590H;

/* loaded from: classes.dex */
public final class i extends D5.b {

    /* renamed from: i, reason: collision with root package name */
    public static final Class f12681i = null;
    public static final Constructor j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final Method f12682k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final Method f12683l = null;

    static {
        Class<?> r22 = Class.forName("android.graphics.FontFamily");     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Constructor<?> r32 = r22.getConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Class<?> r6 = Integer.TYPE;     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r42 = r22.getMethod("addFontWeightStyle", new Class[]{ByteBuffer.class, r6, List.class, r6, Boolean.TYPE});     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r02 = Typeface.class.getMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(r22, 1).getClass()});     // Catch: NoSuchMethodException -> L5 Throwable -> L7
    L9:
        j = r32;
        f12681i = r22;
        f12682k = r42;
        f12683l = r02;
        return;
    L7:
        e = move-exception;
        Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
        r22 = null;
        r02 = null;
        r32 = null;
        r42 = null;
        goto L9
    }

    public static boolean V(Object r32, ByteBuffer r42, int r52, int r6, boolean r7) {
        return ((Boolean) f12682k.invoke(r32, new Object[]{r42, Integer.valueOf(r52), null, Integer.valueOf(r6), Boolean.valueOf(r7)})).booleanValue();
    L5:
        return false;
    }

    public static Typeface W(Object r42) {
        Object r32 = Array.newInstance(f12681i, 1);     // Catch: Throwable -> L5
        Array.set(r32, 0, r42);     // Catch: Throwable -> L5
        return (Typeface) f12683l.invoke(null, new Object[]{r32});
    L5:
        return null;
    }

    @Override // D5.b
    public final Typeface l(Context r17, C1189f r18, Resources r19, int r20) {
        Object r22 = j.newInstance(new Object[0]);     // Catch: Throwable -> L5
    L6:
        if (r22 != null) goto L8;
        return null;
    L8:
        C1190g[] r32 = r18.f12502a;
        int r42 = r32.length;
        int r52 = 0;
    L9:
        if (r52 >= r42) goto L42;
        C1190g r6 = r32[r52];
        int r02 = r6.f12508f;
        File r7 = I2.b.F(r17);
        if (r7 != null) goto L51;
    L13:
        MappedByteBuffer r03 = null;
    L32:
        if (r03 == null) goto L33;
        if (V(r22, r03, r6.f12507e, r6.f12504b, r6.f12505c) == false) goto L36;
        r52 = r52 + 1;
        goto L9
    L36:
        return null;
    L33:
        return null;
    L51:
        if (I2.b.t(r7, r19, r02) == true) goto L45;
        r7.delete();
        goto L13
    L45:
        FileInputStream r9 = new FileInputStream(r7);     // Catch: IOException -> L30 Throwable -> L38
        FileChannel r10 = r9.getChannel();     // Catch: Throwable -> L22
        r03 = r10.map(FileChannel.MapMode.READ_ONLY, 0, r10.size());     // Catch: Throwable -> L22
        r9.close();     // Catch: IOException -> L30 Throwable -> L38
    L31:
        r7.delete();
    L22:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L26
    L29:
        throw th;     // Catch: IOException -> L30 Throwable -> L38
    L26:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L30 Throwable -> L38
    L30:
        r03 = null;
    L38:
        th = move-exception;
        r7.delete();
        throw th;
    L42:
        return W(r22);
    L5:
        r22 = null;
        goto L6
    }

    @Override // D5.b
    public final Typeface m(Context r10, C1494f[] r11, int r12) {
        int r13 = 0;
        Object r22 = j.newInstance(new Object[0]);     // Catch: Throwable -> L5
    L6:
        if (r22 != null) goto L8;
        return null;
    L8:
        C1590H r32 = new C1590H(0);
        int r42 = r11.length;
    L9:
        if (r13 >= r42) goto L19;
        C1494f r52 = r11[r13];
        Uri r6 = r52.f14097a;
        ByteBuffer r7 = (ByteBuffer) r32.get(r6);
        if (r7 != null) goto L13;
        r7 = I2.b.M(r10, r6);
        r32.put(r6, r7);
    L13:
        if (r7 == null) goto L14;
        if (V(r22, r7, r52.f14098b, r52.f14099c, r52.f14100d) == false) goto L17;
        r13 = r13 + 1;
        goto L9
    L17:
        return null;
    L14:
        return null;
    L19:
        Typeface r102 = W(r22);
        if (r102 != null) goto L23;
        return null;
    L23:
        return Typeface.create(r102, r12);
    L5:
        r22 = null;
        goto L6
    }
}
