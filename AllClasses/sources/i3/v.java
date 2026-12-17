package i3;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzaao;
import org.json.JSONException;
import org.json.JSONObject;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class v extends q {
    public static final Parcelable.Creator<v> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12601a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12602b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12603c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12604d;

    static {
        CREATOR = new S4.c(24);
    }

    public v(String r12, String r22, long r32, String r52) {
        com.google.android.gms.common.internal.I.e(r12);
        this.f12601a = r12;
        this.f12602b = r22;
        this.f12603c = r32;
        com.google.android.gms.common.internal.I.e(r52);
        this.f12604d = r52;
    }

    public static v f(JSONObject r8) {
        if (r8.has("enrollmentTimestamp") == false) goto L7;
        return new v(r8.optString("uid"), r8.optString("displayName"), r8.optLong("enrollmentTimestamp"), r8.optString("phoneNumber"));
    L7:
        throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a PhoneMultiFactorInfo instance.");
    }

    @Override // i3.q
    public final String b() {
        return "phone";
    }

    @Override // i3.q
    public final JSONObject d() {
        JSONObject r02 = new JSONObject();
        r02.putOpt("factorIdKey", "phone");     // Catch: JSONException -> L5
        r02.putOpt("uid", this.f12601a);     // Catch: JSONException -> L5
        r02.putOpt("displayName", this.f12602b);     // Catch: JSONException -> L5
        r02.putOpt("enrollmentTimestamp", Long.valueOf(this.f12603c));     // Catch: JSONException -> L5
        r02.putOpt("phoneNumber", this.f12604d);     // Catch: JSONException -> L5
        return r02;
    L5:
        e = move-exception;
        Log.d("PhoneMultiFactorInfo", "Failed to jsonify this object");
        throw new zzaao(e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f12601a, false);
        AbstractC1812s.m(r42, 2, this.f12602b, false);
        AbstractC1812s.r(r42, 3, 8);
        r42.writeLong(this.f12603c);
        AbstractC1812s.m(r42, 4, this.f12604d, false);
        AbstractC1812s.t(r53, r42);
    }
}
