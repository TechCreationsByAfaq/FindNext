package C1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final a f890b = null;

    /* renamed from: a, reason: collision with root package name */
    public final Parcelable f891a;

    static {
        f890b = new a();
        CREATOR = new b(0);
    }

    public c() {
        this.f891a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r22, int r32) {
        r22.writeParcelable(this.f891a, r32);
    }

    public c(Parcelable r22) {
        if (r22 == null) goto L11;
        if (r22 != f890b) goto L8;
        r22 = null;
    L8:
        this.f891a = r22;
        return;
    L11:
        throw new IllegalArgumentException("superState must not be null");
    }

    public c(Parcel r12, ClassLoader r22) {
        Parcelable r13 = r12.readParcelable(r22);
        if (r13 != null) goto L6;
        r13 = f890b;
    L6:
        this.f891a = r13;
    }
}
