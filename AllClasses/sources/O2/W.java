package O2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public enum W extends Enum implements Parcelable {
    public static final Parcelable.Creator<W> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ W[] f4511b = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f4512a;

    static {
        f4511b = new W[]{new W("USER_VERIFICATION_REQUIRED", 0, "required"), new W("USER_VERIFICATION_PREFERRED", 1, "preferred"), new W("USER_VERIFICATION_DISCOURAGED", 2, "discouraged")};
        CREATOR = new U(8);
    }

    W(String r12, int r22, String r32) {
        this.f4512a = r32;
    }

    public static W a(String r52) {
        W[] r02 = values();
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L9;
        W r32 = r02[r22];
        if (r52.equals(r32.f4512a) == true) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L9:
        throw new V(f5.f.s("User verification requirement ", r52, " not supported"));
    }

    public static W[] values() {
        return (W[]) f4511b.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f4512a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeString(this.f4512a);
    }
}
