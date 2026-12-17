package j3;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONObject;
import v.AbstractC1812s;
import y2.InterfaceC1961b;

/* loaded from: classes.dex */
public final class f implements InterfaceC1961b {
    public static final Parcelable.Creator<f> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f12745a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12746b;

    static {
        CREATOR = new b(2);
    }

    public f(long r12, long r32) {
        this.f12745a = r12;
        this.f12746b = r32;
    }

    public static f a(JSONObject r52) {
        if (r52 != null) goto L8;
        return null;
    L8:
        return new f(r52.getLong("lastSignInTimestamp"), r52.getLong("creationTimestamp"));
    L7:
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 8);
        r52.writeLong(this.f12745a);
        AbstractC1812s.r(r52, 2, 8);
        r52.writeLong(this.f12746b);
        AbstractC1812s.t(r62, r52);
    }
}
