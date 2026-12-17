package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zzakl implements zzanc {
    private final zzakh zza;
    private int zzb;
    private int zzc;
    private int zzd;

    private zzakl(zzakh r22) {
        this.zzd = 0;
        zzakh r23 = (zzakh) zzalh.zza(r22, "input");
        this.zza = r23;
        r23.zzc = this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final double zza() {
        zzb(1);
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final float zzb() {
        zzb(5);
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final int zzc() {
        int r02 = this.zzd;
        if (r02 == 0) goto L5;
        this.zzb = r02;
        this.zzd = 0;
    L6:
        int r03 = this.zzb;
        if (r03 != 0) goto L9;
        return f.API_PRIORITY_OTHER;
    L9:
        if (r03 != this.zzc) goto L12;
        return f.API_PRIORITY_OTHER;
    L12:
        return r03 >>> 3;
    L5:
        this.zzb = this.zza.zzi();
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final int zze() {
        zzb(0);
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final int zzf() {
        zzb(5);
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final int zzg() {
        zzb(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final int zzh() {
        zzb(5);
        return this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final int zzi() {
        zzb(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final int zzj() {
        zzb(0);
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final long zzk() {
        zzb(1);
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final long zzl() {
        zzb(0);
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final long zzm() {
        zzb(1);
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final long zzn() {
        zzb(0);
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final long zzo() {
        zzb(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final zzajv zzp() {
        zzb(2);
        return this.zza.zzq();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final String zzq() {
        zzb(2);
        return this.zza.zzr();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final String zzr() {
        zzb(2);
        return this.zza.zzs();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final boolean zzs() {
        zzb(0);
        return this.zza.zzx();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final boolean zzt() {
        if (this.zza.zzw() == true) goto L9;
        int r02 = this.zzb;
        if (r02 != this.zzc) goto L8;
        return false;
    L8:
        return this.zza.zze(r02);
    L9:
        return false;
    }

    private final <T> void zzd(T r42, zzanb<T> r52, zzaku r6) {
        int r02 = this.zza.zzj();
        this.zza.zzt();
        int r03 = this.zza.zzb(r02);
        this.zza.zza++;
        r52.zza(r42, this, r6);
        this.zza.zzc(0);
        r4.zza--;
        this.zza.zzd(r03);
    }

    public static zzakl zza(zzakh r12) {
        zzakl r02 = r12.zzc;
        if (r02 == null) goto L6;
        return r02;
    L6:
        return new zzakl(r12);
    }

    private final <T> T zzb(zzanb<T> r22, zzaku r32) {
        T r02 = r22.zza();
        zzd(r02, r22, r32);
        r22.zzd(r02);
        return r02;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zze(List<Integer> r52) {
        if ((r52 instanceof zzali) == false) goto L20;
        zzali r02 = (zzali) r52;
        int r53 = this.zzb & 7;
        if (r53 == 2) goto L16;
        if (r53 != 5) goto L15;
    L7:
        r02.zzc(this.zza.zze());
        if (this.zza.zzw() == true) goto L9;
        int r54 = this.zza.zzi();
        if (r54 == this.zzb) goto L7;
        this.zzd = r54;
        return;
    L9:
        return;
    L15:
        throw zzall.zza();
    L16:
        int r55 = this.zza.zzj();
        zzc(r55);
        int r32 = this.zza.zzc() + r55;
    L17:
        r02.zzc(this.zza.zze());
        if (this.zza.zzc() < r32) goto L17;
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 2) goto L32;
        if (r03 != 5) goto L31;
    L23:
        r52.add(Integer.valueOf(this.zza.zze()));
        if (this.zza.zzw() == true) goto L25;
        int r04 = this.zza.zzi();
        if (r04 == this.zzb) goto L23;
        this.zzd = r04;
        return;
    L25:
        return;
    L31:
        throw zzall.zza();
    L32:
        int r05 = this.zza.zzj();
        zzc(r05);
        int r12 = this.zza.zzc() + r05;
    L33:
        r52.add(Integer.valueOf(this.zza.zze()));
        if (this.zza.zzc() < r12) goto L33;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzf(List<Long> r52) {
        if ((r52 instanceof zzalx) == false) goto L20;
        zzalx r02 = (zzalx) r52;
        int r53 = this.zzb & 7;
        if (r53 == 1) goto L13;
        if (r53 != 2) goto L12;
        int r54 = this.zza.zzj();
        zzd(r54);
        int r12 = this.zza.zzc() + r54;
    L8:
        r02.zza(this.zza.zzk());
        if (this.zza.zzc() < r12) goto L8;
        return;
    L12:
        throw zzall.zza();
    L13:
        r02.zza(this.zza.zzk());
        if (this.zza.zzw() == true) goto L15;
        int r55 = this.zza.zzi();
        if (r55 == this.zzb) goto L13;
        this.zzd = r55;
        return;
    L15:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 1) goto L29;
        if (r03 != 2) goto L28;
        int r04 = this.zza.zzj();
        zzd(r04);
        int r13 = this.zza.zzc() + r04;
    L24:
        r52.add(Long.valueOf(this.zza.zzk()));
        if (this.zza.zzc() < r13) goto L24;
        return;
    L28:
        throw zzall.zza();
    L29:
        r52.add(Long.valueOf(this.zza.zzk()));
        if (this.zza.zzw() == true) goto L31;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L29;
        this.zzd = r05;
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzg(List<Float> r52) {
        if ((r52 instanceof zzald) == false) goto L20;
        zzald r02 = (zzald) r52;
        int r53 = this.zzb & 7;
        if (r53 == 2) goto L16;
        if (r53 != 5) goto L15;
    L7:
        r02.zza(this.zza.zzb());
        if (this.zza.zzw() == true) goto L9;
        int r54 = this.zza.zzi();
        if (r54 == this.zzb) goto L7;
        this.zzd = r54;
        return;
    L9:
        return;
    L15:
        throw zzall.zza();
    L16:
        int r55 = this.zza.zzj();
        zzc(r55);
        int r32 = this.zza.zzc() + r55;
    L17:
        r02.zza(this.zza.zzb());
        if (this.zza.zzc() < r32) goto L17;
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 2) goto L32;
        if (r03 != 5) goto L31;
    L23:
        r52.add(Float.valueOf(this.zza.zzb()));
        if (this.zza.zzw() == true) goto L25;
        int r04 = this.zza.zzi();
        if (r04 == this.zzb) goto L23;
        this.zzd = r04;
        return;
    L25:
        return;
    L31:
        throw zzall.zza();
    L32:
        int r05 = this.zza.zzj();
        zzc(r05);
        int r12 = this.zza.zzc() + r05;
    L33:
        r52.add(Float.valueOf(this.zza.zzb()));
        if (this.zza.zzc() < r12) goto L33;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzh(List<Integer> r32) {
        if ((r32 instanceof zzali) == false) goto L21;
        zzali r02 = (zzali) r32;
        int r33 = this.zzb & 7;
        if (r33 == 0) goto L14;
        if (r33 != 2) goto L13;
        int r34 = this.zza.zzj();
        int r12 = this.zza.zzc() + r34;
    L8:
        r02.zzc(this.zza.zzf());
        if (this.zza.zzc() < r12) goto L8;
        zza(r12);
        return;
    L13:
        throw zzall.zza();
    L14:
        r02.zzc(this.zza.zzf());
        if (this.zza.zzw() == true) goto L16;
        int r35 = this.zza.zzi();
        if (r35 == this.zzb) goto L14;
        this.zzd = r35;
        return;
    L16:
        return;
    L21:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L31;
        if (r03 != 2) goto L30;
        int r04 = this.zza.zzj();
        int r13 = this.zza.zzc() + r04;
    L25:
        r32.add(Integer.valueOf(this.zza.zzf()));
        if (this.zza.zzc() < r13) goto L25;
        zza(r13);
        return;
    L30:
        throw zzall.zza();
    L31:
        r32.add(Integer.valueOf(this.zza.zzf()));
        if (this.zza.zzw() == true) goto L33;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L31;
        this.zzd = r05;
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzi(List<Long> r52) {
        if ((r52 instanceof zzalx) == false) goto L21;
        zzalx r02 = (zzalx) r52;
        int r53 = this.zzb & 7;
        if (r53 == 0) goto L14;
        if (r53 != 2) goto L13;
        int r54 = this.zza.zzj();
        int r12 = this.zza.zzc() + r54;
    L8:
        r02.zza(this.zza.zzl());
        if (this.zza.zzc() < r12) goto L8;
        zza(r12);
        return;
    L13:
        throw zzall.zza();
    L14:
        r02.zza(this.zza.zzl());
        if (this.zza.zzw() == true) goto L16;
        int r55 = this.zza.zzi();
        if (r55 == this.zzb) goto L14;
        this.zzd = r55;
        return;
    L16:
        return;
    L21:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L31;
        if (r03 != 2) goto L30;
        int r04 = this.zza.zzj();
        int r13 = this.zza.zzc() + r04;
    L25:
        r52.add(Long.valueOf(this.zza.zzl()));
        if (this.zza.zzc() < r13) goto L25;
        zza(r13);
        return;
    L30:
        throw zzall.zza();
    L31:
        r52.add(Long.valueOf(this.zza.zzl()));
        if (this.zza.zzw() == true) goto L33;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L31;
        this.zzd = r05;
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzj(List<Integer> r52) {
        if ((r52 instanceof zzali) == false) goto L20;
        zzali r02 = (zzali) r52;
        int r53 = this.zzb & 7;
        if (r53 == 2) goto L16;
        if (r53 != 5) goto L15;
    L7:
        r02.zzc(this.zza.zzg());
        if (this.zza.zzw() == true) goto L9;
        int r54 = this.zza.zzi();
        if (r54 == this.zzb) goto L7;
        this.zzd = r54;
        return;
    L9:
        return;
    L15:
        throw zzall.zza();
    L16:
        int r55 = this.zza.zzj();
        zzc(r55);
        int r32 = this.zza.zzc() + r55;
    L17:
        r02.zzc(this.zza.zzg());
        if (this.zza.zzc() < r32) goto L17;
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 2) goto L32;
        if (r03 != 5) goto L31;
    L23:
        r52.add(Integer.valueOf(this.zza.zzg()));
        if (this.zza.zzw() == true) goto L25;
        int r04 = this.zza.zzi();
        if (r04 == this.zzb) goto L23;
        this.zzd = r04;
        return;
    L25:
        return;
    L31:
        throw zzall.zza();
    L32:
        int r05 = this.zza.zzj();
        zzc(r05);
        int r12 = this.zza.zzc() + r05;
    L33:
        r52.add(Integer.valueOf(this.zza.zzg()));
        if (this.zza.zzc() < r12) goto L33;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzk(List<Long> r52) {
        if ((r52 instanceof zzalx) == false) goto L20;
        zzalx r02 = (zzalx) r52;
        int r53 = this.zzb & 7;
        if (r53 == 1) goto L13;
        if (r53 != 2) goto L12;
        int r54 = this.zza.zzj();
        zzd(r54);
        int r12 = this.zza.zzc() + r54;
    L8:
        r02.zza(this.zza.zzn());
        if (this.zza.zzc() < r12) goto L8;
        return;
    L12:
        throw zzall.zza();
    L13:
        r02.zza(this.zza.zzn());
        if (this.zza.zzw() == true) goto L15;
        int r55 = this.zza.zzi();
        if (r55 == this.zzb) goto L13;
        this.zzd = r55;
        return;
    L15:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 1) goto L29;
        if (r03 != 2) goto L28;
        int r04 = this.zza.zzj();
        zzd(r04);
        int r13 = this.zza.zzc() + r04;
    L24:
        r52.add(Long.valueOf(this.zza.zzn()));
        if (this.zza.zzc() < r13) goto L24;
        return;
    L28:
        throw zzall.zza();
    L29:
        r52.add(Long.valueOf(this.zza.zzn()));
        if (this.zza.zzw() == true) goto L31;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L29;
        this.zzd = r05;
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzl(List<Integer> r32) {
        if ((r32 instanceof zzali) == false) goto L21;
        zzali r02 = (zzali) r32;
        int r33 = this.zzb & 7;
        if (r33 == 0) goto L14;
        if (r33 != 2) goto L13;
        int r34 = this.zza.zzj();
        int r12 = this.zza.zzc() + r34;
    L8:
        r02.zzc(this.zza.zzh());
        if (this.zza.zzc() < r12) goto L8;
        zza(r12);
        return;
    L13:
        throw zzall.zza();
    L14:
        r02.zzc(this.zza.zzh());
        if (this.zza.zzw() == true) goto L16;
        int r35 = this.zza.zzi();
        if (r35 == this.zzb) goto L14;
        this.zzd = r35;
        return;
    L16:
        return;
    L21:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L31;
        if (r03 != 2) goto L30;
        int r04 = this.zza.zzj();
        int r13 = this.zza.zzc() + r04;
    L25:
        r32.add(Integer.valueOf(this.zza.zzh()));
        if (this.zza.zzc() < r13) goto L25;
        zza(r13);
        return;
    L30:
        throw zzall.zza();
    L31:
        r32.add(Integer.valueOf(this.zza.zzh()));
        if (this.zza.zzw() == true) goto L33;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L31;
        this.zzd = r05;
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzm(List<Long> r52) {
        if ((r52 instanceof zzalx) == false) goto L21;
        zzalx r02 = (zzalx) r52;
        int r53 = this.zzb & 7;
        if (r53 == 0) goto L14;
        if (r53 != 2) goto L13;
        int r54 = this.zza.zzj();
        int r12 = this.zza.zzc() + r54;
    L8:
        r02.zza(this.zza.zzo());
        if (this.zza.zzc() < r12) goto L8;
        zza(r12);
        return;
    L13:
        throw zzall.zza();
    L14:
        r02.zza(this.zza.zzo());
        if (this.zza.zzw() == true) goto L16;
        int r55 = this.zza.zzi();
        if (r55 == this.zzb) goto L14;
        this.zzd = r55;
        return;
    L16:
        return;
    L21:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L31;
        if (r03 != 2) goto L30;
        int r04 = this.zza.zzj();
        int r13 = this.zza.zzc() + r04;
    L25:
        r52.add(Long.valueOf(this.zza.zzo()));
        if (this.zza.zzc() < r13) goto L25;
        zza(r13);
        return;
    L30:
        throw zzall.zza();
    L31:
        r52.add(Long.valueOf(this.zza.zzo()));
        if (this.zza.zzw() == true) goto L33;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L31;
        this.zzd = r05;
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzn(List<String> r22) {
        zza(r22, false);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzo(List<String> r22) {
        zza(r22, true);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzp(List<Integer> r32) {
        if ((r32 instanceof zzali) == false) goto L21;
        zzali r02 = (zzali) r32;
        int r33 = this.zzb & 7;
        if (r33 == 0) goto L14;
        if (r33 != 2) goto L13;
        int r34 = this.zza.zzj();
        int r12 = this.zza.zzc() + r34;
    L8:
        r02.zzc(this.zza.zzj());
        if (this.zza.zzc() < r12) goto L8;
        zza(r12);
        return;
    L13:
        throw zzall.zza();
    L14:
        r02.zzc(this.zza.zzj());
        if (this.zza.zzw() == true) goto L16;
        int r35 = this.zza.zzi();
        if (r35 == this.zzb) goto L14;
        this.zzd = r35;
        return;
    L16:
        return;
    L21:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L31;
        if (r03 != 2) goto L30;
        int r04 = this.zza.zzj();
        int r13 = this.zza.zzc() + r04;
    L25:
        r32.add(Integer.valueOf(this.zza.zzj()));
        if (this.zza.zzc() < r13) goto L25;
        zza(r13);
        return;
    L30:
        throw zzall.zza();
    L31:
        r32.add(Integer.valueOf(this.zza.zzj()));
        if (this.zza.zzw() == true) goto L33;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L31;
        this.zzd = r05;
        return;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzq(List<Long> r52) {
        if ((r52 instanceof zzalx) == false) goto L21;
        zzalx r02 = (zzalx) r52;
        int r53 = this.zzb & 7;
        if (r53 == 0) goto L14;
        if (r53 != 2) goto L13;
        int r54 = this.zza.zzj();
        int r12 = this.zza.zzc() + r54;
    L8:
        r02.zza(this.zza.zzp());
        if (this.zza.zzc() < r12) goto L8;
        zza(r12);
        return;
    L13:
        throw zzall.zza();
    L14:
        r02.zza(this.zza.zzp());
        if (this.zza.zzw() == true) goto L16;
        int r55 = this.zza.zzi();
        if (r55 == this.zzb) goto L14;
        this.zzd = r55;
        return;
    L16:
        return;
    L21:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L31;
        if (r03 != 2) goto L30;
        int r04 = this.zza.zzj();
        int r13 = this.zza.zzc() + r04;
    L25:
        r52.add(Long.valueOf(this.zza.zzp()));
        if (this.zza.zzc() < r13) goto L25;
        zza(r13);
        return;
    L30:
        throw zzall.zza();
    L31:
        r52.add(Long.valueOf(this.zza.zzp()));
        if (this.zza.zzw() == true) goto L33;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L31;
        this.zzd = r05;
        return;
    }

    private final Object zza(zzaog r22, Class<?> r32, zzaku r42) {
        switch(zzako.zza[r22.ordinal()]) {
            case 1: goto L39;
            case 2: goto L37;
            case 3: goto L35;
            case 4: goto L33;
            case 5: goto L31;
            case 6: goto L29;
            case 7: goto L27;
            case 8: goto L25;
            case 9: goto L23;
            case 10: goto L20;
            case 11: goto L19;
            case 12: goto L17;
            case 13: goto L15;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L9;
            case 17: goto L7;
            default: goto L5;
        };
    L20:
        zzb(2);
        return zzb(zzamx.zza().zza(r32), r42);
    L5:
        throw new IllegalArgumentException("unsupported field type.");
    L7:
        return Long.valueOf(zzo());
    L9:
        return Integer.valueOf(zzj());
    L11:
        return zzr();
    L13:
        return Long.valueOf(zzn());
    L15:
        return Integer.valueOf(zzi());
    L17:
        return Long.valueOf(zzm());
    L19:
        return Integer.valueOf(zzh());
    L23:
        return Long.valueOf(zzl());
    L25:
        return Integer.valueOf(zzg());
    L27:
        return Float.valueOf(zzb());
    L29:
        return Long.valueOf(zzk());
    L31:
        return Integer.valueOf(zzf());
    L33:
        return Integer.valueOf(zze());
    L35:
        return Double.valueOf(zza());
    L37:
        return zzp();
    L39:
        return Boolean.valueOf(zzs());
    }

    private final <T> void zzc(T r32, zzanb<T> r42, zzaku r52) {
        int r02 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        r42.zza(r32, this, r52);     // Catch: Throwable -> L9
        if (this.zzb != this.zzc) goto L8;
        this.zzc = r02;
        return;
    L8:
        throw zzall.zzg();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.zzc = r02;
        throw th;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final <T> void zzb(T r22, zzanb<T> r32, zzaku r42) {
        zzb(2);
        zzd(r22, r32, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzb(List<zzajv> r32) {
        if ((this.zzb & 7) != 2) goto L12;
    L4:
        r32.add(zzp());
        if (this.zza.zzw() == true) goto L6;
        int r02 = this.zza.zzi();
        if (r02 == this.zzb) goto L4;
        this.zzd = r02;
        return;
    L6:
        return;
    L12:
        throw zzall.zza();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzd(List<Integer> r32) {
        if ((r32 instanceof zzali) == false) goto L21;
        zzali r02 = (zzali) r32;
        int r33 = this.zzb & 7;
        if (r33 == 0) goto L14;
        if (r33 != 2) goto L13;
        int r34 = this.zza.zzj();
        int r12 = this.zza.zzc() + r34;
    L8:
        r02.zzc(this.zza.zzd());
        if (this.zza.zzc() < r12) goto L8;
        zza(r12);
        return;
    L13:
        throw zzall.zza();
    L14:
        r02.zzc(this.zza.zzd());
        if (this.zza.zzw() == true) goto L16;
        int r35 = this.zza.zzi();
        if (r35 == this.zzb) goto L14;
        this.zzd = r35;
        return;
    L16:
        return;
    L21:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L31;
        if (r03 != 2) goto L30;
        int r04 = this.zza.zzj();
        int r13 = this.zza.zzc() + r04;
    L25:
        r32.add(Integer.valueOf(this.zza.zzd()));
        if (this.zza.zzc() < r13) goto L25;
        zza(r13);
        return;
    L30:
        throw zzall.zza();
    L31:
        r32.add(Integer.valueOf(this.zza.zzd()));
        if (this.zza.zzw() == true) goto L33;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L31;
        this.zzd = r05;
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final <T> void zzb(List<T> r42, zzanb<T> r52, zzaku r6) {
        int r02 = this.zzb;
        if ((r02 & 7) != 2) goto L14;
    L4:
        r42.add(zzb(r52, r6));
        if (this.zza.zzw() == true) goto L19;
        if (this.zzd != 0) goto L20;
        int r12 = this.zza.zzi();
        if (r12 == r02) goto L4;
        this.zzd = r12;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw zzall.zza();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zzc(List<Double> r52) {
        if ((r52 instanceof zzaks) == false) goto L20;
        zzaks r02 = (zzaks) r52;
        int r53 = this.zzb & 7;
        if (r53 == 1) goto L13;
        if (r53 != 2) goto L12;
        int r54 = this.zza.zzj();
        zzd(r54);
        int r12 = this.zza.zzc() + r54;
    L8:
        r02.zza(this.zza.zza());
        if (this.zza.zzc() < r12) goto L8;
        return;
    L12:
        throw zzall.zza();
    L13:
        r02.zza(this.zza.zza());
        if (this.zza.zzw() == true) goto L15;
        int r55 = this.zza.zzi();
        if (r55 == this.zzb) goto L13;
        this.zzd = r55;
        return;
    L15:
        return;
    L20:
        int r03 = this.zzb & 7;
        if (r03 == 1) goto L29;
        if (r03 != 2) goto L28;
        int r04 = this.zza.zzj();
        zzd(r04);
        int r13 = this.zza.zzc() + r04;
    L24:
        r52.add(Double.valueOf(this.zza.zza()));
        if (this.zza.zzc() < r13) goto L24;
        return;
    L28:
        throw zzall.zza();
    L29:
        r52.add(Double.valueOf(this.zza.zza()));
        if (this.zza.zzw() == true) goto L31;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L29;
        this.zzd = r05;
        return;
    }

    private final void zzb(int r22) {
        if ((this.zzb & 7) != r22) goto L6;
        return;
    L6:
        throw zzall.zza();
    }

    private final <T> T zza(zzanb<T> r22, zzaku r32) {
        T r02 = r22.zza();
        zzc(r02, r22, r32);
        r22.zzd(r02);
        return r02;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final <T> void zza(T r22, zzanb<T> r32, zzaku r42) {
        zzb(3);
        zzc(r22, r32, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final void zza(List<Boolean> r32) {
        if ((r32 instanceof zzajt) == false) goto L21;
        zzajt r02 = (zzajt) r32;
        int r33 = this.zzb & 7;
        if (r33 == 0) goto L14;
        if (r33 != 2) goto L13;
        int r34 = this.zza.zzj();
        int r12 = this.zza.zzc() + r34;
    L8:
        r02.zza(this.zza.zzx());
        if (this.zza.zzc() < r12) goto L8;
        zza(r12);
        return;
    L13:
        throw zzall.zza();
    L14:
        r02.zza(this.zza.zzx());
        if (this.zza.zzw() == true) goto L16;
        int r35 = this.zza.zzi();
        if (r35 == this.zzb) goto L14;
        this.zzd = r35;
        return;
    L16:
        return;
    L21:
        int r03 = this.zzb & 7;
        if (r03 == 0) goto L31;
        if (r03 != 2) goto L30;
        int r04 = this.zza.zzj();
        int r13 = this.zza.zzc() + r04;
    L25:
        r32.add(Boolean.valueOf(this.zza.zzx()));
        if (this.zza.zzc() < r13) goto L25;
        zza(r13);
        return;
    L30:
        throw zzall.zza();
    L31:
        r32.add(Boolean.valueOf(this.zza.zzx()));
        if (this.zza.zzw() == true) goto L33;
        int r05 = this.zza.zzi();
        if (r05 == this.zzb) goto L31;
        this.zzd = r05;
        return;
    }

    private static void zzd(int r02) {
        if ((r02 & 7) != 0) goto L6;
        return;
    L6:
        throw zzall.zzg();
    }

    private static void zzc(int r02) {
        if ((r02 & 3) != 0) goto L6;
        return;
    L6:
        throw zzall.zzg();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    @Deprecated
    public final <T> void zza(List<T> r42, zzanb<T> r52, zzaku r6) {
        int r02 = this.zzb;
        if ((r02 & 7) != 3) goto L14;
    L4:
        r42.add(zza(r52, r6));
        if (this.zza.zzw() == true) goto L19;
        if (this.zzd != 0) goto L20;
        int r12 = this.zza.zzi();
        if (r12 == r02) goto L4;
        this.zzd = r12;
        return;
    L20:
        return;
    L19:
        return;
    L14:
        throw zzall.zza();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final <K, V> void zza(Map<K, V> r8, zzamd<K, V> r9, zzaku r10) {
        zzb(2);
        int r12 = this.zza.zzj();
        int r13 = this.zza.zzb(r12);
        Object r22 = r9.zzb;
        Object r32 = r9.zzd;
    L34:
        int r42 = zzc();     // Catch: Throwable -> L15
        if (r42 == Integer.MAX_VALUE) goto L27;
        if (this.zza.zzw() == true) goto L27;
        if (r42 != 1) goto L9;
        r22 = zza(r9.zza, null, null);     // Catch: Throwable -> L15 zzalo -> L17
        goto L34
    L9:
        if (r42 == 2) goto L19;
    L17:
        e = move-exception;
        if (zzt() == true) goto L34;
        throw new zzall("Unable to parse map entry.", e);     // Catch: Throwable -> L15
    L11:
        if (zzt() == true) goto L34;
        throw new zzall("Unable to parse map entry.");     // Catch: Throwable -> L15 zzalo -> L17
    L19:
        r32 = zza(r9.zzc, r9.zzd.getClass(), r10);     // Catch: Throwable -> L15 zzalo -> L17
    L27:
        r8.put(r22, r32);     // Catch: Throwable -> L15
        this.zza.zzd(r13);
        return;
    L15:
        th = move-exception;
        this.zza.zzd(r13);
        throw th;
    }

    private final void zza(List<String> r32, boolean r42) {
        if ((this.zzb & 7) != 2) goto L26;
        if ((r32 instanceof zzalt) == false) goto L15;
        if (r42 == true) goto L15;
        zzalt r02 = (zzalt) r32;
    L8:
        r02.zza(zzp());
        if (this.zza.zzw() == true) goto L10;
        int r33 = this.zza.zzi();
        if (r33 == this.zzb) goto L8;
        this.zzd = r33;
        return;
    L10:
        return;
    L15:
        if (r42 == false) goto L17;
        String r03 = zzr();
    L18:
        r32.add(r03);
        if (this.zza.zzw() == true) goto L20;
        int r04 = this.zza.zzi();
        if (r04 == this.zzb) goto L15;
        this.zzd = r04;
        return;
    L20:
        return;
    L17:
        r03 = zzq();
        goto L18
    L26:
        throw zzall.zza();
    }

    private final void zza(int r22) {
        if (this.zza.zzc() != r22) goto L6;
        return;
    L6:
        throw zzall.zzj();
    }
}
