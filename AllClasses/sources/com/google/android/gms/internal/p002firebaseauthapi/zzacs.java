package com.google.android.gms.internal.p002firebaseauthapi;

import T3.A;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskCompletionSource;
import i3.q;
import j3.u;
import j3.v;

/* loaded from: classes.dex */
final class zzacs extends zzaff<Object, u> {
    private final String zzv;
    private final String zzw;

    public zzacs(String r22, String r32) {
        super(4);
        I.f(r22, "code cannot be null or empty");
        this.zzv = r22;
        this.zzw = r32;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final String zza() {
        return "checkActionCode";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaff
    public final void zzb() {
        char r02 = 5;
        zzaif r7 = this.zzm;
        v r6 = new v();
        if (r7.zzg() == false) goto L5;
        r7.zzc();
    L6:
        r7.zzb();
        if (r7.zzh() == false) goto L55;
        String r8 = r7.zzd();
        r8.getClass();
        char r9 = 65535;
        switch(r8.hashCode()) {
            case -1874510116: goto L33;
            case -1452371317: goto L29;
            case -1341836234: goto L25;
            case -1099157829: goto L21;
            case 870738373: goto L17;
            case 970484929: goto L13;
            default: goto L36;
        };
    L36:
        switch(r9) {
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
        if (r7.zzf() == false) goto L50;
        String r03 = r7.zzb();
        q r12 = A.K(r7.zza());
        I.e(r03);
        I.g(r12);
        goto L55
    L50:
        if (r7.zzg() == false) goto L53;
        String r04 = r7.zzc();
        String r13 = r7.zzb();
        I.e(r04);
        I.e(r13);
        goto L55
    L53:
        if (r7.zze() == false) goto L55;
        I.e(r7.zzb());
        goto L55
    L13:
        if (r8.equals("RECOVER_EMAIL") == false) goto L36;
        r9 = 5;
        goto L36
    L17:
        if (r8.equals("EMAIL_SIGNIN") == false) goto L36;
        r9 = 4;
        goto L36
    L21:
        if (r8.equals("VERIFY_AND_CHANGE_EMAIL") == false) goto L36;
        r9 = 3;
        goto L36
    L25:
        if (r8.equals("VERIFY_EMAIL") == false) goto L36;
        r9 = 2;
        goto L36
    L29:
        if (r8.equals("PASSWORD_RESET") == false) goto L36;
        r9 = 1;
        goto L36
    L33:
        if (r8.equals("REVERT_SECOND_FACTOR_ADDITION") == false) goto L36;
        r9 = 0;
    L55:
        zzb(r6);
        return;
    L5:
        r7.zzb();
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafq
    public final void zza(TaskCompletionSource r32, zzaeo r42) {
        this.zzg = new zzafp(this, r32);
        r42.zzd(this.zzv, this.zzw, this.zzb);
    }
}
