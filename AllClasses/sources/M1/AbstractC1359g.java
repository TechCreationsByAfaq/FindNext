package m1;

import T3.A;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.concurrent.Executor;
import q1.InterfaceC1569a;
import r.C1590H;

/* renamed from: m1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1359g {

    /* renamed from: a, reason: collision with root package name */
    public static Class f13398a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f13399b;

    public static void a(LocationManager r12, String r22, CancellationSignal r32, Executor r42, final InterfaceC1569a r52) {
        Objects.requireNonNull(r52);
        r12.getCurrentLocation(r22, r32, r42, new C1358f(r52));
    }

    public static boolean b(LocationManager r32, Handler r42, Executor r52, AbstractC1353a r6) {
        C1590H r43 = AbstractC1361i.f13406a;
        monitor-enter(r43);
        C1362j r02 = (C1362j) r43.get(r6);     // Catch: Throwable -> L7
        if (r02 != null) goto L10;
        r02 = new C1362j();     // Catch: Throwable -> L7
        A.o("invalid null callback", false);     // Catch: Throwable -> L7
    L10:
        if (r32.registerGnssStatusCallback(r52, r02) == false) goto L15;
        r43.put(r6, r02);     // Catch: Throwable -> L7
        monitor-exit(r43);     // Catch: Throwable -> L7
        return true;
    L15:
        monitor-exit(r43);     // Catch: Throwable -> L7
        return false;
    L7:
        th = move-exception;
        throw th;
    }

    public static boolean c(LocationManager r22, String r32, AbstractC1364l r42, Executor r52, InterfaceC1355c r6) {
        if (Build.VERSION.SDK_INT >= 30) goto L14;
    L12:
        return false;
    L14:
        if (f13398a != null) goto L8;
        f13398a = Class.forName("android.location.LocationRequest");     // Catch: Throwable -> L13
    L8:
        if (f13399b != null) goto L11;
        Method r43 = LocationManager.class.getDeclaredMethod("requestLocationUpdates", new Class[]{f13398a, Executor.class, LocationListener.class});     // Catch: Throwable -> L13
        f13399b = r43;     // Catch: Throwable -> L13
        r43.setAccessible(true);     // Catch: Throwable -> L13
    L11:
        throw null;
    }
}
