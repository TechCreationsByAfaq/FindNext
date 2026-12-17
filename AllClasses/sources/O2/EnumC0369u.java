package O2;

import A.AbstractC0028w;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* renamed from: O2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0369u extends Enum implements Parcelable {
    public static final Parcelable.Creator<EnumC0369u> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC0369u[] f4568b = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f4569a;

    static {
        f4568b = new EnumC0369u[]{new EnumC0369u("NOT_SUPPORTED_ERR", 0, 9), new EnumC0369u("INVALID_STATE_ERR", 1, 11), new EnumC0369u("SECURITY_ERR", 2, 18), new EnumC0369u("NETWORK_ERR", 3, 19), new EnumC0369u("ABORT_ERR", 4, 20), new EnumC0369u("TIMEOUT_ERR", 5, 23), new EnumC0369u("ENCODING_ERR", 6, 27), new EnumC0369u("UNKNOWN_ERR", 7, 28), new EnumC0369u("CONSTRAINT_ERR", 8, 29), new EnumC0369u("DATA_ERR", 9, 30), new EnumC0369u("NOT_ALLOWED_ERR", 10, 35), new EnumC0369u("ATTESTATION_NOT_PRIVATE_ERR", 11, 36)};
        CREATOR = new U(27);
    }

    EnumC0369u(String r12, int r22, int r32) {
        this.f4569a = r32;
    }

    public static EnumC0369u a(int r52) {
        EnumC0369u[] r02 = values();
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        EnumC0369u r32 = r02[r22];
        if (r52 == r32.f4569a) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L8:
        Locale r13 = Locale.US;
        throw new C0368t(AbstractC0028w.o("Error code ", r52, " is not supported"));
    }

    public static EnumC0369u valueOf(String r12) {
        return (EnumC0369u) Enum.valueOf(EnumC0369u.class, r12);
    }

    public static EnumC0369u[] values() {
        return (EnumC0369u[]) f4568b.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeInt(this.f4569a);
    }
}
