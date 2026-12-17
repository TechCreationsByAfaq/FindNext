package j1;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import i1.C1189f;
import i1.C1190g;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import o1.C1494f;

/* loaded from: classes.dex */
public class j extends h {

    /* renamed from: n, reason: collision with root package name */
    public final Class f12684n;

    /* renamed from: o, reason: collision with root package name */
    public final Constructor f12685o;

    /* renamed from: p, reason: collision with root package name */
    public final Method f12686p;

    /* renamed from: q, reason: collision with root package name */
    public final Method f12687q;

    /* renamed from: r, reason: collision with root package name */
    public final Method f12688r;

    /* renamed from: s, reason: collision with root package name */
    public final Method f12689s;

    /* renamed from: t, reason: collision with root package name */
    public final Method f12690t;

    public j() {
        Class<?> r12 = Class.forName("android.graphics.FontFamily");     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Constructor<?> r22 = r12.getConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r32 = d0(r12);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Class<?> r52 = Integer.TYPE;     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r42 = r12.getMethod("addFontFromBuffer", new Class[]{ByteBuffer.class, r52, FontVariationAxis[].class, r52, r52});     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r53 = r12.getMethod("freeze", new Class[0]);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r02 = r12.getMethod("abortCreation", new Class[0]);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r6 = e0(r12);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
    L9:
        this.f12684n = r12;
        this.f12685o = r22;
        this.f12686p = r32;
        this.f12687q = r42;
        this.f12688r = r53;
        this.f12689s = r02;
        this.f12690t = r6;
        return;
    L7:
        e = move-exception;
        Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
        r12 = null;
        r02 = null;
        r22 = null;
        r32 = null;
        r42 = null;
        r53 = null;
        r6 = null;
        goto L9
    }

    public static Method d0(Class r42) {
        Class<?> r12 = Integer.TYPE;
        return r42.getMethod("addFontFromAssetManager", new Class[]{AssetManager.class, String.class, r12, Boolean.TYPE, r12, r12, r12, FontVariationAxis[].class});
    }

    public final void X(Object r32) {
        this.f12689s.invoke(r32, new Object[0]);     // Catch: Throwable -> L4
        return;
    }

    public final boolean Y(Context r52, Object r6, String r7, int r8, int r9, int r10, FontVariationAxis[] r11) {
        return ((Boolean) this.f12686p.invoke(r6, new Object[]{r52.getAssets(), r7, 0, Boolean.FALSE, Integer.valueOf(r8), Integer.valueOf(r9), Integer.valueOf(r10), r11})).booleanValue();
    L5:
        return false;
    }

    public Typeface Z(Object r8) {
        Object r32 = Array.newInstance(this.f12684n, 1);     // Catch: Throwable -> L5
        Array.set(r32, 0, r8);     // Catch: Throwable -> L5
        return (Typeface) this.f12690t.invoke(null, new Object[]{r32, -1, -1});
    L5:
        return null;
    }

    public final boolean a0(Object r42) {
        return ((Boolean) this.f12688r.invoke(r42, new Object[0])).booleanValue();
    L5:
        return false;
    }

    public final boolean b0() {
        Method r02 = this.f12686p;
        if (r02 != null) goto L5;
        Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
    L5:
        if (r02 == null) goto L7;
        return true;
    L7:
        return false;
    }

    public final Object c0() {
        return this.f12685o.newInstance(new Object[0]);
    L4:
        return null;
    }

