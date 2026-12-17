package O2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public enum I extends Enum implements Parcelable {
    public static final Parcelable.Creator<I> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final I f4494b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ I[] f4495c = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f4496a;

    static {
        I r02 = new I("RESIDENT_KEY_DISCOURAGED", 0, "discouraged");
        I r22 = new I("RESIDENT_KEY_PREFERRED", 1, "preferred");
        I r42 = new I("RESIDENT_KEY_REQUIRED", 2, "required");
        f4494b = r42;
        f4495c = new I[]{r02, r22, r42};
        CREATOR = new U(4);
    }

    I(String r12, int r22, String r32) {
        this.f4496a = r32;
    }

    public static I a(String r52) {
        I[] r02 = values();
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L9;
        I r32 = r02[r22];
        if (r52.equals(r32.f4496a) == true) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L9:
        throw new H(f5.f.s("Resident key requirement ", r52, " not supported"));
    }

    public static I valueOf(String r12) {
        return (I) Enum.valueOf(I.class, r12);
    }

    public static I[] values() {
        return (I[]) f4495c.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f4496a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeString(this.f4496a);
    }
}
