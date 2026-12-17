package P2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public enum a extends Enum implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final a f5569b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a[] f5570c = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f5571a;

    static {
        a r02 = new a("ABSENT", 0, 0);
        a r12 = new a("STRING", 1, 1);
        f5569b = r12;
        f5570c = new a[]{r02, r12, new a("OBJECT", 2, 2)};
        CREATOR = new i(0);
    }

    a(String r12, int r22, int r32) {
        this.f5571a = r32;
    }

    public static a valueOf(String r12) {
        return (a) Enum.valueOf(a.class, r12);
    }

    public static a[] values() {
        return (a[]) f5570c.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeInt(this.f5571a);
    }
}
