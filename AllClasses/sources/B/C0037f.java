package B;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: B.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0037f implements Parcelable {
    public static final Parcelable.Creator<C0037f> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f339a;

    static {
        CREATOR = new C0036e();
    }

    public C0037f(int r12) {
        this.f339a = r12;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C0037f) == true) goto L9;
        return false;
    L9:
        if (this.f339a == ((C0037f) r42).f339a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f339a;
    }

    public final String toString() {
        return S0.r.t(new StringBuilder("DefaultLazyKey(index="), this.f339a, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeInt(this.f339a);
    }
}
