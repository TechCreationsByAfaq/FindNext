package i3;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzaao;
import com.google.android.gms.internal.p002firebaseauthapi.zzaiz;
import org.json.JSONException;
import org.json.JSONObject;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class y extends q {
    public static final Parcelable.Creator<y> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12606a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12607b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12608c;

    /* renamed from: d, reason: collision with root package name */
    public final zzaiz f12609d;

    static {
        CREATOR = new S4.c(26);
    }

    public y(String r12, String r22, long r32, zzaiz r52) {
        com.google.android.gms.common.internal.I.e(r12);
        this.f12606a = r12;
        this.f12607b = r22;
        this.f12608c = r32;
        com.google.android.gms.common.internal.I.h(r52, "totpInfo cannot be null.");
        this.f12609d = r52;
    }

    public static y f(JSONObject r8) {
        if (r8.has("enrollmentTimestamp") == false) goto L11;
        long r52 = r8.optLong("enrollmentTimestamp");
        if (r8.opt("totpInfo") == null) goto L9;
        zzaiz r7 = new zzaiz();
        return new y(r8.optString("uid"), r8.optString("displayName"), r52, r7);
    L9:
        throw new IllegalArgumentException("A totpInfo is required to build a TotpMultiFactorInfo instance.");
    L11:
        throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
    }

    @Override // i3.q
    public final String b() {
        return "totp";
    }

    @Override // i3.q
    public final JSONObject d() {
        JSONObject r02 = new JSONObject();
        r02.putOpt("factorIdKey", "totp");     // Catch: JSONException -> L5
        r02.putOpt("uid", this.f12606a);     // Catch: JSONException -> L5
        r02.putOpt("displayName", this.f12607b);     // Catch: JSONException -> L5
        r02.putOpt("enrollmentTimestamp", Long.valueOf(this.f12608c));     // Catch: JSONException -> L5
        r02.putOpt("totpInfo", this.f12609d);     // Catch: JSONException -> L5
        return r02;
    L5:
        e = move-exception;
        Log.d("TotpMultiFactorInfo", "Failed to jsonify this object");
        throw new zzaao(e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f12606a, false);
        AbstractC1812s.m(r52, 2, this.f12607b, false);
        AbstractC1812s.r(r52, 3, 8);
        r52.writeLong(this.f12608c);
        AbstractC1812s.l(r52, 4, this.f12609d, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
