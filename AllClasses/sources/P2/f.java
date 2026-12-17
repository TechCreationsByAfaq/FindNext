package P2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public enum f extends Enum implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final f f5579b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f[] f5580c = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f5581a;

    static {
        f r02 = new f("UNKNOWN", 0, "UNKNOWN");
        f5579b = r02;
        f5580c = new f[]{r02, new f("V1", 1, "U2F_V1"), new f("V2", 2, "U2F_V2")};
        CREATOR = new i(3);
    }

    f(String r12, int r22, String r32) {
        this.f5581a = r32;
    }

    public static f a(String r52) {
        if (r52 == null) goto L4;
        f[] r02 = values();
        int r12 = r02.length;
        int r22 = 0;
    L6:
        if (r22 >= r12) goto L12;
        f r32 = r02[r22];
        if (r52.equals(r32.f5581a) == true) goto L9;
        r22 = r22 + 1;
        goto L6
    L9:
        return r32;
    L12:
        throw new e(f5.f.s("Protocol version ", r52, " not supported"));
    L4:
        return f5579b;
    }

    public static f valueOf(String r12) {
        return (f) Enum.valueOf(f.class, r12);
    }

    public static f[] values() {
        return (f[]) f5580c.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f5581a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeString(this.f5581a);
    }
}
