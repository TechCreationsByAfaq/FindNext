package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.I;
import org.json.JSONException;
import org.json.JSONObject;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public class zzahv extends AbstractC1960a implements zzaez<zzahv> {
    public static final Parcelable.Creator<zzahv> CREATOR = null;
    private static final String zza = "zzahv";
    private String zzb;
    private String zzc;
    private Long zzd;
    private String zze;
    private Long zzf;

    static {
        CREATOR = new zzahu();
    }

    public zzahv() {
        this.zzf = Long.valueOf(System.currentTimeMillis());
    }

    private final zzahv zzd(String r52) {
        JSONObject r02 = new JSONObject(r52);     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzb = e.a(r02.optString("refresh_token"));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzc = e.a(r02.optString("access_token"));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzd = Long.valueOf(r02.optLong("expires_in", 0));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zze = e.a(r02.optString("token_type"));     // Catch: NullPointerException -> L4 Throwable -> L6
        this.zzf = Long.valueOf(System.currentTimeMillis());     // Catch: NullPointerException -> L4 Throwable -> L6
        return this;
    L6:
        e = move-exception;
        throw zzajk.zza(e, zza, r52);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 2, this.zzb, false);
        AbstractC1812s.m(r42, 3, this.zzc, false);
        AbstractC1812s.k(r42, 4, Long.valueOf(zza()));
        AbstractC1812s.m(r42, 5, this.zze, false);
        Long r02 = this.zzf;
        r02.getClass();
        AbstractC1812s.k(r42, 6, r02);
        AbstractC1812s.t(r53, r42);
    }

    public final long zza() {
        Long r02 = this.zzd;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return r02.longValue();
    }

    public final long zzb() {
        return this.zzf.longValue();
    }

    public final String zzc() {
        return this.zzc;
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        JSONObject r02 = new JSONObject();
        r02.put("refresh_token", this.zzb);     // Catch: JSONException -> L5
        r02.put("access_token", this.zzc);     // Catch: JSONException -> L5
        r02.put("expires_in", this.zzd);     // Catch: JSONException -> L5
        r02.put("token_type", this.zze);     // Catch: JSONException -> L5
        r02.put("issued_at", this.zzf);     // Catch: JSONException -> L5
        return r02.toString();
    L5:
        e = move-exception;
        Log.d(zza, "Failed to convert GetTokenResponse to JSON");
        throw new zzaao(e);
    }

    public final boolean zzg() {
        long r02 = this.zzf.longValue();
        long r22 = (this.zzd.longValue() * 1000) + r02;
        if ((System.currentTimeMillis() + 300000) >= r22) goto L6;
        return true;
    L6:
        return false;
    }

    public static zzahv zzb(String r52) {
        JSONObject r02 = new JSONObject(r52);     // Catch: JSONException -> L4
        zzahv r53 = new zzahv();     // Catch: JSONException -> L4
        r53.zzb = r02.optString("refresh_token", null);     // Catch: JSONException -> L4
        r53.zzc = r02.optString("access_token", null);     // Catch: JSONException -> L4
        r53.zzd = Long.valueOf(r02.optLong("expires_in"));     // Catch: JSONException -> L4
        r53.zze = r02.optString("token_type", null);     // Catch: JSONException -> L4
        r53.zzf = Long.valueOf(r02.optLong("issued_at"));     // Catch: JSONException -> L4
        return r53;
    L4:
        e = move-exception;
        Log.d(zza, "Failed to read GetTokenResponse from JSONObject");
        throw new zzaao(e);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzd(r12);
    }

    public final void zzc(String r12) {
        I.e(r12);
        this.zzb = r12;
    }

    public zzahv(String r12, String r22, Long r32, String r42, Long r52) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        this.zze = r42;
        this.zzf = r52;
    }

    public final String zzd() {
        return this.zzb;
    }

    public zzahv(String r9, String r10, Long r11, String r12) {
        this(r9, r10, r11, r12, Long.valueOf(System.currentTimeMillis()));
    }
}
