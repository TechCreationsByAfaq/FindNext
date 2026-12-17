package O2;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: O2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0354e extends Enum implements Parcelable {
    public static final Parcelable.Creator<EnumC0354e> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC0354e[] f4526b = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f4527a;

    static {
        f4526b = new EnumC0354e[]{new EnumC0354e("NONE", 0, "none"), new EnumC0354e("INDIRECT", 1, "indirect"), new EnumC0354e("DIRECT", 2, "direct")};
        CREATOR = new U(10);
    }

    EnumC0354e(String r12, int r22, String r32) {
        this.f4527a = r32;
    }

    public static EnumC0354e a(String r52) {
        EnumC0354e[] r02 = values();
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L9;
        EnumC0354e r32 = r02[r22];
        if (r52.equals(r32.f4527a) == true) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L9:
        throw new C0353d(f5.f.s("Attestation conveyance preference ", r52, " not supported"));
    }

    public static EnumC0354e valueOf(String r12) {
        return (EnumC0354e) Enum.valueOf(EnumC0354e.class, r12);
    }

    public static EnumC0354e[] values() {
        return (EnumC0354e[]) f4526b.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f4527a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeString(this.f4527a);
    }
}
