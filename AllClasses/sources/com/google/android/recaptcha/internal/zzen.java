package com.google.android.recaptcha.internal;

import G2.d;
import I.i;
import I2.b;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Iterator;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzen {
    private static zzqk zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final zzeo zzf;
    private final Context zzg;
    private final Integer zzh;
    private final String zzi;
    private final long zzj;
    private final int zzk;
    private final int zzl;

    public zzen(int r12, String r22, int r32, String r42, String r52, String r6, String r7, zzeo r8, zzcc r9, Context r10, Integer r11) {
        this.zzk = r12;
        this.zzb = r22;
        this.zzl = r32;
        this.zzc = r42;
        this.zzd = r52;
        this.zze = r6;
        this.zzf = r8;
        this.zzg = r10;
        this.zzh = r11;
        this.zzi = zzqb.zzc(zzqb.zzb(System.currentTimeMillis()));
        this.zzj = System.currentTimeMillis();
    }

    private final void zzc(int r12, zzqq r13) {
        String r02 = "";
        zzra r14 = zzrc.zzi();
        r14.zzy(this.zzk);
        r14.zzq(this.zzc);
        r14.zzt(this.zzd);
        r14.zzz(this.zzl);
        String r22 = this.zze;
        if (r22 == null) goto L5;
        r14.zzx(r22);
    L5:
        Integer r23 = this.zzh;
        if (r23 == null) goto L8;
        r14.zzv(r23.intValue());
    L8:
        if (r13 == null) goto L10;
        r14.zzs(r13);
    L10:
        r14.zzA(r12);
        r14.zzw(this.zzi);
        r14.zzr(System.currentTimeMillis() - this.zzj);
        int r122 = zzav.zza;
        Iterator r123 = ((zzaz) b.L(zzel.zza).getValue()).zza().iterator();
    L12:
        if (r123.hasNext() == false) goto L14;
        zzax r132 = (zzax) r123.next();
        r14.zzf(0);
        goto L12
    L14:
        int r124 = zzbk.zza;
        int r125 = this.zzk;
        long r32 = r14.zze() * 1000;
        int r126 = r125 - 2;
        if (r126 != 4) goto L17;
        zzbl r127 = zzbl.zzb;
    L30:
        zzbk.zza(r127.zza(), r32);
        zzbe r128 = (zzbe) b.L(zzem.zza).getValue();
        Context r129 = this.zzg;
        Set r133 = zzbe.zza(r129);
        zzqk r33 = zza;
        if (r33 != null) goto L51;
        zzqh r34 = zzqk.zzf();
        int r42 = Build.VERSION.SDK_INT;
        r34.zzf(r42);
        String r7 = "unknown";
        if (r42 < 33) goto L38;
        int r43 = i.a(r129.getPackageManager(), r129.getPackageName(), i.c()).metaData.getInt("com.google.android.gms.version", -1);     // Catch: PackageManager.NameNotFoundException -> L59
        if (r43 == (-1)) goto L36;
        String r44 = String.valueOf(r43);     // Catch: PackageManager.NameNotFoundException -> L59
    L42:
        r34.zzs(r44);
        r34.zzu("18.6.1");
        r34.zzr(Build.MODEL);
        r34.zzt(Build.MANUFACTURER);
        int r45 = Build.VERSION.SDK_INT;     // Catch: PackageManager.NameNotFoundException -> L58
        if (r45 < 33) goto L47;
        r7 = String.valueOf(d.c(i.b(r129.getPackageManager(), r129.getPackageName(), i.d())));     // Catch: PackageManager.NameNotFoundException -> L58
    L67:
        goto L50
    L47:
        if (r45 < 28) goto L49;
        r7 = String.valueOf(d.c(r129.getPackageManager().getPackageInfo(r129.getPackageName(), 0)));     // Catch: PackageManager.NameNotFoundException -> L58
        goto L67
    L49:
        r7 = String.valueOf(r129.getPackageManager().getPackageInfo(r129.getPackageName(), 0).versionCode);     // Catch: PackageManager.NameNotFoundException -> L58
    L50:
        r34.zzq(r7);
        r33 = (zzqk) r34.zzi();
        goto L51
    L38:
        int r46 = r129.getPackageManager().getApplicationInfo(r129.getPackageName(), 128).metaData.getInt("com.google.android.gms.version", -1);     // Catch: PackageManager.NameNotFoundException -> L59
        if (r46 == (-1)) goto L36;
        r44 = String.valueOf(r46);     // Catch: PackageManager.NameNotFoundException -> L59
    L36:
        r44 = "unknown";
    L51:
        zza = r33;
        zzqh r1210 = (zzqh) r33.zzr();
        r1210.zze(r133);
        zzqk r1211 = (zzqk) r1210.zzi();
        String r134 = Locale.getDefault().getISO3Language();     // Catch: MissingResourceException -> L54
    L61:
        r02 = Locale.getDefault().getISO3Country();     // Catch: MissingResourceException -> L60
    L56:
        String r24 = this.zzb;
        zzrm r35 = zzro.zzf();
        r35.zzr(r24);
        r35.zze(r1211);
        r35.zzq(r134);
        r35.zzf(r02);
        r14.zzu((zzro) r35.zzi());
        zztw r1212 = zztx.zzi();
        r1212.zze(r14);
        this.zzf.zza((zztx) r1212.zzi());
        return;
    L54:
        r134 = "";
        goto L61
    L17:
        if (r126 != 5) goto L19;
        r127 = zzbl.zzc;
        goto L30
    L19:
        if (r126 != 6) goto L21;
        r127 = zzbl.zzd;
        goto L30
    L21:
        if (r126 != 7) goto L23;
        r127 = zzbl.zze;
        goto L30
    L23:
        if (r126 == 14) goto L25;
        r127 = zzbl.zza;
        goto L30
    L25:
        r127 = zzbl.zzf;
        goto L30
    }

    public final void zza() {
        zzc(3, null);
    }

    public final void zzb(zzbd r32) {
        zzqo r02 = zzqq.zzg();
        r02.zzr(String.valueOf(r32.zzb().zza()));
        r02.zze(r32.zza().zza());
        r02.zzq(r32.zzc().getErrorCode().getErrorCode());
        String r33 = r32.zzd();
        if (r33 == null) goto L5;
        r02.zzf(r33);
    L5:
        zzc(4, (zzqq) r02.zzi());
    }
}
