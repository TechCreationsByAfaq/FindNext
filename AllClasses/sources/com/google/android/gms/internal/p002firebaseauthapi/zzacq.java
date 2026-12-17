package com.google.android.gms.internal.p002firebaseauthapi;

import T3.A;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import c3.C0794f;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import i3.AbstractC1202c;
import i3.B;
import i3.C1200a;
import i3.C1203d;
import i3.l;
import i3.m;
import i3.r;
import i3.t;
import i3.v;
import i3.x;
import j3.c;
import j3.e;
import j3.f;
import j3.g;
import j3.j;
import j3.s;
import j3.u;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class zzacq extends zzafo {
    public zzacq(C0794f r22, Executor r32, ScheduledExecutorService r42) {
        this.zza = new zzaeo(r22, r42);
        this.zzb = r32;
    }

    public final Task<Void> zza(C0794f r22, String r32, String r42) {
        return zza((zzacp) new zzacp(r32, r42).zza(r22));
    }

    public final Task<Object> zzb(C0794f r22, String r32, String r42) {
        return zza((zzacs) new zzacs(r32, r42).zza(r22));
    }

    public final Task<Object> zzc(C0794f r22, String r32, String r42) {
        return zza((zzacw) new zzacw(r32, r42).zza(r22));
    }

    public final Task<Void> zzd(C0794f r22, l r32, String r42, s r52) {
        return zza((zzaeg) new zzaeg(r42).zza(r22).zza(r32).zza(r52).zza(r52));
    }

    public final Task<Void> zza(C0794f r22, String r32, String r42, String r52) {
        return zza((zzacr) new zzacr(r32, r42, r52).zza(r22));
    }

    public final Task<Void> zzb(C0794f r8, String r9, C1200a r10, String r11, String r12) {
        r10.f12575n = 6;
        return zza((zzadp) new zzadp(r9, r10, r11, r12, "sendSignInLinkToEmail").zza(r8));
    }

    public final Task<Object> zzc(C0794f r22, l r32, AbstractC1202c r42, String r52, s r6) {
        return zza((zzadf) new zzadf(r42, r52).zza(r22).zza(r32).zza(r6).zza(r6));
    }

    public final Task<Object> zza(C0794f r22, String r32, String r42, String r52, String r6, u r7) {
        return zza((zzacu) new zzacu(r32, r42, r52, r6).zza(r22).zza(r7));
    }

    public final Task<String> zzd(C0794f r22, String r32, String r42) {
        return zza((zzaek) new zzaek(r32, r42).zza(r22));
    }

    public final Task<Void> zzb(C0794f r22, l r32, AbstractC1202c r42, String r52, s r6) {
        return zza((zzadg) new zzadg(r42, r52).zza(r22).zza(r32).zza(r6).zza(r6));
    }

    public final Task<Void> zzc(C0794f r22, l r32, String r42, s r52) {
        return zza((zzaed) new zzaed(r42).zza(r22).zza(r32).zza(r52).zza(r52));
    }

    public final Task<Void> zza(l r22, j r32) {
        return zza((zzact) new zzact().zza(r22).zza(r32).zza(r32));
    }

    public final Task<Object> zzb(C0794f r22, l r32, C1203d r42, String r52, s r6) {
        return zza((zzadh) new zzadh(r42, r52).zza(r22).zza(r32).zza(r6).zza(r6));
    }

    public final Task<Void> zza(C0794f r32, i3.u r42, l r52, String r6, u r7) {
        zzagb.zza();
        zzacv r02 = new zzacv(r42, ((e) r52).f12732a.zzf(), r6, null);
        r02.zza(r32).zza(r7);
        return zza(r02);
    }

    public final Task<Object> zzb(C0794f r22, l r32, String r42, String r52, String r6, String r7, s r8) {
        return zza((zzadj) new zzadj(r42, r52, r6, r7).zza(r22).zza(r32).zza(r8).zza(r8));
    }

    public final Task<Void> zza(C0794f r22, x r32, l r42, String r52, String r6, u r7) {
        zzacv r02 = new zzacv(r32, ((e) r42).f12732a.zzf(), r52, r6);
        r02.zza(r22).zza(r7);
        return zza(r02);
    }

    public final Task<Object> zzb(C0794f r22, l r32, r r42, String r52, s r6) {
        zzagb.zza();
        return zza((zzadl) new zzadl(r42, r52).zza(r22).zza(r32).zza(r6).zza(r6));
    }

    public final Task<Object> zza(C0794f r32, l r42, i3.u r52, String r6, u r7) {
        zzagb.zza();
        zzacy r02 = new zzacy(r52, r6, null);
        r02.zza(r32).zza(r7);
        if (r42 == null) goto L6;
        r02.zza(r42);
    L6:
        return zza(r02);
    }

    public final Task<Object> zzb(C0794f r22, String r32, String r42, String r52, String r6, u r7) {
        return zza((zzadw) new zzadw(r32, r42, r52, r6).zza(r22).zza(r7));
    }

    public final Task<Object> zza(C0794f r22, l r32, x r42, String r52, String r6, u r7) {
        zzacy r02 = new zzacy(r42, r52, r6);
        r02.zza(r22).zza(r7);
        if (r32 == null) goto L6;
        r02.zza(r32);
    L6:
        return zza(r02);
    }

    public final Task<Object> zzb(C0794f r22, l r32, String r42, s r52) {
        I.g(r22);
        I.e(r42);
        I.g(r32);
        I.g(r52);
        ArrayList r02 = ((e) r32).f12737f;
        if (r02 == null) goto L7;
        if (r02.contains(r42) == true) goto L7;
    L9:
        return Tasks.forException(zzaen.zza(new Status(17016, r42, null, null)));
    L7:
        if (r32.d() == true) goto L9;
        r42.getClass();
        if (r42.equals("password") == true) goto L15;
        return zza((zzaee) new zzaee(r42).zza(r22).zza(r32).zza(r52).zza(r52));
    L15:
        return zza((zzaeb) new zzaeb().zza(r22).zza(r32).zza(r52).zza(r52));
    }

    public final Task<Void> zza(C0794f r8, String r9, C1200a r10, String r11, String r12) {
        r10.f12575n = 1;
        return zza((zzadp) new zzadp(r9, r10, r11, r12, "sendPasswordResetEmail").zza(r8));
    }

    public final Task<Void> zza(String r22, String r32, C1200a r42) {
        r42.f12575n = 7;
        return zza(new zzaeh(r22, r32, r42));
    }

    public final Task<m> zza(C0794f r22, l r32, String r42, s r52) {
        return zza((zzacx) new zzacx(r42).zza(r22).zza(r32).zza(r52).zza(r52));
    }

    public final Task<zzahr> zza() {
        return zza(new zzada());
    }

    public final Task<zzahs> zza(String r22, String r32) {
        return zza(new zzacz(r22, r32));
    }

    public final Task<Object> zza(C0794f r32, l r42, AbstractC1202c r52, String r6, s r7) {
        I.g(r32);
        I.g(r52);
        I.g(r42);
        I.g(r7);
        ArrayList r02 = ((e) r42).f12737f;
        if (r02 == null) goto L9;
        if (r02.contains(r52.b()) == false) goto L9;
        return Tasks.forException(zzaen.zza(new Status(17015, null, null, null)));
    L9:
        if ((r52 instanceof C1203d) == false) goto L17;
        C1203d r53 = (C1203d) r52;
        if (TextUtils.isEmpty(r53.f12583c) == false) goto L15;
        return zza((zzadc) new zzadc(r53, r6).zza(r32).zza(r42).zza(r7).zza(r7));
    L15:
        return zza((zzadd) new zzadd(r53).zza(r32).zza(r42).zza(r7).zza(r7));
    L17:
        if ((r52 instanceof r) == false) goto L21;
        zzagb.zza();
        return zza((zzade) new zzade((r) r52).zza(r32).zza(r42).zza(r7).zza(r7));
    L21:
        return zza((zzadb) new zzadb(r52).zza(r32).zza(r42).zza(r7).zza(r7));
    }

    public final Task<Void> zza(C0794f r22, l r32, C1203d r42, String r52, s r6) {
        return zza((zzadi) new zzadi(r42, r52).zza(r22).zza(r32).zza(r6).zza(r6));
    }

    public final Task<Void> zza(C0794f r22, l r32, String r42, String r52, String r6, String r7, s r8) {
        return zza((zzadk) new zzadk(r42, r52, r6, r7).zza(r22).zza(r32).zza(r8).zza(r8));
    }

    public final Task<Void> zza(C0794f r22, l r32, r r42, String r52, s r6) {
        zzagb.zza();
        return zza((zzadm) new zzadm(r42, r52).zza(r22).zza(r32).zza(r6).zza(r6));
    }

    public final Task<Void> zza(C0794f r22, l r32, s r42) {
        return zza((zzado) new zzado().zza(r22).zza(r32).zza(r42).zza(r42));
    }

    public final Task<Void> zza(String r22, String r32, String r42, String r52) {
        return zza(new zzadn(r22, r32, r42, r52));
    }

    public final Task<Void> zza(C0794f r22, C1200a r32, String r42) {
        return zza((zzadq) new zzadq(r42, r32).zza(r22));
    }

    public final Task<Void> zza(String r22) {
        return zza(new zzads(r22));
    }

    public final Task<Object> zza(C0794f r22, u r32, String r42) {
        return zza((zzadr) new zzadr(r42).zza(r22).zza(r32));
    }

    public final Task<Object> zza(C0794f r22, AbstractC1202c r32, String r42, u r52) {
        return zza((zzadu) new zzadu(r32, r42).zza(r22).zza(r52));
    }

    public final Task<Object> zza(C0794f r22, String r32, String r42, u r52) {
        return zza((zzadt) new zzadt(r32, r42).zza(r22).zza(r52));
    }

    public final Task<Object> zza(C0794f r22, C1203d r32, String r42, u r52) {
        return zza((zzadv) new zzadv(r32, r42).zza(r22).zza(r52));
    }

    public final Task<Object> zza(C0794f r22, r r32, String r42, u r52) {
        zzagb.zza();
        return zza((zzady) new zzady(r32, r42).zza(r22).zza(r52));
    }

    public final Task<Void> zza(g r14, String r15, String r16, long r17, boolean r19, boolean r20, String r21, String r22, String r23, boolean r24, t r25, Executor r26, Activity r27) {
        zzadx r12 = new zzadx(r14, r15, r16, r17, r19, r20, r21, r22, r23, r24);
        r12.zza(r25, r27, r26, r15);
        return zza(r12);
    }

    public final Task<zzair> zza(g r22, String r32) {
        return zza(new zzaea(r22, r32));
    }

    public final Task<Void> zza(g r14, v r15, String r16, long r17, boolean r19, boolean r20, String r21, String r22, String r23, boolean r24, t r25, Executor r26, Activity r27) {
        String r28 = r14.f12748b;
        I.e(r28);
        zzadz r12 = new zzadz(r15, r28, r16, r17, r19, r20, r21, r22, r23, r24);
        r12.zza(r25, r27, r26, r15.f12601a);
        return zza(r12);
    }

    public final Task<Void> zza(C0794f r32, l r42, String r52, String r6, s r7) {
        return zza((zzaec) new zzaec(((e) r42).f12732a.zzf(), r52, r6).zza(r32).zza(r42).zza(r7).zza(r7));
    }

    public final Task<Void> zza(C0794f r22, l r32, r r42, s r52) {
        zzagb.zza();
        return zza((zzaef) new zzaef(r42).zza(r22).zza(r32).zza(r52).zza(r52));
    }

    public final Task<Void> zza(C0794f r22, l r32, B r42, s r52) {
        return zza((zzaei) new zzaei(r42).zza(r22).zza(r32).zza(r52).zza(r52));
    }

    public static e zza(C0794f r7, zzahk r8) {
        I.g(r7);
        I.g(r8);
        ArrayList r02 = new ArrayList();
        c r12 = new c();
        I.e("firebase");
        String r32 = r8.zzi();
        I.e(r32);
        r12.f12724a = r32;
        r12.f12725b = "firebase";
        r12.f12728e = r8.zzh();
        r12.f12726c = r8.zzg();
        Uri r22 = r8.zzc();
        if (r22 == null) goto L5;
        r12.f12727d = r22.toString();
    L5:
        r12.f12730l = r8.zzm();
        r12.f12731m = null;
        r12.f12729f = r8.zzj();
        r02.add(r12);
        List<zzaib> r13 = r8.zzl();
        if (r13 != null) goto L8;
    L16:
        e r14 = new e(r7, r02);
        r14.f12740n = new f(r8.zzb(), r8.zza());
        r14.f12741o = r8.zzn();
        r14.f12742p = r8.zze();
        r14.g(A.L(r8.zzk()));
        List r72 = r8.zzd();
        if (r72 != null) goto L19;
        r72 = new ArrayList();
    L19:
        r14.f12744r = r72;
        return r14;
    L8:
        if (r13.isEmpty() == true) goto L16;
        int r33 = 0;
    L11:
        if (r33 >= r13.size()) goto L16;
        zzaib r52 = r13.get(r33);
        c r42 = new c();
        I.g(r52);
        r42.f12724a = r52.zzd();
        String r6 = r52.zzf();
        I.e(r6);
        r42.f12725b = r6;
        r42.f12726c = r52.zzb();
        Uri r62 = r52.zza();
        if (r62 == null) goto L15;
        r42.f12727d = r62.toString();
    L15:
        r42.f12728e = r52.zzc();
        r42.f12729f = r52.zze();
        r42.f12730l = false;
        r42.f12731m = r52.zzg();
        r02.add(r42);
        r33 = r33 + 1;
        goto L11
    }

    public final void zza(C0794f r22, zzaij r32, t r42, Activity r52, Executor r6) {
        zza((zzaej) new zzaej(r32).zza(r22).zza(r42, r52, r6, r32.zzd()));
    }
}
