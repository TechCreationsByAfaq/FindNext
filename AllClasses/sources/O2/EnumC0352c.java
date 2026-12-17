package O2;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: O2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0352c extends Enum implements Parcelable {
    public static final Parcelable.Creator<EnumC0352c> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC0352c[] f4523b = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f4524a;

    static {
        f4523b = new EnumC0352c[]{new EnumC0352c("PLATFORM", 0, "platform"), new EnumC0352c("CROSS_PLATFORM", 1, "cross-platform")};
        CREATOR = new B2.d(19);
    }

    EnumC0352c(String r12, int r22, String r32) {
        this.f4524a = r32;
    }

    public static EnumC0352c a(String r52) {
        EnumC0352c[] r02 = values();
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L9;
        EnumC0352c r32 = r02[r22];
        if (r52.equals(r32.f4524a) == true) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L9:
        throw new C0351b(f5.f.s("Attachment ", r52, " not supported"));
    }

    public static EnumC0352c valueOf(String r12) {
        return (EnumC0352c) Enum.valueOf(EnumC0352c.class, r12);
    }

    public static EnumC0352c[] values() {
        return (EnumC0352c[]) f4523b.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f4524a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeString(this.f4524a);
    }
}
