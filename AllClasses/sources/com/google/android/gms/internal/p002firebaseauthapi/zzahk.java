package com.google.android.gms.internal.p002firebaseauthapi;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import i3.D;
import i3.F;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zzahk {
    private String zza;
    private String zzb;
    private boolean zzc;
    private String zzd;
    private String zze;
    private zzaia zzf;
    private String zzg;
    private long zzh;
    private long zzi;
    private boolean zzj;
    private F zzk;
    private List<zzahy> zzl;
    private zzah<D> zzm;

    public zzahk() {
        this.zzf = new zzaia();
        this.zzm = zzah.zzg();
    }

    public final long zza() {
        return this.zzh;
    }

    public final long zzb() {
        return this.zzi;
    }

    public final Uri zzc() {
        if (TextUtils.isEmpty(this.zze) == false) goto L5;
        return null;
    L5:
        return Uri.parse(this.zze);
    }

    public final zzah<D> zzd() {
        return this.zzm;
    }

    public final F zze() {
        return this.zzk;
    }

    public final zzaia zzf() {
        return this.zzf;
    }

    public final String zzg() {
        return this.zzd;
    }

    public final String zzh() {
        return this.zzb;
    }

    public final String zzi() {
        return this.zza;
    }

    public final String zzj() {
        return this.zzg;
    }

    public final List<zzahy> zzk() {
        return this.zzl;
    }

    public final List<zzaib> zzl() {
        return this.zzf.zza();
    }

    public final boolean zzm() {
        return this.zzc;
    }

    public final boolean zzn() {
        return this.zzj;
    }

    public final zzahk zza(F r12) {
        this.zzk = r12;
        return this;
    }

    public final zzahk zzb(String r12) {
        this.zzb = r12;
        return this;
    }

    public final zzahk zza(String r12) {
        this.zzd = r12;
        return this;
    }

    public final zzahk zzc(String r12) {
        this.zze = r12;
        return this;
    }

    public zzahk(String r52, String r6, boolean r7, String r8, String r9, zzaia r10, String r11, String r12, long r13, long r15, boolean r17, F r18, List<zzahy> r19, zzah<D> r20) {
        this.zza = r52;
        this.zzb = r6;
        this.zzc = r7;
        this.zzd = r8;
        this.zze = r9;
        if (r10 != null) goto L5;
        zzaia r14 = new zzaia();
    L9:
        this.zzf = r14;
        this.zzg = r12;
        this.zzh = r13;
        this.zzi = r15;
        this.zzj = false;
        this.zzk = null;
        if (r19 != null) goto L12;
        List<zzahy> r16 = new ArrayList();
    L13:
        this.zzl = r16;
        this.zzm = r20;
        return;
    L12:
        r16 = r19;
        goto L13
    L5:
        List<zzaib> r110 = r10.zza();
        zzaia r22 = new zzaia();
        if (r110 == null) goto L8;
        r22.zza().addAll(r110);
    L8:
        r14 = r22;
        goto L9
    }

    public final zzahk zza(boolean r12) {
        this.zzj = r12;
        return this;
    }

    public final zzahk zza(zzah<D> r12) {
        I.g(r12);
        this.zzm = r12;
        return this;
    }

    public final zzahk zza(List<zzaib> r22) {
        I.g(r22);
        zzaia r02 = new zzaia();
        this.zzf = r02;
        r02.zza().addAll(r22);
        return this;
    }
}
