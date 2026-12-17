package j1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import i1.C1189f;
import i1.C1190g;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import o1.C1494f;

/* loaded from: classes.dex */
public class h extends D5.b {

    /* renamed from: i, reason: collision with root package name */
    public static Class f12677i = null;
    public static Constructor j = null;

    /* renamed from: k, reason: collision with root package name */
    public static Method f12678k = null;

    /* renamed from: l, reason: collision with root package name */
    public static Method f12679l = null;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f12680m = false;

    public static boolean V(Object r32, String r42, int r52, boolean r6) {
        W();
        return ((Boolean) f12678k.invoke(r32, new Object[]{r42, Integer.valueOf(r52), Boolean.valueOf(r6)})).booleanValue();
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public static void W() {
        if (f12680m == false) goto L5;
        return;
    L5:
        f12680m = true;
        Class<?> r22 = Class.forName("android.graphics.FontFamily");     // Catch: NoSuchMethodException -> L8 Throwable -> L10
        Constructor<?> r32 = r22.getConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L8 Throwable -> L10
        Method r42 = r22.getMethod("addFontWeightStyle", new Class[]{String.class, Integer.TYPE, Boolean.TYPE});     // Catch: NoSuchMethodException -> L8 Throwable -> L10
        Method r02 = Typeface.class.getMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(r22, 1).getClass()});     // Catch: NoSuchMethodException -> L8 Throwable -> L10
    L12:
        j = r32;
        f12677i = r22;
        f12678k = r42;
        f12679l = r02;
        return;
    L10:
        e = move-exception;
        Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
        r22 = null;
        r02 = null;
        r32 = null;
        r42 = null;
        goto L12
    }

    @Override // D5.b
    public Typeface l(Context r10, C1189f r11, Resources r12, int r13) {
        W();
        Object r14 = j.newInstance(new Object[0]);     // Catch: Throwable -> L32 InstantiationException -> L34 IllegalAccessException -> L36
        C1190g[] r112 = r11.f12502a;
        int r22 = r112.length;
        int r32 = 0;
    L6:
        if (r32 >= r22) goto L24;
        C1190g r52 = r112[r32];
        File r6 = I2.b.F(r10);
        if (r6 == null) goto L9;
        if (I2.b.t(r6, r12, r52.f12508f) == false) goto L12;
        if (V(r14, r6.getPath(), r52.f12504b, r52.f12505c) == false) goto L16;
        r6.delete();
        r32 = r32 + 1;
        goto L6
    L16:
        r6.delete();
        return null;
    L12:
        r6.delete();
        return null;
    L22:
        r6.delete();
        return null;
    L19:
        th = move-exception;
        r6.delete();
        throw th;
    L9:
        return null;
    L24:
        W();
        Object r102 = Array.newInstance(f12677i, 1);     // Catch: InvocationTargetException -> L27 Throwable -> L29
        Array.set(r102, 0, r14);     // Catch: InvocationTargetException -> L27 Throwable -> L29
        return (Typeface) f12679l.invoke(null, new Object[]{r102});
    L29:
        e = move-exception;
        throw new RuntimeException(e);
    L32:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // D5.b
    public Typeface m(Context r42, C1494f[] r52, int r6) {
        if (r52.length >= 1) goto L5;
        return null;
    L5:
        C1494f r53 = t(r52, r6);
        ParcelFileDescriptor r54 = r42.getContentResolver().openFileDescriptor(r53.f14097a, "r", null);     // Catch: IOException -> L42
        if (r54 != null) goto L46;
        if (r54 == null) goto L10;
        r54.close();     // Catch: IOException -> L42
    L10:
        return null;
    L46:
        String r62 = Os.readlink("/proc/self/fd/" + r54.getFd());     // Catch: ErrnoException -> L43 Throwable -> L24
        if (OsConstants.S_ISREG(Os.stat(r62).st_mode) == false) goto L16;
        File r02 = new File(r62);     // Catch: ErrnoException -> L43 Throwable -> L24
    L17:
        if (r02 != null) goto L19;
    L26:
        FileInputStream r63 = new FileInputStream(r54.getFileDescriptor());     // Catch: Throwable -> L24
        Typeface r43 = n(r42, r63);     // Catch: Throwable -> L31
        r63.close();     // Catch: Throwable -> L24
        r54.close();     // Catch: IOException -> L42
        return r43;
    L31:
        th = move-exception;
        r63.close();     // Catch: Throwable -> L34
    L36:
        throw th;     // Catch: Throwable -> L24
    L34:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L24
        goto L36
    L19:
        if (r02.canRead() == false) goto L26;
        Typeface r44 = Typeface.createFromFile(r02);     // Catch: Throwable -> L24
        r54.close();     // Catch: IOException -> L42
        return r44;
    L24:
        th = move-exception;
        r54.close();     // Catch: Throwable -> L39
    L41:
        throw th;     // Catch: IOException -> L42
    L39:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L42
    L16:
        r02 = null;
    L42:
        return null;
    }
}
