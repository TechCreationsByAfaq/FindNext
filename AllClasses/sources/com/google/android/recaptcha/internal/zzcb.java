package com.google.android.recaptcha.internal;

import K2.h;
import U5.a;
import U5.d;
import kotlin.jvm.internal.l;
import o5.C1514n;
import p5.AbstractC1544j;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzcb {
    private Object zza;
    private final a zzb;

    public zzcb(Object r12) {
        this.zza = r12;
        this.zzb = new d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [U5.a] */
    public final Object zza(Object r52, InterfaceC1690d r6) {
        if ((r6 instanceof zzby) == false) goto L7;
        zzby r02 = (zzby) r6;
        int r12 = r02.zzd;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzd = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.zzb;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzd;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        ?? r53 = (a) r02.zza;
        zzje r14 = r02.zzf;
        zzcb r03 = r02.zze;
        h.R(r62);
        d r63 = r53;
        r52 = r14;
    L25:
        Boolean r54 = Boolean.valueOf(l.c(r03.zza, r52));     // Catch: Throwable -> L21
        r63.e(null);
        return r54;
    L21:
        th = move-exception;
        r63.e(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r62);
        a r64 = this.zzb;
        r02.zze = this;
        r02.zzf = (zzje) r52;
        r02.zza = r64;
        r02.zzd = 1;
        r63 = (d) r64;
        if (r63.c(r02) == r13) goto L24;
        r03 = this;
        goto L25
    L24:
        return r13;
    L7:
        r02 = new zzby(this, r6);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [U5.a] */
    public final Object zzb(Object[] r52, InterfaceC1690d r6) {
        if ((r6 instanceof zzbz) == false) goto L7;
        zzbz r02 = (zzbz) r6;
        int r12 = r02.zzd;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzd = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.zzb;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzd;
        boolean r32 = true;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        ?? r53 = (a) r02.zza;
        zzje[] r14 = r02.zzf;
        zzcb r03 = r02.zze;
        h.R(r62);
        d r63 = r53;
        r52 = r14;
    L29:
        Object r04 = r03.zza;     // Catch: Throwable -> L25
        l.g(r52, "<this>");     // Catch: Throwable -> L25
        if (AbstractC1544j.g0(r52, r04) >= 0) goto L22;
        r32 = false;
    L22:
        Boolean r54 = Boolean.valueOf(r32);     // Catch: Throwable -> L25
        r63.e(null);
        return r54;
    L25:
        th = move-exception;
        r63.e(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r62);
        a r64 = this.zzb;
        r02.zze = this;
        r02.zzf = (zzje[]) r52;
        r02.zza = r64;
        r02.zzd = 1;
        r63 = (d) r64;
        if (r63.c(r02) == r13) goto L28;
        r03 = this;
        goto L29
    L28:
        return r13;
    L7:
        r02 = new zzbz(this, r6);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [U5.a] */
    public final Object zzc(Object r52, InterfaceC1690d r6) {
        if ((r6 instanceof zzca) == false) goto L7;
        zzca r02 = (zzca) r6;
        int r12 = r02.zzd;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzd = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.zzb;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzd;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        ?? r53 = (a) r02.zza;
        zzje r14 = r02.zzf;
        zzcb r03 = r02.zze;
        h.R(r62);
        d r63 = r53;
        r52 = r14;
    L25:
        r03.zza = r52;     // Catch: Throwable -> L21
        r63.e(null);
        return C1514n.f14137a;
    L21:
        th = move-exception;
        r63.e(null);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r62);
        a r64 = this.zzb;
        r02.zze = this;
        r02.zzf = (zzje) r52;
        r02.zza = r64;
        r02.zzd = 1;
        r63 = (d) r64;
        if (r63.c(r02) == r13) goto L24;
        r03 = this;
        goto L25
    L24:
        return r13;
    L7:
        r02 = new zzca(this, r6);
        goto L8
    }
}
