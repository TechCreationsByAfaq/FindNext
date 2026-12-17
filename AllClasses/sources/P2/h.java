package P2;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.I;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class h extends AbstractC1960a {
    public static final Parcelable.Creator<h> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final d f5586a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5587b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5588c;

    static {
        CREATOR = new i(6);
    }

    public h(d r12, String r22, String r32) {
        I.g(r12);
        this.f5586a = r12;
        this.f5588c = r22;
        this.f5587b = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof h) == true) goto L8;
        return false;
    L8:
        h r53 = (h) r52;
        String r12 = this.f5588c;
        if (r12 != null) goto L15;
        if (r53.f5588c == null) goto L17;
        return false;
    L17:
        d r13 = r53.f5586a;
        if (this.f5586a.equals(r13) == true) goto L20;
        return false;
    L20:
        String r54 = r53.f5587b;
        String r14 = this.f5587b;
        if (r14 != null) goto L25;
        if (r54 == null) goto L27;
        return false;
    L27:
        return true;
    L25:
        if (r14.equals(r54) == true) goto L27;
        return false;
    L15:
        if (r12.equals(r53.f5588c) == true) goto L17;
        return false;
    }

    public final int hashCode() {
        int r02 = 0;
        String r12 = this.f5588c;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r22 = this.f5586a.hashCode() + ((r13 + 31) * 31);
        String r14 = this.f5587b;
        if (r14 == null) goto L11;
        r02 = r14.hashCode();
    L11:
        return (r22 * 31) + r02;
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        d r02 = this.f5586a;
        JSONObject r12 = new JSONObject();     // Catch: JSONException -> L6
        r12.put("keyHandle", Base64.encodeToString(r02.f5576b, 11));     // Catch: JSONException -> L6
        f r22 = r02.f5577c;     // Catch: JSONException -> L6
        if (r22 == f.f5579b) goto L8;
        r12.put("version", r22.f5581a);     // Catch: JSONException -> L6
    L8:
        ArrayList r03 = r02.f5578d;     // Catch: JSONException -> L6
        if (r03 == null) goto L11;
        r12.put("transports", r03.toString());     // Catch: JSONException -> L6
    L11:
        String r04 = this.f5588c;     // Catch: JSONException -> L6
        if (r04 == null) goto L14;
        r12.put("challenge", r04);     // Catch: JSONException -> L6
    L14:
        String r05 = this.f5587b;     // Catch: JSONException -> L6
        if (r05 == null) goto L17;
        r12.put("appId", r05);     // Catch: JSONException -> L6
    L17:
        return r12.toString();
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 2, this.f5586a, r6, false);
        AbstractC1812s.m(r52, 3, this.f5588c, false);
        AbstractC1812s.m(r52, 4, this.f5587b, false);
        AbstractC1812s.t(r02, r52);
    }
}