    public Method e0(Class r42) {
        Class r43 = Integer.TYPE;
        Method r44 = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(r42, 1).getClass(), r43, r43});
        r44.setAccessible(true);
        return r44;
    }

    @Override // j1.h, D5.b
    public final Typeface l(Context r11, C1189f r12, Resources r13, int r14) {
        if (b0() == false) goto L5;
        Object r132 = c0();
        if (r132 != null) goto L9;
        return null;
    L9:
        C1190g[] r122 = r12.f12502a;
        int r8 = r122.length;
        int r9 = 0;
    L10:
        if (r9 >= r8) goto L17;
        C1190g r02 = r122[r9];
        String r32 = r02.f12503a;
        FontVariationAxis[] r7 = FontVariationAxis.fromFontVariationSettings(r02.f12506d);
        if (Y(r11, r132, r32, r02.f12507e, r02.f12504b, r02.f12505c ? 1 : 0, r7) == false) goto L13;
        r9 = r9 + 1;
        goto L10
    L13:
        X(r132);
        return null;
    L17:
        if (a0(r132) == true) goto L20;
        return null;
    L20:
        return Z(r132);
    L5:
        return super.l(r11, r12, r13, r14);
    }

    @Override // j1.h, D5.b
    public final Typeface m(Context r13, C1494f[] r14, int r15) {
        if (r14.length >= 1) goto L6;
        return null;
    L6:
        if (b0() == true) goto L23;
        C1494f r142 = t(r14, r15);
        ParcelFileDescriptor r132 = r13.getContentResolver().openFileDescriptor(r142.f14097a, "r", null);     // Catch: IOException -> L22
        if (r132 != null) goto L61;
        if (r132 == null) goto L12;
        r132.close();     // Catch: IOException -> L22
    L12:
        return null;
    L61:
        Typeface r143 = new Typeface.Builder(r132.getFileDescriptor()).setWeight(r142.f14099c).setItalic(r142.f14100d).build();     // Catch: Throwable -> L16
        r132.close();     // Catch: IOException -> L22
        return r143;
    L16:
        th = move-exception;
        r132.close();     // Catch: Throwable -> L19
    L21:
        throw th;     // Catch: IOException -> L22
    L19:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L22
    L22:
        return null;
    L23:
        HashMap r12 = new HashMap();
        int r42 = r14.length;
        int r52 = 0;
    L24:
        if (r52 >= r42) goto L33;
        C1494f r6 = r14[r52];
        if (r6.f14101e != 0) goto L32;
        Uri r62 = r6.f14097a;
        if (r12.containsKey(r62) == true) goto L32;
        r12.put(r62, I2.b.M(r13, r62));
    L32:
        r52 = r52 + 1;
        goto L24
    L33:
        Map r133 = Collections.unmodifiableMap(r12);
        Object r16 = c0();
        if (r16 != null) goto L36;
        return null;
    L36:
        int r43 = r14.length;
        int r53 = 0;
        boolean r63 = false;
    L37:
        if (r53 >= r43) goto L50;
        C1494f r7 = r14[r53];
        ByteBuffer r8 = (ByteBuffer) r133.get(r7.f14097a);
        if (r8 == null) goto L49;
        boolean r64 = ((Boolean) this.f12687q.invoke(r16, new Object[]{r8, Integer.valueOf(r7.f14098b), null, Integer.valueOf(r7.f14099c), Integer.valueOf(r7.f14100d ? 1 : 0)})).booleanValue();     // Catch: Throwable -> L44
    L45:
        if (r64 == false) goto L46;
        r63 = true;
        goto L49
    L46:
        X(r16);
        return null;
    L44:
        r64 = false;
    L49:
        r53 = r53 + 1;
        r63 = r63;
        goto L37
    L50:
        if (r63 == true) goto L54;
        X(r16);
        return null;
    L54:
        if (a0(r16) == true) goto L56;
        return null;
    L56:
        Typeface r134 = Z(r16);
        if (r134 != null) goto L60;
        return null;
    L60:
        return Typeface.create(r134, r15);
    }

    @Override // D5.b
    public final Typeface o(Context r9, Resources r10, int r11, String r12, int r13) {
        if (b0() == false) goto L5;
        Object r102 = c0();
        if (r102 != null) goto L10;
        return null;
    L10:
        if (Y(r9, r102, r12, 0, -1, -1, null) == true) goto L14;
        X(r102);
        return null;
    L14:
        if (a0(r102) == true) goto L17;
        return null;
    L17:
        return Z(r102);
    L5:
        return super.o(r9, r10, r11, r12, r13);
    }
}
