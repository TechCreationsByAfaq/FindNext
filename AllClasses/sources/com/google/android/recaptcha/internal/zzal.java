package com.google.android.recaptcha.internal;

import B5.e;
import K2.h;
import L5.C0316u;
import L5.D;
import L5.F;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import kotlin.jvm.internal.x;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
final class zzal extends AbstractC1789i implements e {
    long zza;
    boolean zzb;
    int zzc;
    final /* synthetic */ zzan zzd;
    final /* synthetic */ zzen zze;
    final /* synthetic */ x zzf;

    public zzal(zzan r12, zzen r22, x r32, InterfaceC1690d r42) {
        this.zzd = r12;
        this.zze = r22;
        this.zzf = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        return new zzal(this.zzd, this.zze, this.zzf, r52);
    }

    @Override // B5.e
    public final /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return ((zzal) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0049 -> B:13:0x0022). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x007d -> B:6:0x0011). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.zzc;
        if (r12 == 0) goto L12;
        if (r12 == 1) goto L7;
        boolean r13 = this.zzb;
        long r42 = this.zza;
        h.R(r8);
    L6:
        boolean r82 = r13;
        r42 = r42 + r42;
    L13:
        if (r82 == false) goto L41;
        zzan r83 = this.zzd;     // Catch: Exception -> L10
        this.zza = r42;     // Catch: Exception -> L10
        this.zzc = 1;     // Catch: Exception -> L10
        r8 = zzan.zza(r83, this);     // Catch: Exception -> L10
        if (r8 == r02) goto L18;
    L16:
        ((C0316u) this.zzd.zzf()).J((StandardIntegrityManager.StandardIntegrityTokenProvider) r8);     // Catch: Exception -> L10
        zzan.zzh(this.zzd, zzao.zzc);     // Catch: Exception -> L10
        this.zze.zza();     // Catch: Exception -> L10
        r82 = false;
        goto L13
    L18:
        return r02;
    L10:
        e = move-exception;
        this.zzf.f12981a = e;
        if ((e instanceof StandardIntegrityException) == false) goto L31;
        int r14 = ((StandardIntegrityException) e).getErrorCode();
        if (r14 != (-100)) goto L24;
    L32:
        r13 = true;
    L33:
        if (r13 == false) goto L39;
        this.zza = r42;
        this.zzb = true;
        this.zzc = 2;
        if (F.i(r42, this) != r02) goto L6;
        return r02;
    L39:
        throw e;
    L24:
        if (r14 == (-18)) goto L32;
        if (r14 == (-12)) goto L32;
        if (r14 == (-8)) goto L32;
        if (r14 == (-3)) goto L32;
    L31:
        r13 = false;
        goto L33
    L41:
        return C1514n.f14137a;
    L7:
        r42 = this.zza;
        h.R(r8);     // Catch: Exception -> L10
        goto L16
    L12:
        h.R(r8);
        r42 = 1000;
        r82 = true;
        goto L13
    }
}
