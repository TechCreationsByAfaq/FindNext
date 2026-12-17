package com.google.android.gms.internal.p002firebaseauthapi;

import A2.a;
import android.content.Context;
import c3.C0794f;
import com.google.android.gms.common.internal.I;
import i3.B;
import i3.p;
import i3.r;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class zzaeo {
    private static final a zza = null;
    private final zzaar zzb;
    private final zzagc zzc;

    static {
        zza = new a("FirebaseAuth", new String[]{"FirebaseAuthFallback:"});
    }

    public zzaeo(C0794f r52, ScheduledExecutorService r6) {
        I.g(r52);
        r52.a();
        Context r02 = r52.f9837a;
        I.g(r02);
        this.zzb = new zzaar(new zzafb(r52, zzafc.zza()));
        this.zzc = new zzagc(r02, r6);
    }

    public final void zza(String r42, String r52, zzaem r6) {
        I.e(r42);
        I.g(r6);
        this.zzb.zza(r42, r52, new zzael(r6, zza));
    }

    public final void zzb(String r42, String r52, zzaem r6) {
        I.e(r42);
        I.e(r52);
        I.g(r6);
        this.zzb.zzb(r42, r52, new zzael(r6, zza));
    }

    public final void zzc(String r42, String r52, zzaem r6) {
        I.e(r42);
        I.e(r52);
        I.g(r6);
        this.zzb.zzc(r42, r52, new zzael(r6, zza));
    }

    public final void zzd(String r42, String r52, zzaem r6) {
        I.e(r42);
        I.g(r6);
        this.zzb.zzd(r42, r52, new zzael(r6, zza));
    }

    public final void zze(String r42, String r52, zzaem r6) {
        I.e(r42);
        this.zzb.zze(r42, r52, new zzael(r6, zza));
    }

    public final void zzf(String r42, String r52, zzaem r6) {
        I.e(r42);
        I.e(r52);
        I.g(r6);
        this.zzb.zzf(r42, r52, new zzael(r6, zza));
    }

    public final void zze(String r42, zzaem r52) {
        I.e(r42);
        I.g(r52);
        this.zzb.zzf(r42, new zzael(r52, zza));
    }

    public final void zza(zzaic r42, zzaem r52) {
        I.g(r42);
        I.e(r42.zzb());
        I.g(r52);
        this.zzb.zza(r42, new zzael(r52, zza));
    }

    public final void zzd(String r42, zzaem r52) {
        I.g(r52);
        this.zzb.zze(r42, new zzael(r52, zza));
    }

    public final void zzb(String r42, zzaem r52) {
        I.e(r42);
        I.g(r52);
        this.zzb.zzb(r42, new zzael(r52, zza));
    }

    public final void zzc(String r42, zzaem r52) {
        I.e(r42);
        I.g(r52);
        this.zzb.zzc(r42, new zzael(r52, zza));
    }

    public final void zza(String r7, String r8, String r9, String r10, zzaem r11) {
        I.e(r7);
        I.e(r8);
        I.g(r11);
        this.zzb.zza(r7, r8, r9, r10, new zzael(r11, zza));
    }

    public final void zzb(zzahm r42, zzaem r52) {
        I.g(r42);
        I.e(r42.zzc());
        I.g(r52);
        this.zzb.zzb(r42, new zzael(r52, zza));
    }

    public final void zzc(zzahm r42, zzaem r52) {
        I.g(r42);
        this.zzb.zzc(r42, new zzael(r52, zza));
    }

    public final void zza(String r42, zzaem r52) {
        I.e(r42);
        I.g(r52);
        this.zzb.zza(r42, new zzael(r52, zza));
    }

    public final void zzb(String r7, String r8, String r9, String r10, zzaem r11) {
        I.e(r7);
        I.e(r8);
        I.g(r11);
        this.zzb.zzb(r7, r8, r9, r10, new zzael(r11, zza));
    }

    public final void zza(p r12, String r22, String r32, String r42, zzaem r52) {
        I.g(r12);
        throw null;
    }

    public final void zza(String r12, p r22, String r32, zzaem r42) {
        I.e(r12);
        I.g(r22);
        throw null;
    }

    public final void zza(zzaho r42, zzaem r52) {
        I.g(r42);
        this.zzb.zza(r42, new zzael(r52, zza));
    }

    public final void zza(zzaht r42, zzaem r52) {
        I.g(r42);
        this.zzb.zza(r42, new zzael(r52, zza));
    }

    public final void zza(String r8, String r9, String r10, String r11, String r12, zzaem r13) {
        I.e(r8);
        I.e(r9);
        I.e(r10);
        I.g(r13);
        this.zzb.zza(r8, r9, r10, r11, r12, new zzael(r13, zza));
    }

    public final void zza(String r42, zzajb r52, zzaem r6) {
        I.e(r42);
        I.g(r52);
        I.g(r6);
        this.zzb.zza(r42, r52, new zzael(r6, zza));
    }

    public final void zza(zzahz r52, zzaem r6) {
        I.g(r6);
        I.g(r52);
        String r02 = r52.zzb();
        I.e(r02);
        this.zzb.zza(r02, r52.zza(), new zzael(r6, zza));
    }

    public final void zza(zzaie r42, zzaem r52) {
        I.g(r42);
        this.zzb.zza(r42, new zzael(r52, zza));
    }

    public final void zza(zzahm r42, zzaem r52) {
        I.g(r42);
        I.e(r42.zzd());
        I.g(r52);
        this.zzb.zza(r42, new zzael(r52, zza));
    }

    public final void zza(zzaij r9, zzaem r10) {
        I.g(r10);
        I.g(r9);
        String r6 = r9.zzd();
        zzael r7 = new zzael(r10, zza);
        if (this.zzc.zzc(r6) == true) goto L5;
    L9:
        long r32 = r9.zzb();
        boolean r52 = r9.zzf();
        if (zza(r32, r52) == false) goto L12;
        r9.zza(new zzagm(this.zzc.zzb()));
    L12:
        this.zzc.zza(r6, r7, r32, r52);
        this.zzb.zza(r9, this.zzc.zza(r7, r6));
        return;
    L5:
        if (r9.zze() == false) goto L7;
        this.zzc.zzb(r6);
        goto L9
    L7:
        this.zzc.zzb(r7, r6);
    }

    public final void zza(zzain r42, zzaem r52) {
        I.g(r42);
        I.g(r52);
        this.zzb.zzd(r42.zza(), new zzael(r52, zza));
    }

    public final void zza(zzajb r42, zzaem r52) {
        I.g(r42);
        I.g(r52);
        this.zzb.zza(r42, new zzael(r52, zza));
    }

    public final void zza(zzajc r42, zzaem r52) {
        I.g(r42);
        I.g(r52);
        this.zzb.zza(r42, new zzael(r52, zza));
    }

    public final void zza(zzagx r52, zzaem r6) {
        I.g(r6);
        I.g(r52.zzb());
        this.zzb.zza(r52.zzb(), r52.zzc(), new zzael(r6, zza));
    }

    public final void zza(zzaan r42, zzaem r52) {
        I.g(r52);
        I.g(r42);
        r r43 = r42.zza();
        I.g(r43);
        this.zzb.zza(zzafw.zza(r43), new zzael(r52, zza));
    }

    public final void zza(String r11, String r12, String r13, long r14, boolean r16, boolean r17, String r18, String r19, String r20, boolean r21, zzaem r22) {
        I.f(r11, "idToken should not be empty.");
        I.g(r22);
        zzael r9 = new zzael(r22, zza);
        if (this.zzc.zzc(r12) == false) goto L8;
        if (r16 == false) goto L6;
        this.zzc.zzb(r12);
        goto L8
    L6:
        this.zzc.zzb(r9, r12);
        return;
    L8:
        zzais r7 = zzais.zza(r11, r12, r13, r18, r19, r20, null);
        if (zza(r14, r21) == false) goto L11;
        r7.zza(new zzagm(this.zzc.zzb()));
    L11:
        this.zzc.zza(r12, r9, r14, r21);
        this.zzb.zza(r7, this.zzc.zza(r9, r12));
    }

    public final void zza(zzaaq r17, zzaem r18) {
        I.g(r17);
        I.g(r18);
        String r12 = r17.zzb().f12604d;
        zzael r8 = new zzael(r18, zza);
        if (this.zzc.zzc(r12) == true) goto L5;
    L9:
        long r52 = r17.zza();
        boolean r7 = r17.zzi();
        zzaiq r9 = zzaiq.zza(r17.zze(), r17.zzb().f12601a, r17.zzb().f12604d, r17.zzd(), r17.zzg(), r17.zzf(), r17.zzc());
        if (zza(r52, r7) == false) goto L12;
        r9.zza(new zzagm(this.zzc.zzb()));
    L12:
        this.zzc.zza(r12, r8, r52, r7);
        this.zzb.zza(r9, this.zzc.zza(r8, r12));
        return;
    L5:
        if (r17.zzh() == false) goto L7;
        this.zzc.zzb(r12);
        goto L9
    L7:
        this.zzc.zzb(r8, r12);
    }

    public final void zza(zzaiu r32, zzaem r42) {
        I.g(r42);
        zzael r02 = new zzael(r42, zza);
        this.zzb.zza(r32, r02);
    }

    public final void zza(String r42, String r52, String r6, zzaem r7) {
        I.f(r42, "cachedTokenState should not be empty.");
        I.f(r52, "uid should not be empty.");
        I.g(r7);
        this.zzb.zza(r42, r52, r6, new zzael(r7, zza));
    }

    public final void zza(String r42, B r52, zzaem r6) {
        I.e(r42);
        I.g(r52);
        I.g(r6);
        this.zzb.zza(r42, r52, new zzael(r6, zza));
    }

    private static boolean zza(long r22, boolean r42) {
        if (r22 <= 0) goto L8;
        if (r42 == false) goto L8;
        return true;
    L8:
        zza.f("App hash will not be appended to the request.", new Object[0]);
        return false;
    }
}
