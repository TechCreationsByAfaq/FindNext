package o1;

import B3.C0093s;
import B3.G;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import r.C1590H;
import r.C1606o;

/* renamed from: o1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1493e {

    /* renamed from: a, reason: collision with root package name */
    public static final C1606o f14093a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f14094b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f14095c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C1590H f14096d = null;

    static {
        f14093a = new C1606o(16);
        ThreadPoolExecutor r02 = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new h());
        r02.allowCoreThreadTimeOut(true);
        f14094b = r02;
        f14095c = new Object();
        f14096d = new C1590H(0);
    }

    public static C1492d a(String r6, Context r7, G r8, int r9) {
        C1606o r02 = f14093a;
        Typeface r12 = (Typeface) r02.get(r6);
        if (r12 != null) goto L5;
        C0093s r82 = AbstractC1490b.a(r7, r8);     // Catch: PackageManager.NameNotFoundException -> L33
        int r13 = 1;
        C1494f[] r32 = (C1494f[]) r82.f658c;
        int r83 = r82.f657b;
        if (r83 == 0) goto L12;
        if (r83 == 1) goto L11;
    L10:
        r13 = -3;
    L24:
        if (r13 != 0) goto L26;
        Typeface r72 = j1.g.f12675a.m(r7, r32, r9);
        if (r72 == null) goto L32;
        r02.put(r6, r72);
        return new C1492d(r72);
    L32:
        return new C1492d(-3);
    L26:
        return new C1492d(r13);
    L11:
        r13 = -2;
        goto L24
    L12:
        if (r32 == null) goto L24;
        if (r32.length == 0) goto L24;
        int r84 = r32.length;
        r13 = 0;
        int r42 = 0;
    L17:
        if (r42 >= r84) goto L24;
        int r52 = r32[r42].f14101e;
        if (r52 != 0) goto L20;
        r42 = r42 + 1;
        goto L17
    L20:
        if (r52 < 0) goto L10;
        r13 = r52;
    L34:
        return new C1492d(-1);
    L5:
        return new C1492d(r12);
    }
}
