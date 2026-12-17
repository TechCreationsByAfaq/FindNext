package com.google.android.recaptcha.internal;

import B5.e;
import I2.b;
import K2.h;
import U5.a;
import U5.d;
import android.app.Application;
import g1.AbstractC1126h;
import java.util.UUID;
import kotlin.jvm.internal.l;
import o5.C1511k;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzcv {
    private final Application zza;
    private final a zzb;
    private zzdc zzc;
    private final String zzd;
    private final zzl zze;
    private zzbi zzf;

    public zzcv(Application r17) {
        this.zza = r17;
        this.zzb = new d();
        this.zzd = UUID.randomUUID().toString();
        this.zzf = new zzbi();
        this.zze = new zzl(null, 1, null);
        int r52 = zzav.zza;
        int r22 = 0;
        zzaw[] r02 = {new zzaw(915034652, new zzaz(null, 1, null)), new zzaw(915034802, new zzfu()), new zzaw(915034662, new zzbe()), new zzaw(915034909, new zzjd()), new zzaw(915034675, new zzbr("https://www.recaptcha.net/recaptcha/api3")), new zzaw(915034774, new zzex(null, 1, null)), new zzaw(915034792, new zzfk(true)), new zzaw(735120228, r17), new zzaw(915034663, new zzbf(r17)), new zzaw(915034791, new zzfj()), new zzaw(915034643, new zzbm(r17)), new zzaw(915034775, new zzfa()), new zzaw(915034787, new zzff())};
    L3:
        if (r22 >= 13) goto L8;
        zzaw r12 = r02[r22];
        if (zzav.zzc().containsKey(Integer.valueOf(r12.zza())) == true) goto L7;
        zzav.zzc().put(Integer.valueOf(r12.zza()), r12);
    L7:
        r22 = r22 + 1;
        goto L3
    }

    public static final /* synthetic */ zzdc zza(zzcv r22, String r32) {
        zzdc r23 = r22.zzc;
        if (r23 == null) goto L10;
        if (l.c(r23.zzd(), r32) == false) goto L8;
        return r23;
    L8:
        throw new zzbd(zzbb.zzd, zzba.zzam, null);
    L10:
        return null;
    }

    public static final /* synthetic */ void zzb(zzcv r02, zzdc r12) {
        r02.zzc = r12;
    }

    public static final /* synthetic */ void zzc(zzcv r22, long r32) {
        if (r32 < 5000) goto L10;
        if (AbstractC1126h.checkSelfPermission(r22.zza, "android.permission.INTERNET") != 0) goto L8;
        return;
    L8:
        throw new zzbd(zzbb.zzc, zzba.zzao, null);
    L10:
        throw new zzbd(zzbb.zzj, zzba.zzI, null);
    }

    public static final /* synthetic */ zzcn zze(zzcv r12, String r22, zzbi r32, zzch r42, zzek r52) {
        zzdt r02 = new zzdt(r22, r32, r52, r12.zze);
        if (l.c(r42, zzch.zza) == false) goto L6;
        return new zzef(r02);
    L6:
        return new zzec(r02, r32, r52, new zzbo());
    }

    public static /* synthetic */ Object zzf(zzcv r10, String r11, zzcn r12, zzbi r13, InterfaceC1690d r14, int r15, Object r16) {
        return zzh(r10, r11, 0, null, r10.zzf, zzch.zzb, r14, 2, null);
    }

    public static /* synthetic */ Object zzh(zzcv r9, String r10, long r11, zzcn r13, zzbi r14, zzch r15, InterfaceC1690d r16, int r17, Object r18) {
        if ((r17 & 8) == 0) goto L5;
        zzbi r6 = r9.zzf;
    L7:
        if ((r17 & 16) == 0) goto L9;
        zzch r7 = zzch.zza;
    L11:
        if ((r17 & 2) == 0) goto L13;
        long r32 = 10000;
    L15:
        return r9.zzg(r10, r32, null, r6, r7, r16);
    L13:
        r32 = r11;
        goto L15
    L9:
        r7 = r15;
        goto L11
    L5:
        r6 = r14;
        goto L7
    }

    public static final /* synthetic */ Object zzi(zzcv r02, String r12, int r22, e r32, InterfaceC1690d r42) {
        return r02.zzj(null, 0, null, r42);
    }

    private final Object zzj(String r6, int r7, e r8, InterfaceC1690d r9) {
        if ((r9 instanceof zzcu) == false) goto L7;
        zzcu r02 = (zzcu) r9;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.zza;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L20;
        if (r22 != 1) goto L19;
        zzen r62 = r02.zzd;
        h.R(r92);     // Catch: Exception -> L14 zzbd -> L16
    L24:
        r62.zza();     // Catch: Exception -> L14 zzbd -> L16
        return r92;
    L16:
        zzbd e6 = e;
    L35:
        r62.zzb(e6);
        throw e6.zzc();
    L14:
        Exception e7 = e;
    L32:
        zzbd r82 = new zzbd(zzbb.zzb, zzba.zza, e7.getMessage());
        r62.zzb(r82);
        throw r82.zzc();
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        h.R(r92);
        zzek r63 = zzk(r6, this.zzf, r7);
        zzen r72 = r63.zzf(6);
        r02.zzd = r72;     // Catch: Exception -> L27 zzbd -> L29
        r02.zzc = 1;     // Catch: Exception -> L27 zzbd -> L29
        r92 = r8.invoke(r63, r02);     // Catch: Exception -> L27 zzbd -> L29
        if (r92 == r13) goto L26;
        r62 = r72;
        goto L24
    L26:
        return r13;
    L29:
        e = move-exception;
        e6 = e;
        r62 = r72;
    L27:
        e = move-exception;
        e7 = e;
        r62 = r72;
    L7:
        r02 = new zzcu(this, r9);
        goto L8
    }

    private final zzek zzk(String r10, zzbi r11, int r12) {
        String r02 = UUID.randomUUID().toString();
        int r13 = zzav.zza;
        C1511k r14 = b.L(zzcr.zza);
        zzes r7 = new zzes(this.zza, new zzeu(((zzbr) r14.getValue()).zzc()), r11.zza());
        Application r6 = this.zza;
        zzek r112 = new zzek(r10, this.zzd, r02, r12, r6, r7, null);
        r112.zzc(r02);
        return r112;
    }

    public final zzbi zzd() {
        return this.zzf;
    }

    public final Object zzg(String r23, long r24, zzcn r26, zzbi r27, zzch r28, InterfaceC1690d r29) {
        if ((r29 instanceof zzcs) == false) goto L7;
        zzcs r22 = (zzcs) r29;
        int r32 = r22.zzg;
        if ((r32 & Integer.MIN_VALUE) == 0) goto L7;
        r22.zzg = r32 - Integer.MIN_VALUE;
    L8:
        Object r02 = r22.zze;
        EnumC1740a r33 = EnumC1740a.f15587a;
        int r42 = r22.zzg;
        if (r42 == 0) goto L20;
        if (r42 == 1) goto L19;
        if (r42 != 2) goto L18;
        Object r25 = (a) r22.zza;
        h.R(r02);     // Catch: Throwable -> L15
    L34:
        zzdc r03 = (zzdc) r02;     // Catch: Throwable -> L15
        ((d) r25).e(null);
        return r03;
    L15:
        th = th;
    L39:
        ((d) r25).e(null);
        throw th;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        long r43 = r22.zzd;
        Object r8 = (a) r22.zzc;
        zzch r9 = r22.zzi;
        zzbi r10 = r22.zzj;
        String r11 = r22.zzh;
        zzcv r12 = (zzcv) r22.zza;
        h.R(r02);
        zzch r15 = r9;
        zzbi r14 = r10;
        zzcv r04 = r12;
        Object r52 = r8;
        String r44 = r11;
        long r112 = r43;
    L44:
    L37:
        th = th;
        r25 = r52;
        goto L39
    L24:
        if (l.c(r15, zzch.zza) == false) goto L28;
        int r82 = 3;
    L26:
        int r13 = r82;
    L31:
        zzct r102 = new zzct(r04, r44, r112, null, r14, r15, null);     // Catch: Throwable -> L37
        r22.zza = r52;     // Catch: Throwable -> L37
        r22.zzh = null;     // Catch: Throwable -> L37
        r22.zzb = null;     // Catch: Throwable -> L37
        r22.zzj = null;     // Catch: Throwable -> L37
        r22.zzi = null;     // Catch: Throwable -> L37
        r22.zzc = null;     // Catch: Throwable -> L37
        r22.zzg = 2;     // Catch: Throwable -> L37
        r02 = r04.zzj(r44, r13, r102, r22);     // Catch: Throwable -> L37
        if (r02 == r33) goto L41;
        r25 = r52;
    L41:
        return r33;
    L28:
        if (l.c(r15, zzch.zzb) == false) goto L30;
        r82 = 4;
        goto L26
    L30:
        r13 = 2;
        goto L31
    L20:
        h.R(r02);
        a r05 = this.zzb;
        r22.zza = this;
        r44 = r23;
        r22.zzh = r44;
        r22.zzb = null;
        r22.zzj = r27;
        r22.zzi = r28;
        r22.zzc = r05;
        r22.zzd = r24;
        r22.zzg = 1;
        d r06 = (d) r05;
        if (r06.c(r22) == r33) goto L41;
        r52 = r06;
        r04 = this;
        r14 = r27;
        r15 = r28;
        r112 = r24;
    L7:
        r22 = new zzcs(this, r29);
        goto L8
    }
}
