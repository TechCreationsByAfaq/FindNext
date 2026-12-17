package com.google.android.gms.internal.p002firebaseauthapi;

import S0.r;
import c3.C0794f;
import f5.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r.C1596e;

/* loaded from: classes.dex */
public final class zzagl {
    private static final Map<String, zzagk> zza = null;
    private static final Map<String, List<WeakReference<zzagn>>> zzb = null;

    static {
        zza = new C1596e(0);
        zzb = new C1596e(0);
    }

    private static String zza(String r22, int r32, boolean r42) {
        if (r42 == false) goto L7;
        return "http://[" + r22 + "]:" + r32 + "/";
    L7:
        return "http://" + r22 + ":" + r32 + "/";
    }

    public static String zzb(String r32) {
        Map<String, zzagk> r02 = zza;
        monitor-enter(r02);
        zzagk r33 = r02.get(r32);     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        if (r33 == null) goto L8;
        String r34 = f.r("", zza(r33.zzb(), r33.zza(), r33.zzb().contains(":")));
    L10:
        return r.q(r34, "www.googleapis.com/identitytoolkit/v3/relyingparty");
    L8:
        r34 = "https://";
    L11:
        th = move-exception;
        throw th;
    }

    public static String zzc(String r32) {
        Map<String, zzagk> r02 = zza;
        monitor-enter(r02);
        zzagk r33 = r02.get(r32);     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        if (r33 == null) goto L8;
        String r34 = f.r("", zza(r33.zzb(), r33.zza(), r33.zzb().contains(":")));
    L10:
        return r.q(r34, "identitytoolkit.googleapis.com/v2");
    L8:
        r34 = "https://";
    L11:
        th = move-exception;
        throw th;
    }

    public static String zzd(String r32) {
        Map<String, zzagk> r02 = zza;
        monitor-enter(r02);
        zzagk r33 = r02.get(r32);     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        if (r33 == null) goto L8;
        String r34 = f.r("", zza(r33.zzb(), r33.zza(), r33.zzb().contains(":")));
    L10:
        return r.q(r34, "securetoken.googleapis.com/v1");
    L8:
        r34 = "https://";
    L11:
        th = move-exception;
        throw th;
    }

    public static String zza(String r32) {
        Map<String, zzagk> r02 = zza;
        monitor-enter(r02);
        zzagk r33 = r02.get(r32);     // Catch: Throwable -> L11
        monitor-exit(r02);     // Catch: Throwable -> L11
        if (r33 == null) goto L10;
        return r.q(zza(r33.zzb(), r33.zza(), r33.zzb().contains(":")), "emulator/auth/handler");
    L10:
        throw new IllegalStateException("Tried to get the emulator widget endpoint, but no emulator endpoint overrides found.");
    L11:
        th = move-exception;
        throw th;
    }

    public static void zza(String r32, zzagn r42) {
        Map<String, List<WeakReference<zzagn>>> r02 = zzb;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r02.containsKey(r32) == false) goto L9;
        r02.get(r32).add(new WeakReference(r42));     // Catch: Throwable -> L7
    L10:
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L9:
        ArrayList r12 = new ArrayList();     // Catch: Throwable -> L7
        r12.add(new WeakReference(r42));     // Catch: Throwable -> L7
        r02.put(r32, r12);     // Catch: Throwable -> L7
        goto L10
    }

    public static boolean zza(C0794f r12) {
        Map<String, zzagk> r02 = zza;
        r12.a();
        return r02.containsKey(r12.f9839c.f9850a);
    }

    public static void zza(C0794f r22, String r32, int r42) {
        r22.a();
        String r23 = r22.f9839c.f9850a;
        Map<String, zzagk> r02 = zza;
        monitor-enter(r02);
        r02.put(r23, new zzagk(r32, r42));     // Catch: Throwable -> L24
        monitor-exit(r02);     // Catch: Throwable -> L24
        Map<String, List<WeakReference<zzagn>>> r33 = zzb;
        monitor-enter(r33);
    L16:
        th = move-exception;
        throw th;
    L9:
        if (r33.containsKey(r23) == false) goto L20;
        Iterator<WeakReference<zzagn>> r43 = r33.get(r23).iterator();     // Catch: Throwable -> L16
        boolean r03 = false;
    L12:
        if (r43.hasNext() == false) goto L18;
        zzagn r12 = r43.next().get();     // Catch: Throwable -> L16
        if (r12 == null) goto L12;
        r12.zza();     // Catch: Throwable -> L16
        r03 = true;
        goto L12
    L18:
        if (r03 == true) goto L20;
        zza.remove(r23);     // Catch: Throwable -> L16
    L20:
        monitor-exit(r33);     // Catch: Throwable -> L16
        return;
    L24:
        th = move-exception;
        throw th;
    }
}
