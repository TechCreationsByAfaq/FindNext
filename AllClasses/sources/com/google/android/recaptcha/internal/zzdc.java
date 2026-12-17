package com.google.android.recaptcha.internal;

import K2.h;
import K5.e;
import L5.F;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaTasksClient;
import java.util.UUID;
import o5.C1510j;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzdc implements RecaptchaClient, RecaptchaTasksClient {
    private static final e zza = null;
    private final zzcn zzb;
    private final String zzc;
    private final zzek zzd;
    private final zzbi zze;

    static {
        zza = new e("^[a-zA-Z0-9/_]{0,100}$");
    }

    public zzdc(zzcn r12, String r22, zzbi r32, zzek r42) {
        this.zzb = r12;
        this.zzc = r22;
        this.zze = r32;
        this.zzd = r42;
    }

    public static final /* synthetic */ zzcn zza(zzdc r02) {
        return r02.zzb;
    }

    public static final /* synthetic */ Object zzb(zzdc r02, RecaptchaAction r12, long r22, InterfaceC1690d r42) {
        return r02.zzf(r12, r22, r42);
    }

    public static final /* synthetic */ Object zzc(zzdc r02, String r12, B5.e r22, InterfaceC1690d r32) {
        return r02.zzg(null, null, r32);
    }

    public static final /* synthetic */ void zze(zzdc r22, long r32, RecaptchaAction r52) {
        if (zza.a(r52.getAction()) == true) goto L5;
        zzbd r23 = new zzbd(zzbb.zzg, zzba.zzh, null);
    L7:
        if (r32 >= 5000) goto L9;
        r23 = new zzbd(zzbb.zzb, zzba.zzI, null);
    L9:
        if (r23 != null) goto L11;
        return;
    L11:
        throw r23;
    L5:
        r23 = null;
        goto L7
    }

    private final Object zzf(RecaptchaAction r12, long r13, InterfaceC1690d r15) {
        if ((r15 instanceof zzcy) == false) goto L7;
        zzcy r02 = (zzcy) r15;
        int r14 = r02.zzc;
        if ((r14 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r14 - Integer.MIN_VALUE;
    L8:
        Object r152 = r02.zza;
        Object r16 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L17;
        if (r22 != 1) goto L16;
        h.R(r152);     // Catch: zzbd -> L13
    L21:
        return ((C1510j) r152).f14129a;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        h.R(r152);
        String r153 = UUID.randomUUID().toString();     // Catch: zzbd -> L13
        B5.e r23 = new zzcz(this, r13, r12, r153, null);     // Catch: zzbd -> L13
        r02.zzc = 1;     // Catch: zzbd -> L13
        r152 = zzg(r153, r23, r02);     // Catch: zzbd -> L13
        if (r152 != r16) goto L21;
        return r16;
    L13:
        e = move-exception;
        return h.s(e.zzc());
    L7:
        r02 = new zzcy(this, r15);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.recaptcha.internal.zzen] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    private final Object zzg(zzen r52, B5.e r6, InterfaceC1690d r7) {
        if ((r7 instanceof zzdb) == false) goto L7;
        zzdb r02 = (zzdb) r7;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.zza;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L20;
        if (r22 != 1) goto L19;
        zzen r53 = r02.zzd;
        h.R(r72);     // Catch: Exception -> L14 zzbd -> L16
        r52 = r53;
    L23:
        r52.zza();     // Catch: Exception -> L14 zzbd -> L16
        return r72;
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        h.R(r72);
        zzek r73 = this.zzd.zza();
        r73.zzc(r52);
        zzen r54 = r73.zzf(9);
        r02.zzd = r54;     // Catch: Exception -> L14 zzbd -> L16
        r02.zzc = 1;     // Catch: Exception -> L14 zzbd -> L16
        r72 = r6.invoke(r73, r02);     // Catch: Exception -> L14 zzbd -> L16
        r52 = r54;
        if (r72 != r13) goto L23;
        return r13;
    L16:
        e = move-exception;
        r52.zzb(e);
        throw e;
    L14:
        e = move-exception;
        zzbd r74 = new zzbd(zzbb.zzb, zzba.zzX, e.getMessage());
        r52.zzb(r74);
        throw r74;
    L7:
        r02 = new zzdb(this, r7);
        goto L8
    }

    @Override // com.google.android.recaptcha.RecaptchaClient
    /* renamed from: execute-0E7RQCE */
    public final Object mo7execute0E7RQCE(RecaptchaAction r52, long r6, InterfaceC1690d r8) {
        if ((r8 instanceof zzcw) == false) goto L7;
        zzcw r02 = (zzcw) r8;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.zza;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        h.R(r82);
        return ((C1510j) r82).f14129a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r82);
        r02.zzc = 1;
        Object r53 = zzf(r52, r6, r02);
        if (r53 != r13) goto L18;
        return r13;
    L18:
        return r53;
    L7:
        r02 = new zzcw(this, r8);
        goto L8
    }

    @Override // com.google.android.recaptcha.RecaptchaClient
    /* renamed from: execute-gIAlu-s */
    public final Object mo8executegIAlus(RecaptchaAction r52, InterfaceC1690d r6) {
        if ((r6 instanceof zzcx) == false) goto L7;
        zzcx r02 = (zzcx) r6;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.zza;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        h.R(r62);
        return ((C1510j) r62).f14129a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r62);
        r02.zzc = 1;
        Object r53 = mo7execute0E7RQCE(r52, 10000, r02);
        if (r53 != r13) goto L18;
        return r13;
    L18:
        return r53;
    L7:
        r02 = new zzcx(this, r6);
        goto L8
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction r9) {
        return zzas.zza(F.d(this.zze.zzb(), new zzda(this, r9, 10000, null)));
    }

    public final String zzd() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    public final Task<String> executeTask(RecaptchaAction r9, long r10) {
        return zzas.zza(F.d(this.zze.zzb(), new zzda(this, r9, r10, null)));
    }
}
