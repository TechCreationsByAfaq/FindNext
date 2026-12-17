package com.google.android.gms.internal.p002firebaseauthapi;

import K2.h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import i3.AbstractC1202c;
import i3.r;
import j3.i;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzafh implements zzaem {
    final /* synthetic */ zzaff zza;

    public zzafh(zzaff r12) {
        Objects.requireNonNull(r12);
        this.zza = r12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(Status r42) {
        String r02 = r42.f10164b;
        if (r02 != null) goto L5;
    L34:
        zzaff r03 = this.zza;
        if (r03.zza != 8) goto L38;
        r03.zzu = true;
        zza(new zzafk(this, r42));
        return;
    L38:
        zzaff.zza(r03, r42);
        this.zza.zza(r42);
        return;
    L5:
        if (r02.contains("MISSING_MFA_PENDING_CREDENTIAL") == false) goto L8;
        r42 = new Status(17081, null, null, null);
        goto L34
    L8:
        if (r02.contains("MISSING_MFA_ENROLLMENT_ID") == false) goto L11;
        r42 = new Status(17082, null, null, null);
        goto L34
    L11:
        if (r02.contains("INVALID_MFA_PENDING_CREDENTIAL") == false) goto L14;
        r42 = new Status(17083, null, null, null);
        goto L34
    L14:
        if (r02.contains("MFA_ENROLLMENT_NOT_FOUND") == false) goto L17;
        r42 = new Status(17084, null, null, null);
        goto L34
    L17:
        if (r02.contains("ADMIN_ONLY_OPERATION") == false) goto L20;
        r42 = new Status(17085, null, null, null);
        goto L34
    L20:
        if (r02.contains("UNVERIFIED_EMAIL") == false) goto L23;
        r42 = new Status(17086, null, null, null);
        goto L34
    L23:
        if (r02.contains("SECOND_FACTOR_EXISTS") == false) goto L26;
        r42 = new Status(17087, null, null, null);
        goto L34
    L26:
        if (r02.contains("SECOND_FACTOR_LIMIT_EXCEEDED") == false) goto L29;
        r42 = new Status(17088, null, null, null);
        goto L34
    L29:
        if (r02.contains("UNSUPPORTED_FIRST_FACTOR") == false) goto L32;
        r42 = new Status(17089, null, null, null);
        goto L34
    L32:
        if (r02.contains("EMAIL_CHANGE_NEEDS_VERIFICATION") == false) goto L34;
        r42 = new Status(17090, null, null, null);
        goto L34
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zzb(String r52) {
        int r02 = this.zza.zza;
        if (r02 != 8) goto L5;
        boolean r12 = true;
    L6:
        I.i("Unexpected response type " + r02, r12);
        zza(new zzafj(this, r52));
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zzc(String r42) {
        int r43 = this.zza.zza;
        if (r43 != 7) goto L5;
        boolean r02 = true;
    L6:
        I.i("Unexpected response type " + r43, r02);
        zzaff.zza(this.zza);
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zzb() {
        int r02 = this.zza.zza;
        if (r02 != 6) goto L5;
        boolean r12 = true;
    L6:
        I.i("Unexpected response type " + r02, r12);
        zzaff.zza(this.zza);
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zzc() {
        int r02 = this.zza.zza;
        if (r02 != 9) goto L5;
        boolean r12 = true;
    L6:
        I.i("Unexpected response type " + r02, r12);
        zzaff.zza(this.zza);
        return;
    L5:
        r12 = false;
        goto L6
    }

    private final void zza(zzafm r32) {
        this.zza.zzi.execute(new zzafn(this, r32));
    }

    private final void zza(Status r22, AbstractC1202c r32, String r42, String r52) {
        zzaff.zza(this.zza, r22);
        zzaff r02 = this.zza;
        r02.zzn = r32;
        r02.zzo = r42;
        r02.zzp = r52;
        i r33 = r02.zzf;
        if (r33 == null) goto L5;
        r33.zza(r22);
    L5:
        this.zza.zza(r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(String r6) {
        int r02 = this.zza.zza;
        if (r02 != 8) goto L5;
        boolean r12 = true;
    L6:
        I.i("Unexpected response type " + r02, r12);
        this.zza.zzu = true;
        zza(new zzafl(this, r6));
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzagv r52) {
        int r02 = this.zza.zza;
        if (r02 != 3) goto L5;
        boolean r12 = true;
    L6:
        I.i("Unexpected response type " + r02, r12);
        zzaff r03 = this.zza;
        r03.zzl = r52;
        zzaff.zza(r03);
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza() {
        int r02 = this.zza.zza;
        if (r02 != 5) goto L5;
        boolean r12 = true;
    L6:
        I.i("Unexpected response type " + r02, r12);
        zzaff.zza(this.zza);
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzaap r42) {
        zza(r42.zza(), r42.zzb(), r42.zzc(), r42.zzd());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzaas r22) {
        zzaff r02 = this.zza;
        r02.zzq = r22;
        r02.zza(h.V("REQUIRES_SECOND_FACTOR_AUTH"));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(Status r52, r r6) {
        int r02 = this.zza.zza;
        if (r02 != 2) goto L5;
        boolean r12 = true;
    L6:
        I.i("Unexpected response type " + r02, r12);
        zza(r52, r6, null, null);
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzahr r22) {
        zzaff r02 = this.zza;
        r02.zzs = r22;
        zzaff.zza(r02);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzahs r22) {
        zzaff r02 = this.zza;
        r02.zzr = r22;
        zzaff.zza(r02);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzahv r52, zzahk r6) {
        int r02 = this.zza.zza;
        if (r02 != 2) goto L5;
        boolean r12 = true;
    L6:
        I.i("Unexpected response type: " + r02, r12);
        zzaff r03 = this.zza;
        r03.zzj = r52;
        r03.zzk = r6;
        zzaff.zza(r03);
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzaif r52) {
        int r02 = this.zza.zza;
        if (r02 != 4) goto L5;
        boolean r12 = true;
    L6:
        I.i("Unexpected response type " + r02, r12);
        zzaff r03 = this.zza;
        r03.zzm = r52;
        zzaff.zza(r03);
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzaig r12) {
        zzaff.zza(this.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzair r22) {
        zzaff r02 = this.zza;
        r02.zzt = r22;
        zzaff.zza(r02);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(zzahv r52) {
        int r02 = this.zza.zza;
        boolean r12 = true;
        if (r02 == 1) goto L6;
        r12 = false;
    L6:
        I.i("Unexpected response type: " + r02, r12);
        zzaff r03 = this.zza;
        r03.zzj = r52;
        zzaff.zza(r03);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaem
    public final void zza(r r6) {
        int r02 = this.zza.zza;
        if (r02 != 8) goto L5;
        boolean r12 = true;
    L6:
        I.i("Unexpected response type " + r02, r12);
        this.zza.zzu = true;
        zza(new zzafi(this, r6));
        return;
    L5:
        r12 = false;
        goto L6
    }
}
