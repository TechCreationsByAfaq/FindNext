package O2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public enum J extends Enum implements Parcelable {
    public static final Parcelable.Creator<J> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ J[] f4497b = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f4498a;

    static {
        f4497b = new J[]{new J("PRESENT", 0, "present"), new J("SUPPORTED", 1, "supported"), new J("NOT_SUPPORTED", 2, "not-supported")};
        CREATOR = new U(5);
    }

    J(String r12, int r22, String r32) {
        this.f4498a = r32;
    }

    public static J a(String r52) {
        J[] r02 = values();
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L9;
        J r32 = r02[r22];
        if (r52.equals(r32.f4498a) == true) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L9:
        throw new K(f5.f.s("TokenBindingStatus ", r52, " not supported"));
    }

    public static J valueOf(String r12) {
        return (J) Enum.valueOf(J.class, r12);
    }

    public static J[] values() {
        return (J[]) f4497b.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f4498a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeString(this.f4498a);
    }
}
