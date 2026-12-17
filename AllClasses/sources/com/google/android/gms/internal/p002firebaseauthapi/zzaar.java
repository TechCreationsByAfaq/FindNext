package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import i3.B;
import i3.C1203d;
import i3.F;

/* loaded from: classes.dex */
public final class zzaar {
    private final zzaft zza;

    public zzaar(zzaft r12) {
        I.g(r12);
        this.zza = r12;
    }

    public static /* bridge */ /* synthetic */ zzaft zza(zzaar r02) {
        return r02.zza;
    }

    public final void zzb(String r22, String r32, zzael r42) {
        I.e(r22);
        I.e(r32);
        I.g(r42);
        zza(r22, new zzacj(this, r32, r42));
    }

    public final void zzc(String r22, String r32, zzael r42) {
        I.e(r22);
        I.e(r32);
        I.g(r42);
        zza(r22, new zzacm(this, r32, r42));
    }

    public final void zzd(String r32, String r42, zzael r52) {
        I.e(r32);
        I.g(r52);
        zzaic r02 = new zzaic(r32, null, r42);
        this.zza.zza(r02, new zzabe(this, r52));
    }

    public final void zze(String r22, String r32, zzael r42) {
        I.e(r22);
        I.g(r42);
        zzags r02 = new zzags(r22, r32);
        this.zza.zza(r02, new zzabc(this, r42));
    }

    public final void zzf(String r22, zzael r32) {
        I.e(r22);
        I.g(r32);
        zza(r22, new zzabn(this, r32));
    }

    public static /* bridge */ /* synthetic */ void zza(zzaar r02, zzagx r12, zzael r22) {
        r02.zza(r12, r22);
    }

    public static /* bridge */ /* synthetic */ void zza(zzaar r8, zzahv r9, String r10, String r11, Boolean r12, F r13, zzael r14, zzafs r15) {
        r8.zza(r9, null, r11, r12, null, r14, r15);
    }

    public static void zza(zzaar r10, zzajd r11, zzael r12, zzafs r13) {
        if (r11.zzo() == false) goto L10;
        F r102 = r11.zzb();
        String r132 = r11.zzc();
        String r02 = r11.zzj();
        if (r11.zzm() == false) goto L7;
        Status r112 = new Status(17012, null, null, null);
    L8:
        r12.zza(new zzaap(r112, r102, r132, r02));
        return;
    L7:
        r112 = h.V(r11.zzd());
        goto L8
    L10:
        r10.zza(new zzahv(r11.zzi(), r11.zze(), Long.valueOf(r11.zza()), "Bearer"), r11.zzh(), r11.zzg(), Boolean.valueOf(r11.zzn()), r11.zzb(), r12, r13);
    }

    public final void zzf(String r22, String r32, zzael r42) {
        I.e(r22);
        I.e(r32);
        I.g(r42);
        zza(r32, new zzabq(this, r22, r42));
    }

    private final void zzd(zzahm r32, zzael r42) {
        I.g(r32);
        I.g(r42);
        this.zza.zza(r32, new zzacf(this, r42));
    }

    public final void zzb(String r32, zzael r42) {
        I.e(r32);
        I.g(r42);
        zzahj r02 = new zzahj(r32);
        this.zza.zza(r02, new zzaau(this, r42));
    }

    public final void zzc(String r22, zzael r32) {
        I.e(r22);
        I.g(r32);
        zza(r22, new zzacc(this, r32));
    }

    public final void zze(String r32, zzael r42) {
        I.g(r42);
        zzaim r02 = new zzaim(r32);
        this.zza.zza(r02, new zzaci(this, r42));
    }

    public final void zzc(zzahm r12, zzael r22) {
        zzd(r12, r22);
    }

    public final void zzd(String r32, zzael r42) {
        I.g(r42);
        this.zza.zza(r32, new zzacg(this, r42));
    }

    public final void zzb(zzahm r32, zzael r42) {
        I.e(r32.zzc());
        I.g(r42);
        this.zza.zza(r32, new zzabb(this, r42));
    }

    public final void zzb(String r22, String r32, String r42, String r52, zzael r6) {
        I.e(r22);
        I.e(r32);
        I.g(r6);
        zzaje r02 = new zzaje(r22, r32, r42, r52);
        this.zza.zza(r02, new zzaaw(this, r6));
    }

    public static /* synthetic */ void zza(zzaar r22, zzael r32, zzaim r42, zzafs r52) {
        I.g(r32);
        I.g(r42);
        I.g(r52);
        r22.zza.zza(r42, new zzabk(r22, r32, r52));
    }

    public static /* synthetic */ void zza(zzaar r9, zzael r10, zzahv r11, zzail r12, zzafs r13) {
        I.g(r10);
        I.g(r11);
        I.g(r12);
        I.g(r13);
        zzahi r14 = new zzahi(r11.zzc());
        r9.zza.zza(r14, new zzaax(r9, r13, r10, r11, r12));
    }

    public static /* synthetic */ void zza(zzaar r9, zzael r10, zzahv r11, zzahk r12, zzail r13, zzafs r14) {
        I.g(r10);
        I.g(r11);
        I.g(r12);
        I.g(r13);
        I.g(r14);
        r9.zza.zza(r13, new zzaba(r9, r13, r12, r10, r11, r14));
    }

