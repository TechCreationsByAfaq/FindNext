package androidx.versionedparcelable;

import Z1.b;
import Z1.c;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final c f9426a;

    static {
        CREATOR = new S4.c(7);
    }

    public ParcelImpl(Parcel r22) {
        this.f9426a = new b(r22).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        new b(r12).i(this.f9426a);
    }
}
