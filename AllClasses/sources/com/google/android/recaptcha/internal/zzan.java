package com.google.android.recaptcha.internal;

import K2.h;
import L5.C0316u;
import L5.D;
import L5.F;
import L5.I;
import L5.InterfaceC0315t;
import U5.a;
import U5.d;
import android.content.Context;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import java.util.Timer;
import kotlin.jvm.internal.l;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzan {
    public InterfaceC0315t zza;
    private final D zzb;
    private final zzek zzc;
    private final StandardIntegrityManager zzd;
    private zzao zze;
    private long zzf;
    private final a zzg;
    private boolean zzh;

    public zzan(Context r12, D r22, zzek r32, StandardIntegrityManager r42, long r52) {
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        this.zze = zzao.zza;
        this.zzg = new d();
    }

    public static final /* synthetic */ Object zza(zzan r02, InterfaceC1690d r12) {
        return r02.zzi(r12);
    }

    public static final /* synthetic */ Object zzb(zzan r02, String r12, InterfaceC1690d r22) {
        return r02.zzj(null, r22);
    }

    public static final /* synthetic */ D zzg(zzan r02) {
        return r02.zzb;
    }

    public static final /* synthetic */ void zzh(zzan r02, zzao r12) {
        r02.zze = r12;
    }

    private final Object zzi(InterfaceC1690d r7) {
        if ((r7 instanceof zzag) == false) goto L7;
        zzag r02 = (zzag) r7;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        h.R(r72);
    L17:
        return r72;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r72);
        StandardIntegrityManager.PrepareIntegrityTokenRequest r73 = StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zzf).build();
        I r74 = zzbx.zza(this.zzd.prepareIntegrityToken(r73));
        r02.zzc = 1;
        r72 = r74.await(r02);
        if (r72 != r13) goto L17;
        return r13;
    L7:
        r02 = new zzag(this, r7);
        goto L8
    }

    private final Object zzj(String r6, InterfaceC1690d r7) {
        if ((r7 instanceof zzah) == false) goto L7;
        zzah r02 = (zzah) r7;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L16;
        if (r22 == 1) goto L15;
        if (r22 != 2) goto L14;
        h.R(r72);
    L22:
        return ((StandardIntegrityManager.StandardIntegrityToken) r72).token();
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r6 = r02.zzd;
        h.R(r72);
    L18:
        I r62 = zzbx.zza(((StandardIntegrityManager.StandardIntegrityTokenProvider) r72).request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(r6).build()));
        r02.zzd = null;
        r02.zzc = 2;
        r72 = r62.await(r02);
        if (r72 != r13) goto L22;
    L23:
        return r13;
    L16:
        h.R(r72);
        InterfaceC0315t r73 = zzf();
        r02.zzd = r6;
        r02.zzc = 1;
        r72 = ((C0316u) r73).p(r02);
        if (r72 == r13) goto L23;
    L7:
        r02 = new zzah(this, r7);
        goto L8
    }

    public final Object zzc(String r7, InterfaceC1690d r8) {
        if ((r8 instanceof zzaf) == false) goto L7;
        zzaf r02 = (zzaf) r8;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L20;
        if (r22 == 1) goto L17;
        if (r22 == 2) goto L16;
        if (r22 != 3) goto L15;
        h.R(r82);
    L34:
        return (String) r82;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r7 = r02.zze;
        zzan r23 = r02.zzd;
        h.R(r82);
    L31:
        r02.zzd = null;
        r02.zze = null;
        r02.zzc = 3;
        r82 = r23.zzj(r7, r02);
        if (r82 != r13) goto L34;
        return r13;
    L17:
        r7 = r02.zze;
        r23 = r02.zzd;
        h.R(r82);     // Catch: Exception -> L36
    L25:
        return (String) r82;
    L28:
        r02.zzd = r23;
        r02.zze = r7;
        r02.zzc = 2;
        if (r23.zze(r02) != r13) goto L31;
        return r13;
    L20:
        h.R(r82);
        r02.zzd = this;     // Catch: Exception -> L27
        r02.zze = r7;     // Catch: Exception -> L27
        r02.zzc = 1;     // Catch: Exception -> L27
        r82 = zzj(r7, r02);     // Catch: Exception -> L27
        if (r82 != r13) goto L24;
        return r13;
    L24:
        r23 = this;
    L27:
        r23 = this;
    L7:
        r02 = new zzaf(this, r8);
        goto L8
    }

    public final Object zzd(long r12, InterfaceC1690d r32) {
        this.zzf = r12;
        return C1514n.f14137a;
    }

    public final Object zze(InterfaceC1690d r14) {
        if ((r14 instanceof zzak) == false) goto L7;
        zzak r02 = (zzak) r14;
        int r12 = r02.zzd;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzd = r12 - Integer.MIN_VALUE;
    L8:
        Object r142 = r02.zzb;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzd;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L16;
        if (r22 == 1) goto L15;
        if (r22 != 2) goto L14;
        h.R(r142);
    L30:
        return r32;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        Object r23 = (a) r02.zza;
        zzan r6 = r02.zze;
        h.R(r142);
        Object r24 = r23;
    L35:
    L31:
        th = move-exception;
        ((d) r24).e(null);
        throw th;
    L21:
        if (l.c(r6.zze, zzao.zza) == true) goto L24;
        ((d) r24).e(null);
        return r32;
    L24:
        r6.zze = zzao.zzb;     // Catch: Throwable -> L31
        ((d) r24).e(null);
        zzek r25 = r6.zzc;
        r25.zzc(r25.zzd());
        r25.zzb(2);
        zzen r26 = r25.zzf(38);
        r6.zza = F.a();
        F.x(r6.zzb, null, new zzam(r6, r26, null), 3);
        r02.zze = null;
        r02.zza = null;
        r02.zzd = 2;
        if (r6.zzh == true) goto L28;
        new Timer().schedule(new zzai(r6), 28800000, 28800000);
        r6.zzh = true;
    L28:
        if (r32 != r13) goto L30;
    L34:
        return r13;
    L16:
        h.R(r142);
        a r143 = this.zzg;
        r02.zze = this;
        r02.zza = r143;
        r02.zzd = 1;
        d r27 = (d) r143;
        if (r27.c(r02) == r13) goto L34;
        r6 = this;
        r24 = r27;
    L7:
        r02 = new zzak(this, r14);
        goto L8
    }

    public final InterfaceC0315t zzf() {
        InterfaceC0315t r02 = this.zza;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return null;
    }
}
