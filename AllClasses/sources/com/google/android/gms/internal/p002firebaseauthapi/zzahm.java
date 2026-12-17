package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import i3.C1200a;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzahm implements zzafa {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private C1200a zze;
    private String zzf;
    private String zzg;

    public zzahm(int r12) {
        this.zza = zza(r12);
    }

    public static zzahm zza(C1200a r9, String r10, String r11) {
        I.e(r10);
        I.e(r11);
        I.g(r9);
        return new zzahm(7, r9, null, r11, r10, null, null);
    }

    public final C1200a zzb() {
        return this.zze;
    }

    public final zzahm zzc(String r12) {
        this.zzf = r12;
        return this;
    }

    public final zzahm zzd(String r12) {
        I.e(r12);
        this.zzd = r12;
        return this;
    }

    public final zzahm zzb(String r12) {
        I.e(r12);
        this.zzb = r12;
        return this;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zzd;
    }

    private zzahm(int r12, C1200a r22, String r32, String r42, String r52, String r6, String r7) {
        this.zza = zza(7);
        I.g(r22);
        this.zze = r22;
        this.zzb = null;
        this.zzc = r42;
        this.zzd = r52;
        this.zzf = null;
        this.zzg = null;
    }

    public final zzahm zza(C1200a r12) {
        I.g(r12);
        this.zze = r12;
        return this;
    }

    public final zzahm zza(String r12) {
        this.zzg = r12;
        return this;
    }

    private static String zza(int r12) {
        if (r12 != 1) goto L5;
        return "PASSWORD_RESET";
    L5:
        if (r12 != 4) goto L7;
        return "VERIFY_EMAIL";
    L7:
        if (r12 != 6) goto L9;
        return "EMAIL_SIGNIN";
    L9:
        if (r12 == 7) goto L12;
        return "REQUEST_TYPE_UNSET_ENUM_VALUE";
    L12:
        return "VERIFY_AND_CHANGE_EMAIL";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        int r02 = 1;
        JSONObject r22 = new JSONObject();
        String r32 = this.zza;
        r32.getClass();
        char r42 = 65535;
        switch(r32.hashCode()) {
            case -1452371317: goto L18;
            case -1341836234: goto L14;
            case -1099157829: goto L10;
            case 870738373: goto L6;
            default: goto L21;
        };
    L21:
        switch(r42) {
            case 0: goto L26;
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            default: goto L22;
        };
    L22:
        r02 = 0;
        goto L26
    L23:
        r02 = 6;
        goto L26
    L24:
        r02 = 7;
        goto L26
    L25:
        r02 = 4;
    L26:
        r22.put("requestType", r02);
        String r03 = this.zzb;
        if (r03 == null) goto L29;
        r22.put("email", r03);
    L29:
        String r04 = this.zzc;
        if (r04 == null) goto L32;
        r22.put("newEmail", r04);
    L32:
        String r05 = this.zzd;
        if (r05 == null) goto L35;
        r22.put("idToken", r05);
    L35:
        C1200a r06 = this.zze;
        if (r06 == null) goto L58;
        r22.put("androidInstallApp", r06.f12571e);
        r22.put("canHandleCodeInApp", this.zze.f12573l);
        String r07 = this.zze.f12567a;
        if (r07 == null) goto L40;
        r22.put("continueUrl", r07);
    L40:
        String r08 = this.zze.f12568b;
        if (r08 == null) goto L43;
        r22.put("iosBundleId", r08);
    L43:
        String r09 = this.zze.f12569c;
        if (r09 == null) goto L46;
        r22.put("iosAppStoreId", r09);
    L46:
        String r010 = this.zze.f12570d;
        if (r010 == null) goto L49;
        r22.put("androidPackageName", r010);
    L49:
        String r011 = this.zze.f12572f;
        if (r011 == null) goto L52;
        r22.put("androidMinimumVersion", r011);
    L52:
        String r012 = this.zze.f12576o;
        if (r012 == null) goto L55;
        r22.put("dynamicLinkDomain", r012);
    L55:
        String r013 = this.zze.f12577p;
        if (r013 == null) goto L58;
        r22.put("linkDomain", r013);
    L58:
        String r014 = this.zzf;
        if (r014 == null) goto L61;
        r22.put("tenantId", r014);
    L61:
        String r015 = this.zzg;
        if (r015 == null) goto L64;
        zzajk.zza(r22, "captchaResp", r015);
    L66:
        return r22.toString();
    L64:
        zzajk.zza(r22);
        goto L66
    L6:
        if (r32.equals("EMAIL_SIGNIN") == false) goto L21;
        r42 = 3;
        goto L21
    L10:
        if (r32.equals("VERIFY_AND_CHANGE_EMAIL") == false) goto L21;
        r42 = 2;
        goto L21
    L14:
        if (r32.equals("VERIFY_EMAIL") == false) goto L21;
        r42 = 1;
        goto L21
    L18:
        if (r32.equals("PASSWORD_RESET") == false) goto L21;
        r42 = 0;
        goto L21
    }
}