    public final void zza(String r22, String r32, zzael r42) {
        I.e(r22);
        I.g(r42);
        zzail r02 = new zzail();
        r02.zze(r22);
        r02.zzh(r32);
        this.zza.zza(r02, new zzacl(this, r42));
    }

    public final void zza(zzaic r32, zzael r42) {
        I.e(r32.zzb());
        I.g(r42);
        this.zza.zza(r32, new zzabg(this, r42));
    }

    public final void zza(String r9, String r10, String r11, String r12, zzael r13) {
        I.e(r9);
        I.e(r10);
        I.g(r13);
        zzaim r7 = new zzaim(r9, r10, null, r11, r12, null);
        this.zza.zza(r7, new zzaat(this, r13));
    }

    public final void zza(String r22, zzael r32) {
        I.e(r22);
        I.g(r32);
        zza(r22, new zzace(this, r32));
    }

    private final void zza(String r32, zzafv<zzahv> r42) {
        I.g(r42);
        I.e(r32);
        zzahv r33 = zzahv.zzb(r32);
        if (r33.zzg() == false) goto L6;
        r42.zza(r33);
        return;
    L6:
        zzahj r02 = new zzahj(r33.zzd());
        this.zza.zza(r02, new zzaco(this, r42));
    }

    public final void zza(zzagz r22, String r32, zzael r42) {
        I.g(r22);
        I.g(r42);
        zza(r32, new zzabw(this, r22, r42));
    }

    public final void zza(zzahb r32, zzael r42) {
        I.g(r32);
        I.g(r42);
        this.zza.zza(r32, new zzaby(this, r42));
    }

    private final void zza(zzagx r32, zzael r42) {
        I.g(r32);
        I.g(r42);
        this.zza.zza(r32, new zzaay(this, r42));
    }

    private final void zza(zzahv r14, String r15, String r16, Boolean r17, F r18, zzael r19, zzafs r20) {
        I.g(r14);
        I.g(r20);
        I.g(r19);
        zzahi r12 = new zzahi(r14.zzc());
        this.zza.zza(r12, new zzaaz(this, r20, r16, r15, r17, r18, r19, r14));
    }

    public final void zza(zzaho r32, zzael r42) {
        I.g(r32);
        I.g(r42);
        this.zza.zza(r32, new zzabz(this, r42));
    }

    public final void zza(zzaht r32, zzael r42) {
        I.g(r32);
        I.g(r42);
        this.zza.zza(r32, new zzaca(this, r42));
    }

    public final void zza(String r9, String r10, String r11, String r12, String r13, zzael r14) {
        I.e(r9);
        I.e(r10);
        I.e(r11);
        I.g(r14);
        zza(r11, new zzabh(this, r9, r10, r12, r13, r14));
    }

    public final void zza(String r22, zzajb r32, zzael r42) {
        I.e(r22);
        I.g(r32);
        I.g(r42);
        zza(r22, new zzabl(this, r32, r42));
    }

    public final void zza(String r22, zzajg r32, zzael r42) {
        I.e(r22);
        I.g(r32);
        I.g(r42);
        zza(r22, new zzabj(this, r32, r42));
    }

    public final void zza(zzaie r32, zzael r42) {
        this.zza.zza(r32, new zzach(this, r42));
    }

    public final void zza(zzahm r22, zzael r32) {
        I.e(r22.zzd());
        I.g(r32);
        zzd(r22, r32);
    }

    public final void zza(zzaij r32, zzael r42) {
        I.e(r32.zzd());
        I.g(r42);
        this.zza.zza(r32, new zzabf(this, r42));
    }

    public final void zza(zzajb r32, zzael r42) {
        I.g(r32);
        I.g(r42);
        r32.zzb(true);
        this.zza.zza(r32, new zzabu(this, r42));
    }

    public final void zza(zzajc r32, zzael r42) {
        I.g(r32);
        I.g(r42);
        this.zza.zza(r32, new zzabd(this, r42));
    }

    public final void zza(C1203d r32, String r42, zzael r52) {
        I.g(r32);
        I.g(r52);
        if (r32.f12585e == false) goto L6;
        zza(r32.f12584d, new zzaav(this, r32, r42, r52));
        return;
    L6:
        zza(new zzagx(r32, null, r42), r52);
    }

    public final void zza(zzajg r32, zzael r42) {
        I.g(r32);
        I.g(r42);
        this.zza.zza(r32, new zzabi(this, r42));
    }

    public final void zza(zzaio r32, zzael r42) {
        I.g(r32);
        I.g(r42);
        this.zza.zza(r32, new zzabt(this, r32, r42));
    }

    public final void zza(zzaiq r32, zzael r42) {
        I.g(r32);
        I.g(r42);
        this.zza.zza(r32, new zzabx(this, r42));
    }

    public final void zza(String r22, String r32, String r42, zzael r52) {
        I.e(r22);
        I.e(r32);
        I.g(r52);
        zza(r22, new zzabs(this, r32, r42, r52));
    }

    public final void zza(String r22, B r32, zzael r42) {
        I.e(r22);
        I.g(r32);
        I.g(r42);
        zza(r22, new zzack(this, r32, r42));
    }
}
