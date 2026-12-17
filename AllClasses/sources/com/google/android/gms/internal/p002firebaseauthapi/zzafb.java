package com.google.android.gms.internal.p002firebaseauthapi;

import S0.r;
import android.text.TextUtils;
import android.util.Log;
import c3.C0794f;
import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
public final class zzafb extends zzaft implements zzagn {
    private zzaev zza;
    private zzaey zzb;
    private zzafy zzc;
    private final zzafc zzd;
    private final C0794f zze;
    private String zzf;
    private zzafe zzg;

    public zzafb(C0794f r8, zzafc r9) {
        this(r8, r9, null, null, null, null);
    }

    private final zzafe zzb() {
        if (this.zzg != null) goto L6;
        this.zzg = new zzafe(this.zze, this.zzd.zzb());
    L6:
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzags r42, zzafv<zzagv> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/createAuthUri", this.zzf), r42, r52, zzagv.class, r02.zza);
    }

    private zzafb(C0794f r12, zzafc r22, zzafy r32, zzaev r42, zzaey r52, zzaew r6) {
        this.zze = r12;
        r12.a();
        this.zzf = r12.f9839c.f9850a;
        r12.a();
        I.g(r22);
        this.zzd = r22;
        zza(null, null, null, null);
        zzagl.zza(this.zzf, this);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzagu r42, zzafv<Void> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/deleteAccount", this.zzf), r42, r52, Void.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzagx r42, zzafv<zzagw> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/emailLinkSignin", this.zzf), r42, r52, zzagw.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzagz r42, zzafv<zzagy> r52) {
        I.g(r42);
        I.g(r52);
        zzaey r02 = this.zzb;
        zzaey.zza(r02.zza("/accounts/mfaEnrollment:finalize", this.zzf), r42, r52, zzagy.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzahb r42, zzafv<zzaha> r52) {
        I.g(r42);
        I.g(r52);
        zzaey r02 = this.zzb;
        zzaey.zza(r02.zza("/accounts/mfaSignIn:finalize", this.zzf), r42, r52, zzaha.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzahj r42, zzafv<zzahv> r52) {
        I.g(r42);
        I.g(r52);
        zzafy r02 = this.zzc;
        zzafu.zza(r02.zza("/token", this.zzf), r42, r52, zzahv.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzahi r42, zzafv<zzahl> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/getAccountInfo", this.zzf), r42, r52, zzahl.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzahm r42, zzafv<zzahp> r52) {
        I.g(r42);
        I.g(r52);
        if (r42.zzb() == null) goto L5;
        zzb().zzb(r42.zzb().f12574m);
    L5:
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/getOobConfirmationCode", this.zzf), r42, r52, zzahp.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzaho r32, zzafv<zzahr> r42) {
        I.g(r32);
        I.g(r42);
        zzaev r33 = this.zza;
        zzafu.zza(r33.zza("/getRecaptchaParam", this.zzf), r42, zzahr.class, r33.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzaht r6, zzafv<zzahs> r7) {
        I.g(r6);
        I.g(r7);
        zzaey r02 = this.zzb;
        String r12 = r02.zza("/recaptchaConfig", this.zzf) + "&clientType=" + r6.zzb() + "&version=" + r6.zzc();
        if (zzac.zzc(r6.zzd()) == true) goto L5;
        r12 = r.r(r12, "&tenantId=", r6.zzd());
    L5:
        zzafu.zza(r12, r7, zzahs.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzagn
    public final void zza() {
        zza(null, null, null, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzaic r42, zzafv<zzaif> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/resetPassword", this.zzf), r42, r52, zzaif.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzaie r42, zzafv<zzaig> r52) {
        I.g(r42);
        I.g(r52);
        zzaey r02 = this.zzb;
        zzaey.zza(r02.zza("/accounts:revokeToken", this.zzf), r42, r52, zzaig.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzaij r42, zzafv<zzaii> r52) {
        I.g(r42);
        I.g(r52);
        if (TextUtils.isEmpty(r42.zzc()) == true) goto L5;
        zzb().zzb(r42.zzc());
    L5:
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/sendVerificationCode", this.zzf), r42, r52, zzaii.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzail r42, zzafv<zzaik> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/setAccountInfo", this.zzf), r42, r52, zzaik.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(String r22, zzafv<Void> r32) {
        I.g(r32);
        zzb().zza(r22);
        r32.zza(null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzaim r42, zzafv<zzaip> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/signupNewUser", this.zzf), r42, r52, zzaip.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzaio r42, zzafv<zzair> r52) {
        I.g(r42);
        I.g(r52);
        if ((r42 instanceof zzais) == false) goto L7;
        zzais r02 = (zzais) r42;
        if (TextUtils.isEmpty(r02.zzb()) == true) goto L7;
        zzb().zzb(r02.zzb());
    L7:
        zzaey r03 = this.zzb;
        zzaey.zza(r03.zza("/accounts/mfaEnrollment:start", this.zzf), r42, r52, zzair.class, r03.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzaiq r42, zzafv<zzait> r52) {
        I.g(r42);
        I.g(r52);
        if (TextUtils.isEmpty(r42.zzb()) == true) goto L5;
        zzb().zzb(r42.zzb());
    L5:
        zzaey r02 = this.zzb;
        zzaey.zza(r02.zza("/accounts/mfaSignIn:start", this.zzf), r42, r52, zzait.class, r02.zza);
    }

    private final void zza(zzafy r12, zzaev r22, zzaey r32, zzaew r42) {
        this.zzc = null;
        this.zza = null;
        this.zzb = null;
        String r13 = zzagi.zza("firebear.secureToken");
        if (TextUtils.isEmpty(r13) == false) goto L5;
        r13 = zzagl.zzd(this.zzf);
    L7:
        if (this.zzc != null) goto L9;
        this.zzc = new zzafy(r13, zzb());
    L9:
        String r14 = zzagi.zza("firebear.identityToolkit");
        if (TextUtils.isEmpty(r14) == false) goto L12;
        r14 = zzagl.zzb(this.zzf);
    L14:
        if (this.zza != null) goto L16;
        this.zza = new zzaev(r14, zzb());
    L16:
        String r15 = zzagi.zza("firebear.identityToolkitV2");
        if (TextUtils.isEmpty(r15) == false) goto L19;
        r15 = zzagl.zzc(this.zzf);
    L21:
        if (this.zzb != null) goto L24;
        this.zzb = new zzaey(r15, zzb());
        return;
    L24:
        return;
    L19:
        Log.e("LocalClient", "Found hermetic configuration for identityToolkitV2 URL: " + r15);
        goto L21
    L12:
        Log.e("LocalClient", "Found hermetic configuration for identityToolkit URL: " + r14);
        goto L14
    L5:
        Log.e("LocalClient", "Found hermetic configuration for secureToken URL: " + r13);
        goto L7
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzajb r42, zzafv<zzajd> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/verifyAssertion", this.zzf), r42, r52, zzajd.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzajc r42, zzafv<zzajf> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/verifyCustomToken", this.zzf), r42, r52, zzajf.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzaje r42, zzafv<zzajh> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/verifyPassword", this.zzf), r42, r52, zzajh.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzajg r42, zzafv<zzajj> r52) {
        I.g(r42);
        I.g(r52);
        zzaev r02 = this.zza;
        zzafu.zza(r02.zza("/verifyPhoneNumber", this.zzf), r42, r52, zzajj.class, r02.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaft
    public final void zza(zzaji r42, zzafv<zzajl> r52) {
        I.g(r42);
        I.g(r52);
        zzaey r02 = this.zzb;
        zzaey.zza(r02.zza("/accounts/mfaEnrollment:withdraw", this.zzf), r42, r52, zzajl.class, r02.zza);
    }
}
