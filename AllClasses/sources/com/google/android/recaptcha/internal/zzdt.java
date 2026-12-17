package com.google.android.recaptcha.internal;

import I2.b;
import J5.i;
import J5.k;
import K2.h;
import L5.A;
import L5.F;
import L5.H0;
import L5.InterfaceC0302j0;
import android.app.Application;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.google.android.recaptcha.RecaptchaAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.l;
import o5.C1510j;
import o5.C1514n;
import o5.InterfaceC1505e;
import p5.AbstractC1545k;
import p5.AbstractC1547m;
import p5.AbstractC1557w;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzdt {
    private final String zza;
    private final zzek zzb;
    private final zzl zzc;
    private final InterfaceC1505e zzd;
    private final InterfaceC1505e zze;
    private final InterfaceC1505e zzf;
    private final InterfaceC1505e zzg;
    private final InterfaceC1505e zzh;
    private final zzbi zzi;

    public zzdt(String r12, zzbi r22, zzek r32, zzl r42) {
        this.zza = r12;
        this.zzi = r22;
        this.zzb = r32;
        this.zzc = r42;
        int r13 = zzav.zza;
        this.zzd = b.L(zzdm.zza);
        this.zze = b.L(zzdn.zza);
        this.zzf = b.L(zzdo.zza);
        this.zzg = b.L(zzdp.zza);
        this.zzh = b.L(zzdq.zza);
    }

    public static final /* synthetic */ Application zza(zzdt r02) {
        return r02.zzr();
    }

    public static final /* synthetic */ zzbd zzb(zzdt r02, Exception r12, zzbd r22) {
        return r02.zzs(r12, r22);
    }

    public static final /* synthetic */ zzbf zzc(zzdt r02) {
        return r02.zzt();
    }

    public static final /* synthetic */ zzbr zzd(zzdt r02) {
        return (zzbr) r02.zze.getValue();
    }

    public static final /* synthetic */ zzek zze(zzdt r02) {
        return r02.zzb;
    }

    public static final /* synthetic */ zzek zzf(zzdt r02, String r12) {
        return r02.zzu(r12);
    }

    public static final /* synthetic */ zzff zzg(zzdt r02) {
        return (zzff) r02.zzd.getValue();
    }

    public static final /* synthetic */ zzfj zzh(zzdt r02) {
        return (zzfj) r02.zzg.getValue();
    }

    public static final /* synthetic */ Object zzj(zzdt r32, InterfaceC1690d r42) {
        return F.G(r32.zzi.zza().d(), new zzdh(r32, null), r42);
    }

    public static final /* synthetic */ Object zzk(zzdt r02, zzsc r12, long r22, InterfaceC1690d r42) {
        return r02.zzv(r12, r22, r42);
    }

    public static final /* synthetic */ String zzp(zzdt r02) {
        return r02.zza;
    }

    private final Application zzr() {
        return (Application) this.zzh.getValue();
    }

    private final zzbd zzs(Exception r32, zzbd r42) {
        if (zzx() == false) goto L5;
        return r42;
    L5:
        return new zzbd(zzbb.zzc, zzba.zzao, r32.getMessage());
    }

    private final zzbf zzt() {
        return (zzbf) this.zzf.getValue();
    }

    private final zzek zzu(String r22) {
        zzek r02 = this.zzb.zza();
        r02.zzc(r22);
        return r02;
    }

    private final Object zzv(zzsc r11, long r12, InterfaceC1690d r14) {
        if ((r14 instanceof zzdj) == false) goto L7;
        zzdj r13 = (zzdj) r14;
        int r22 = r13.zzd;
        if ((r22 & Integer.MIN_VALUE) == 0) goto L7;
        r13.zzd = r22 - Integer.MIN_VALUE;
    L8:
        Object r142 = r13.zzb;
        EnumC1740a r8 = EnumC1740a.f15587a;
        int r23 = r13.zzd;
        if (r23 == 0) goto L16;
        if (r23 == 1) goto L15;
        if (r23 != 2) goto L13;
        Throwable r112 = (Throwable) r13.zza;
        h.R(r142);
        throw r112;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        zzdt r113 = (zzdt) r13.zza;
        h.R(r142);
        Object r122 = ((C1510j) r142).f14129a;
    L24:
        Throwable r123 = C1510j.a(r122);
        if (r123 == null) goto L27;
        InterfaceC0302j0 r132 = (InterfaceC0302j0) r113.zzi.zzd().d().get(A.f3530b);
        if (r132 == null) goto L36;
        i r133 = r132.getChildren();
        if (r133 == null) goto L36;
        Iterator r134 = r133.iterator();
    L34:
        if (r134.hasNext() == false) goto L36;
        ((InterfaceC0302j0) r134.next()).cancel(null);
    L36:
        List r114 = k.b0(F.o(r113.zzi.zzd().d()).getChildren());
        r13.zza = r123;
        r13.zzd = 2;
        if (F.v(r114, r13) != r8) goto L40;
    L38:
        return r8;
    L40:
        throw r123;
    L27:
        return C1514n.f14137a;
    L16:
        h.R(r142);
        zzy(r11.zzO());
        Iterator r143 = zzw().iterator();
    L18:
        if (r143.hasNext() == false) goto L20;
        zze r24 = (zze) r143.next();
        this.zzc.zzf(new zze[]{r24});
        goto L18
    L20:
        zzl r25 = this.zzc;
        zzek r6 = this.zzb;
        r13.zza = this;
        r13.zzd = 1;
        r122 = r25.zzc(r12, r11, r6, r13);
        if (r122 == r8) goto L38;
        r113 = this;
    L7:
        r13 = new zzdj(this, r14);
        goto L8
    }

    private final List zzw() {
        ArrayList r02 = new ArrayList();
        List r52 = null;
        r02.add(new zzv(zzr(), this.zzb.zza(), this.zzi, r52, 8, null));
        r02.add(new zzja(this.zzb, this.zzi));
        return AbstractC1545k.J0(r02);
    }

    private final boolean zzx() {
        int r02 = zzav.zza;
        zzbe r03 = (zzbe) b.L(zzdi.zza).getValue();
        Object r04 = zzr().getSystemService("connectivity");     // Catch: Exception -> L16
        l.e(r04, "null cannot be cast to non-null type android.net.ConnectivityManager");     // Catch: Exception -> L16
        ConnectivityManager r05 = (ConnectivityManager) r04;     // Catch: Exception -> L16
        Network r12 = r05.getActiveNetwork();     // Catch: Exception -> L16
        if (r12 == null) goto L14;
        NetworkCapabilities r06 = r05.getNetworkCapabilities(r12);     // Catch: Exception -> L16
        if (r06 == null) goto L19;
        if (r06.hasCapability(16) == false) goto L20;
        return true;
    L20:
        return false;
    L19:
        return false;
    L14:
        return false;
    L21:
        return false;
    }

    private static final void zzy(String r32) {
        zzrv r33 = zzrv.zzj(zzbt.zza(r32));     // Catch: Exception -> L4
        int r02 = zzav.zza;     // Catch: Exception -> L4
        ((zzfu) b.L(zzde.zza).getValue()).zza(r33);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        throw new zzbd(zzbb.zzl, zzba.zzan, e.getMessage());
    }

    public final zzsp zzi(RecaptchaAction r32, zzsi r42, zzsc r52) {
        zzso r02 = zzsp.zzf();
        r02.zzs(this.zza);
        r02.zze(r32.getAction());
        r02.zzf(r52.zzN());
        r02.zzq(r52.zzM());
        r02.zzr(r42);
        return (zzsp) r02.zzi();
    }

    public final Object zzl(String r6, long r7, InterfaceC1690d r9) {
        if ((r9 instanceof zzdd) == false) goto L7;
        zzdd r02 = (zzdd) r9;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L22;
        if (r22 != 1) goto L21;
        zzen r62 = r02.zzd;
        h.R(r92);     // Catch: Exception -> L14 H0 -> L16 zzbd -> L18
    L26:
        zzsi r93 = (zzsi) r92;     // Catch: Exception -> L14 H0 -> L16 zzbd -> L18
        r62.zza();     // Catch: Exception -> L14 H0 -> L16 zzbd -> L18
        return r93;
    L16:
        H0 e6 = e;
    L39:
        zzbd r8 = new zzbd(zzbb.zzb, zzba.zzb, e6.getMessage());
        r62.zzb(r8);
        throw r8;
    L18:
        zzbd e7 = e;
    L42:
        r62.zzb(e7);
        throw e7;
    L14:
        Exception e8 = e;
    L36:
        zzbd r82 = new zzbd(zzbb.zzb, zzba.zzaa, e8.getMessage());
        r62.zzb(r82);
        throw r82;
    L21:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L22:
        h.R(r92);
        zzen r94 = zzu(r6).zzf(27);
        zzl r23 = this.zzc;     // Catch: Exception -> L29 H0 -> L31 zzbd -> L33
        r02.zzd = r94;     // Catch: Exception -> L29 H0 -> L31 zzbd -> L33
        r02.zzc = 1;     // Catch: Exception -> L29 H0 -> L31 zzbd -> L33
        Object r63 = r23.zzb(r6, r7, r02);     // Catch: Exception -> L29 H0 -> L31 zzbd -> L33
        if (r63 == r13) goto L28;
        r92 = r63;
        r62 = r94;
        goto L26
    L28:
        return r13;
    L31:
        e = move-exception;
        e6 = e;
        r62 = r94;
    L33:
        e = move-exception;
        e7 = e;
        r62 = r94;
    L29:
        e = move-exception;
        e8 = e;
        r62 = r94;
    L7:
        r02 = new zzdd(this, r9);
        goto L8
    }

    public final Object zzm(zzsp r10, String r11, long r12, InterfaceC1690d r14) {
        return F.G(this.zzi.zza().d(), new zzdg(this, r11, r12, r10, null), r14);
    }

    public final Object zzn(zzsc r11, long r12, InterfaceC1690d r14) {
        if ((r14 instanceof zzdk) == false) goto L7;
        zzdk r02 = (zzdk) r14;
        int r13 = r02.zzc;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r13 - Integer.MIN_VALUE;
    L8:
        Object r142 = r02.zza;
        EnumC1740a r15 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L21;
        if (r22 != 1) goto L20;
        h.R(r142);     // Catch: Exception -> L13 H0 -> L15 zzbd -> L17
    L25:
        return C1514n.f14137a;
    L20:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L21:
        h.R(r142);
        zzdl r143 = new zzdl(this, r11, r12, null);     // Catch: Exception -> L13 H0 -> L15 zzbd -> L17
        r02.zzc = 1;     // Catch: Exception -> L13 H0 -> L15 zzbd -> L17
        if (F.H(r12, r143, r02) != r15) goto L25;
        return r15;
    L15:
        e = move-exception;
        throw new zzbd(zzbb.zzb, zzba.zzb, e.getMessage());
    L17:
        e = move-exception;
        throw e;
    L13:
        e = move-exception;
        throw new zzbd(zzbb.zzb, zzba.zzap, e.getMessage());
    L7:
        r02 = new zzdk(this, r14);
        goto L8
    }

    public final Object zzo(long r7, InterfaceC1690d r9) {
        if ((r9 instanceof zzdr) == false) goto L7;
        zzdr r02 = (zzdr) r9;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L22;
        if (r22 != 1) goto L21;
        zzen r72 = r02.zze;
        zzdt r8 = r02.zzd;
        h.R(r92);     // Catch: Exception -> L14 H0 -> L16 zzbd -> L18
    L26:
        return (zzsc) r92;
    L16:
        H0 e6 = e;
    L39:
        zzbd r82 = r8.zzs(e6, new zzbd(zzbb.zzc, zzba.zzb, e6.getMessage()));
        r72.zzb(r82);
        throw r82;
    L18:
        zzbd e7 = e;
    L43:
        if (l.c(e7.zzb(), zzbb.zzc) == false) goto L45;
        e7 = r8.zzs(e7, e7);
    L45:
        r72.zzb(e7);
        throw e7;
    L14:
        Exception e8 = e;
    L36:
        zzbd r83 = r8.zzs(e8, new zzbd(zzbb.zzc, zzba.zzaw, e8.getMessage()));
        r72.zzb(r83);
        throw r83;
    L21:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L22:
        h.R(r92);
        zzen r93 = this.zzb.zzf(22);
        zzds r23 = new zzds(this, r93, null);     // Catch: Exception -> L29 H0 -> L31 zzbd -> L33
        r02.zzd = this;     // Catch: Exception -> L29 H0 -> L31 zzbd -> L33
        r02.zze = r93;     // Catch: Exception -> L29 H0 -> L31 zzbd -> L33
        r02.zzc = 1;     // Catch: Exception -> L29 H0 -> L31 zzbd -> L33
        Object r73 = F.H(r7, r23, r02);     // Catch: Exception -> L29 H0 -> L31 zzbd -> L33
        if (r73 == r13) goto L28;
        r8 = this;
        r92 = r73;
        r72 = r93;
        goto L26
    L28:
        return r13;
    L31:
        e = move-exception;
        r8 = this;
        e6 = e;
        r72 = r93;
    L33:
        e = move-exception;
        r8 = this;
        e7 = e;
        r72 = r93;
    L29:
        e = move-exception;
        r8 = this;
        e8 = e;
        r72 = r93;
    L7:
        r02 = new zzdr(this, r9);
        goto L8
    }

    public final void zzq(String r52, zzsr r6) {
        zzen r53 = zzu(r52).zzf(29);
        List r02 = r6.zzk();     // Catch: Exception -> L10 zzbd -> L12
        int r12 = AbstractC1557w.X(AbstractC1547m.i0(r02));     // Catch: Exception -> L10 zzbd -> L12
        if (r12 >= 16) goto L6;
        r12 = 16;
    L6:
        LinkedHashMap r22 = new LinkedHashMap(r12);     // Catch: Exception -> L10 zzbd -> L12
        Iterator r03 = r02.iterator();     // Catch: Exception -> L10 zzbd -> L12
    L8:
        if (r03.hasNext() == false) goto L14;
        zzst r13 = (zzst) r03.next();     // Catch: Exception -> L10 zzbd -> L12
        r22.put(r13.zzg(), r13.zzi());     // Catch: Exception -> L10 zzbd -> L12
        goto L8
    L14:
        zzt().zzb(r22);     // Catch: Exception -> L10 zzbd -> L12
        this.zzc.zzg(r6);     // Catch: Exception -> L10 zzbd -> L12
        r53.zza();     // Catch: Exception -> L10 zzbd -> L12
        return;
    L12:
        e = move-exception;
        r53.zzb(e);
        return;
    L10:
        e = move-exception;
        r53.zzb(new zzbd(zzbb.zzb, zzba.zzas, e.getMessage()));
    }
}
