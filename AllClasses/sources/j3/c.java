package j3;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzaao;
import i3.A;
import org.json.JSONException;
import org.json.JSONObject;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class c extends AbstractC1960a implements A {
    public static final Parcelable.Creator<c> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public String f12724a;

    /* renamed from: b, reason: collision with root package name */
    public String f12725b;

    /* renamed from: c, reason: collision with root package name */
    public String f12726c;

    /* renamed from: d, reason: collision with root package name */
    public String f12727d;

    /* renamed from: e, reason: collision with root package name */
    public String f12728e;

    /* renamed from: f, reason: collision with root package name */
    public String f12729f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f12730l;

    /* renamed from: m, reason: collision with root package name */
    public String f12731m;

    static {
        CREATOR = new b(0);
    }

    public c(String r12, String r22, String r32, String r42, String r52, String r6, boolean r7, String r8) {
        this.f12724a = r12;
        this.f12725b = r22;
        this.f12728e = r32;
        this.f12729f = r42;
        this.f12726c = r52;
        this.f12727d = r6;
        if (TextUtils.isEmpty(r6) == true) goto L5;
        Uri.parse(r6);
    L5:
        this.f12730l = r7;
        this.f12731m = r8;
    }

    public static c b(String r10) {
        JSONObject r02 = new JSONObject(r10);     // Catch: JSONException -> L4
        return new c(r02.optString("userId"), r02.optString("providerId"), r02.optString("email"), r02.optString("phoneNumber"), r02.optString("displayName"), r02.optString("photoUrl"), r02.optBoolean("isEmailVerified"), r02.optString("rawUserInfo"));
    L4:
        e = move-exception;
        Log.d("DefaultAuthUserInfo", "Failed to unpack UserInfo from JSON");
        throw new zzaao(e);
    }

    @Override // i3.A
    public final String a() {
        return this.f12725b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f12724a, false);
        AbstractC1812s.m(r52, 2, this.f12725b, false);
        AbstractC1812s.m(r52, 3, this.f12726c, false);
        AbstractC1812s.m(r52, 4, this.f12727d, false);
        AbstractC1812s.m(r52, 5, this.f12728e, false);
        AbstractC1812s.m(r52, 6, this.f12729f, false);
        AbstractC1812s.r(r52, 7, 4);
        r52.writeInt(this.f12730l ? 1 : 0);
        AbstractC1812s.m(r52, 8, this.f12731m, false);
        AbstractC1812s.t(r62, r52);
    }

    public final String zzb() {
        JSONObject r02 = new JSONObject();
        r02.putOpt("userId", this.f12724a);     // Catch: JSONException -> L5
        r02.putOpt("providerId", this.f12725b);     // Catch: JSONException -> L5
        r02.putOpt("displayName", this.f12726c);     // Catch: JSONException -> L5
        r02.putOpt("photoUrl", this.f12727d);     // Catch: JSONException -> L5
        r02.putOpt("email", this.f12728e);     // Catch: JSONException -> L5
        r02.putOpt("phoneNumber", this.f12729f);     // Catch: JSONException -> L5
        r02.putOpt("isEmailVerified", Boolean.valueOf(this.f12730l));     // Catch: JSONException -> L5
        r02.putOpt("rawUserInfo", this.f12731m);     // Catch: JSONException -> L5
        return r02.toString();
    L5:
        e = move-exception;
        Log.d("DefaultAuthUserInfo", "Failed to jsonify this object");
        throw new zzaao(e);
    }
}
