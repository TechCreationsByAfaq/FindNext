package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.I;
import j3.x;
import org.json.JSONObject;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzajb extends AbstractC1960a implements zzafa {
    public static final Parcelable.Creator<zzajb> CREATOR = null;
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private boolean zzi;
    private boolean zzj;
    private String zzk;
    private String zzl;
    private String zzm;
    private String zzn;
    private boolean zzo;
    private String zzp;

    static {
        CREATOR = new zzaja();
    }

    public zzajb() {
        this.zzi = true;
        this.zzj = true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 2, this.zza, false);
        AbstractC1812s.m(r52, 3, this.zzb, false);
        AbstractC1812s.m(r52, 4, this.zzc, false);
        AbstractC1812s.m(r52, 5, this.zzd, false);
        AbstractC1812s.m(r52, 6, this.zze, false);
        AbstractC1812s.m(r52, 7, this.zzf, false);
        AbstractC1812s.m(r52, 8, this.zzg, false);
        AbstractC1812s.m(r52, 9, this.zzh, false);
        boolean r02 = this.zzi;
        AbstractC1812s.r(r52, 10, 4);
        r52.writeInt(r02 ? 1 : 0);
        boolean r03 = this.zzj;
        AbstractC1812s.r(r52, 11, 4);
        r52.writeInt(r03 ? 1 : 0);
        AbstractC1812s.m(r52, 12, this.zzk, false);
        AbstractC1812s.m(r52, 13, this.zzl, false);
        AbstractC1812s.m(r52, 14, this.zzm, false);
        AbstractC1812s.m(r52, 15, this.zzn, false);
        boolean r04 = this.zzo;
        AbstractC1812s.r(r52, 16, 4);
        r52.writeInt(r04 ? 1 : 0);
        AbstractC1812s.m(r52, 17, this.zzp, false);
        AbstractC1812s.t(r62, r52);
    }

    public final zzajb zza(boolean r12) {
        this.zzj = false;
        return this;
    }

    public final zzajb zzb(boolean r12) {
        this.zzo = true;
        return this;
    }

    public final zzajb zzc(boolean r12) {
        this.zzi = true;
        return this;
    }

    public final zzajb zza(String r12) {
        I.e(r12);
        this.zzb = r12;
        return this;
    }

    public final zzajb zzb(String r12) {
        this.zzn = r12;
        return this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r02 = new JSONObject();
        r02.put("autoCreate", this.zzj);
        r02.put("returnSecureToken", this.zzi);
        String r12 = this.zzb;
        if (r12 == null) goto L5;
        r02.put("idToken", r12);
    L5:
        String r13 = this.zzg;
        if (r13 == null) goto L8;
        r02.put("postBody", r13);
    L8:
        String r14 = this.zzn;
        if (r14 == null) goto L11;
        r02.put("tenantId", r14);
    L11:
        String r15 = this.zzp;
        if (r15 == null) goto L15;
        r02.put("pendingToken", r15);
    L15:
        if (TextUtils.isEmpty(this.zzl) == true) goto L18;
        r02.put("sessionId", this.zzl);
    L18:
        if (TextUtils.isEmpty(this.zzm) == true) goto L20;
        r02.put("requestUri", this.zzm);
    L23:
        r02.put("returnIdpCredential", this.zzo);
        return r02.toString();
    L20:
        String r16 = this.zza;
        if (r16 == null) goto L23;
        r02.put("requestUri", r16);
        goto L23
    }

    public zzajb(x r22, String r32) {
        I.g(r22);
        String r02 = r22.f12778a;
        I.e(r02);
        this.zzl = r02;
        I.e(r32);
        this.zzm = r32;
        String r23 = r22.f12780c;
        I.e(r23);
        this.zze = r23;
        this.zzi = true;
        this.zzg = "providerId=" + this.zze;
    }

    public zzajb(String r12, String r22, String r32, String r42, String r52, String r6, String r7, String r8, String r9) {
        this.zza = "http://localhost";
        this.zzc = r12;
        this.zzd = r22;
        this.zzh = r52;
        this.zzk = r6;
        this.zzn = r7;
        this.zzp = r8;
        this.zzi = true;
        if (TextUtils.isEmpty(r12) == true) goto L5;
    L11:
        I.e(r32);
        this.zze = r32;
        this.zzf = null;
        StringBuilder r13 = new StringBuilder();
        if (TextUtils.isEmpty(this.zzc) == true) goto L15;
        r13.append("id_token=");
        r13.append(this.zzc);
        r13.append("&");
    L15:
        if (TextUtils.isEmpty(this.zzd) == true) goto L18;
        r13.append("access_token=");
        r13.append(this.zzd);
        r13.append("&");
    L18:
        if (TextUtils.isEmpty(this.zzf) == true) goto L21;
        r13.append("identifier=");
        r13.append(this.zzf);
        r13.append("&");
    L21:
        if (TextUtils.isEmpty(this.zzh) == true) goto L24;
        r13.append("oauth_token_secret=");
        r13.append(this.zzh);
        r13.append("&");
    L24:
        if (TextUtils.isEmpty(this.zzk) == true) goto L27;
        r13.append("code=");
        r13.append(this.zzk);
        r13.append("&");
    L27:
        if (TextUtils.isEmpty(r9) == true) goto L29;
        r13.append("nonce=");
        r13.append(r9);
        r13.append("&");
    L29:
        r13.append("providerId=");
        r13.append(this.zze);
        this.zzg = r13.toString();
        this.zzj = true;
        return;
    L5:
        if (TextUtils.isEmpty(this.zzd) == false) goto L11;
        if (TextUtils.isEmpty(this.zzk) == false) goto L11;
        throw new IllegalArgumentException("idToken, accessToken and authCode cannot all be null");
    }

    public zzajb(String r32, String r42, String r52, String r6, String r7, String r8, String r9, String r10, boolean r11, boolean r12, String r13, String r14, String r15, String r16, boolean r17, String r18) {
        this.zza = r32;
        this.zzb = r42;
        this.zzc = r52;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
        this.zzj = r12;
        this.zzk = r13;
        this.zzl = r14;
        this.zzm = r15;
        this.zzn = r16;
        this.zzo = r17;
        this.zzp = r18;
    }
}
