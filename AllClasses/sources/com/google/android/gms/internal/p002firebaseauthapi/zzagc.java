package com.google.android.gms.internal.p002firebaseauthapi;

import A2.a;
import G2.d;
import I2.c;
import S0.r;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Base64;
import com.google.android.gms.internal.p001authapiphone.zzab;
import f5.f;
import g1.AbstractC1126h;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
final class zzagc {
    private static final a zza = null;
    private final Context zzb;
    private final ScheduledExecutorService zzc;
    private final HashMap<String, zzagj> zzd;

    static {
        zza = new a("FirebaseAuth", new String[]{"SmsRetrieverHelper"});
    }

    public zzagc(Context r22, ScheduledExecutorService r32) {
        this.zzd = new HashMap();
        this.zzb = r22;
        this.zzc = r32;
    }

    public static /* bridge */ /* synthetic */ a zza() {
        return zza;
    }

    public static /* synthetic */ void zzc(zzagc r02, String r12) {
        r02.zzd(r12);
    }

    public static /* synthetic */ void zzd(zzagc r02, String r12) {
        r02.zze(r12);
    }

    private final void zze(String r22) {
        zzagj r02 = this.zzd.get(r22);
        if (r02 != null) goto L6;
        return;
    L6:
        if (r02.zzi == true) goto L8;
        zzd(r22);
    L8:
        zzb(r22);
    }

    public final String zzb() {
        String r12 = this.zzb.getPackageName();     // Catch: PackageManager.NameNotFoundException -> L12
        if (Build.VERSION.SDK_INT >= 28) goto L6;
        Signature[] r22 = c.a(this.zzb).B(64, r12).signatures;     // Catch: PackageManager.NameNotFoundException -> L12
    L7:
        String r13 = zza(r12, r22[0].toCharsString());     // Catch: PackageManager.NameNotFoundException -> L12
        if (r13 == null) goto L10;
        return r13;
    L10:
        zza.c("Hash generation failed.", new Object[0]);     // Catch: PackageManager.NameNotFoundException -> L12
        return null;
    L6:
        r22 = d.D(d.d(c.a(this.zzb).B(134217728, r12)));     // Catch: PackageManager.NameNotFoundException -> L12
    L12:
        zza.c("Unable to find package to obtain hash.", new Object[0]);
        return null;
    }

    public static /* bridge */ /* synthetic */ HashMap zza(zzagc r02) {
        return r02.zzd;
    }

    private final void zzd(String r42) {
        zzagj r43 = this.zzd.get(r42);
        if (r43 != null) goto L6;
        return;
    L6:
        if (r43.zzh == false) goto L8;
        return;
    L8:
        if (zzac.zzc(r43.zzd) == true) goto L17;
        zza.f("Timed out waiting for SMS.", new Object[0]);
        Iterator<zzael> r02 = r43.zzb.iterator();
    L11:
        if (r02.hasNext() == false) goto L13;
        r02.next().zza(r43.zzd);
        goto L11
    L13:
        r43.zzi = true;
        return;
    }

    public final boolean zzc(String r22) {
        if (this.zzd.get(r22) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzael zza(zzael r22, String r32) {
        return new zzagh(this, r22, r32);
    }

    public static String zza(String r12) {
        Matcher r13 = Pattern.compile("(?<!\\d)\\d{6}(?!\\d)").matcher(r12);
        if (r13.find() == true) goto L5;
        return null;
    L5:
        return r13.group();
    }

    private static String zza(String r42, String r52) {
        String r53 = r.r(r42, " ", r52);
        MessageDigest r12 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L5
        r12.update(r53.getBytes(StandardCharsets.UTF_8));     // Catch: NoSuchAlgorithmException -> L5
        String r54 = Base64.encodeToString(Arrays.copyOf(r12.digest(), 9), 3).substring(0, 11);     // Catch: NoSuchAlgorithmException -> L5
        zza.a("Package: " + r42 + " -- Hash: " + r54, new Object[0]);     // Catch: NoSuchAlgorithmException -> L5
        return r54;
    L5:
        e = move-exception;
        zza.c(f.r("NoSuchAlgorithm: ", e.getMessage()), new Object[0]);
        return null;
    }

    public static void zzb(zzagc r8, String r9) {
        zzagj r82 = r8.zzd.get(r9);
        if (r82 != null) goto L5;
        return;
    L5:
        if (zzac.zzc(r82.zzd) == false) goto L7;
        return;
    L7:
        if (zzac.zzc(r82.zze) == false) goto L9;
        return;
    L9:
        if (r82.zzb.isEmpty() == true) goto L21;
        Iterator<zzael> r92 = r82.zzb.iterator();
    L13:
        if (r92.hasNext() == false) goto L15;
        r92.next().zza(new i3.r(r82.zzd, r82.zze, null, null, true));
        goto L13
    L15:
        r82.zzh = true;
        return;
    }

    public final void zzb(zzael r8, String r9) {
        zzagj r92 = this.zzd.get(r9);
        if (r92 != null) goto L5;
        return;
    L5:
        r92.zzb.add(r8);
        if (r92.zzg == false) goto L9;
        r8.zzb(r92.zzd);
    L9:
        if (r92.zzh == false) goto L12;
        r8.zza(new i3.r(r92.zzd, r92.zze, null, null, true));
    L12:
        if (r92.zzi == false) goto L15;
        r8.zza(r92.zzd);
        return;
    }

    public static /* synthetic */ void zza(zzagc r02, String r12) {
        r02.zze(r12);
    }

    public final void zza(final String r42, zzael r52, long r6, boolean r8) {
        this.zzd.put(r42, new zzagj(r6, r8));
        zzb(r52, r42);
        zzagj r53 = this.zzd.get(r42);
        if (r53.zza > 0) goto L6;
        zza.f("Timeout of 0 specified; SmsRetriever will not start.", new Object[0]);
        return;
    L6:
        r53.zzf = this.zzc.schedule(new zzagf(this, r42), r53.zza, TimeUnit.SECONDS);
        if (r53.zzc == true) goto L10;
        zza.f("SMS auto-retrieval unavailable; SmsRetriever will not start.", new Object[0]);
        return;
    L10:
        zzagg r54 = new zzagg(this, r42);
        IntentFilter r43 = new IntentFilter();
        r43.addAction("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        AbstractC1126h.registerReceiver(this.zzb.getApplicationContext(), r54, r43, 2);
        new zzab(this.zzb).startSmsRetriever().addOnFailureListener(new zzage(this));
    }

    public final void zzb(String r42) {
        zzagj r02 = this.zzd.get(r42);
        if (r02 != null) goto L5;
        return;
    L5:
        ScheduledFuture<?> r12 = r02.zzf;
        if (r12 != null) goto L8;
    L10:
        r02.zzb.clear();
        this.zzd.remove(r42);
        return;
    L8:
        if (r12.isDone() == true) goto L10;
        r02.zzf.cancel(false);
        goto L10
    }
}
