package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.D;
import android.content.ContentValues;
import o5.C1514n;
import p5.AbstractC1545k;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzer extends AbstractC1789i implements e {
    final /* synthetic */ zzes zza;
    final /* synthetic */ zztx zzb;

    public zzer(zzes r12, zztx r22, InterfaceC1690d r32) {
        this.zza = r12;
        this.zzb = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new zzer(this.zza, this.zzb, r42);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzer) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        h.R(r8);
        zztx r82 = this.zzb;
        zzes r03 = this.zza;
        monitor-enter(zzeo.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (zzes.zzb(r03) == null) goto L14;
        byte[] r83 = r82.zzd();     // Catch: Throwable -> L9
        zzej r22 = new zzej(zzkh.zzg().zzi(r83, 0, r83.length), System.currentTimeMillis(), 0);     // Catch: Throwable -> L9
        zzei r84 = zzes.zzb(r03);     // Catch: Throwable -> L9
        ContentValues r32 = new ContentValues();     // Catch: Throwable -> L9
        r32.put("ss", r22.zzc());     // Catch: Throwable -> L9
        r32.put("ts", Long.valueOf(r22.zzb()));     // Catch: Throwable -> L9
        r84.getWritableDatabase().insert("ce", null, r32);     // Catch: Throwable -> L9
        int r85 = zzes.zzb(r03).zzb() - 500;
        if (r85 <= 0) goto L12;
        zzes.zzb(r03).zza(AbstractC1545k.F0(r85, zzes.zzb(r03).zzd()));     // Catch: Throwable -> L9
    L12:
        if (zzes.zzb(r03).zzb() < 20) goto L14;
        zzes.zze(r03);     // Catch: Throwable -> L9
    L14:
        monitor-exit(zzeo.class);
        return C1514n.f14137a;
    }
}
