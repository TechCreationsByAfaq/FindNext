package com.google.android.recaptcha;

import K2.h;
import android.app.Application;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.zzcq;
import com.google.android.recaptcha.internal.zzdc;
import o5.InterfaceC1501a;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class Recaptcha {
    public static final Recaptcha INSTANCE = null;

    static {
        INSTANCE = new Recaptcha();
    }

    private Recaptcha() {
    }

    public static final Task<RecaptchaTasksClient> fetchTaskClient(Application r02, String r12) {
        return zzcq.zze(r02, r12);
    }

    /* renamed from: getClient-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m5getClientBWLJW6A$default(Recaptcha r6, Application r7, String r8, long r9, InterfaceC1690d r11, int r12, Object r13) {
        if ((r12 & 4) == 0) goto L6;
        r9 = 10000;
    L6:
        return r6.m6getClientBWLJW6A(r7, r8, r9, r11);
    }

    @InterfaceC1501a
    public static final Task<RecaptchaTasksClient> getTasksClient(Application r22, String r32) {
        return zzcq.zzc(r22, r32, 10000);
    }

    public final Object fetchClient(Application r12, String r22, InterfaceC1690d r32) {
        return zzcq.zzd(r12, r22, r32);
    }

    @InterfaceC1501a
    /* renamed from: getClient-BWLJW6A, reason: not valid java name */
    public final Object m6getClientBWLJW6A(Application r52, String r6, long r7, InterfaceC1690d r9) {
        if ((r9 instanceof Recaptcha$getClient$1) == false) goto L7;
        Recaptcha$getClient$1 r02 = (Recaptcha$getClient$1) r9;
        int r12 = r02.zzc;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.zzc = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.zza;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.zzc;
        if (r22 == 0) goto L17;
        if (r22 != 1) goto L16;
        h.R(r92);     // Catch: Throwable -> L13
    L21:
        return (zzdc) r92;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        h.R(r92);
        r02.zzc = 1;     // Catch: Throwable -> L13
        r92 = zzcq.zzb(r52, r6, r7, r02);     // Catch: Throwable -> L13
        if (r92 != r13) goto L21;
        return r13;
    L13:
        th = move-exception;
        return h.s(th);
    L7:
        r02 = new Recaptcha$getClient$1(this, r9);
        goto L8
    }

    @InterfaceC1501a
    public static final Task<RecaptchaTasksClient> getTasksClient(Application r02, String r12, long r22) {
        return zzcq.zzc(r02, r12, r22);
    }
}
