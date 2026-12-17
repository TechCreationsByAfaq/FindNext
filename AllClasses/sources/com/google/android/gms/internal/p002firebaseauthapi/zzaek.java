package com.google.android.gms.internal.p002firebaseauthapi;

import T3.A;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.q;
import j3.u;

/* loaded from: classes.dex */
final class zzaek extends zzaff<String, u> {
    private final String zzv;
    private final String zzw;

    public zzaek(String r22, String r32) {
        super(4);
        I.f(r22, "code cannot be null or empty");
        this.zzv = r22;
        this.zzw = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "verifyPasswordResetCode";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        char r02 = 5;
        char r52 = 3;
        zzaif r6 = this.zzm;
        if (r6.zzg() == false) goto L5;
        r6.zzc();
    L6:
        r6.zzb();
        if (r6.zzh() == false) goto L56;
        String r7 = r6.zzd();
        r7.getClass();
        char r8 = 65535;
        switch(r7.hashCode()) {
            case -1874510116: goto L33;
            case -1452371317: goto L29;
            case -1341836234: goto L25;
            case -1099157829: goto L21;
            case 870738373: goto L17;
            case 970484929: goto L13;
            default: goto L36;
        };
    L36:
        switch(r8) {
            case 0: goto L42;
            case 1: goto L41;
            case 2: goto L40;
            case 3: goto L43;
            case 4: goto L39;
            case 5: goto L38;
            default: goto L37;
        };
    L37:
        r02 = 3;
        goto L43
    L38:
        r02 = 2;
        goto L43
    L39:
        r02 = 4;
        goto L43
    L40:
        r02 = 1;
        goto L43
    L41:
        r02 = 0;
        goto L43
    L42:
        r02 = 6;
    L43:
        if (r02 == 4) goto L55;
        if (r02 == 3) goto L55;
        if (r6.zzf() == false) goto L50;
        String r12 = r6.zzb();
        q r22 = A.K(r6.zza());
        I.e(r12);
        I.g(r22);
        goto L55
    L50:
        if (r6.zzg() == false) goto L53;
        String r13 = r6.zzc();
        String r23 = r6.zzb();
        I.e(r13);
        I.e(r23);
        goto L55
    L53:
        if (r6.zze() == false) goto L55;
        I.e(r6.zzb());
    L55:
        r52 = r02;
        goto L56
    L13:
        if (r7.equals("RECOVER_EMAIL") == false) goto L36;
        r8 = 5;
        goto L36
    L17:
        if (r7.equals("EMAIL_SIGNIN") == false) goto L36;
        r8 = 4;
        goto L36
    L21:
        if (r7.equals("VERIFY_AND_CHANGE_EMAIL") == false) goto L36;
        r8 = 3;
        goto L36
    L25:
        if (r7.equals("VERIFY_EMAIL") == false) goto L36;
        r8 = 2;
        goto L36
    L29:
        if (r7.equals("PASSWORD_RESET") == false) goto L36;
        r8 = 1;
        goto L36
    L33:
        if (r7.equals("REVERT_SECOND_FACTOR_ADDITION") == false) goto L36;
        r8 = 0;
    L56:
        if (r52 == 0) goto L59;
        zza(new Status(17499, null, null, null));
        return;
    L59:
        zzb(this.zzm.zzb());
        return;
    L5:
        r6.zzb();
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r32, zzaeo r42) {
        this.zzg = new zzafp(this, r32);
        r42.zzd(this.zzv, this.zzw, this.zzb);
    }
}
