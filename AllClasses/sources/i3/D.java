package i3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzah;
import com.google.android.gms.internal.p002firebaseauthapi.zzak;
import org.json.JSONArray;
import org.json.JSONObject;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class D extends AbstractC1960a {
    public static final Parcelable.Creator<D> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12545a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12546b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12547c;

    static {
        CREATOR = new S4.c(22);
    }

    public D(String r12, String r22, String r32) {
        this.f12545a = r12;
        this.f12546b = r22;
        this.f12547c = r32;
    }

    public static zzah b(JSONArray r7) {
        if (r7 == null) goto L13;
        if (r7.length() == 0) goto L13;
        zzak r02 = zzah.zzf();
        int r12 = 0;
    L8:
        if (r12 >= r7.length()) goto L11;
        JSONObject r22 = r7.getJSONObject(r12);
        r02.zza(new D(r22.getString("credentialId"), r22.getString("name"), r22.getString("displayName")));
        r12 = r12 + 1;
        goto L8
    L11:
        return r02.zza();
    L13:
        return zzah.zzg();
    }

    public static final D d(JSONObject r42) {
        return new D(r42.getString("credentialId"), r42.getString("name"), r42.getString("displayName"));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f12545a, false);
        AbstractC1812s.m(r42, 2, this.f12546b, false);
        AbstractC1812s.m(r42, 3, this.f12547c, false);
        AbstractC1812s.t(r53, r42);
    }
}
