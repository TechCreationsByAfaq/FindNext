package o;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class d1 extends C1.c {
    public static final Parcelable.Creator<d1> CREATOR = null;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13777c;

    static {
        CREATOR = new C1.b(1);
    }

    public d1(Parcel r12, ClassLoader r22) {
        super(r12, r22);
        this.f13777c = ((Boolean) r12.readValue(null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f13777c + "}";
    }

    @Override // C1.c, android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        super.writeToParcel(r12, r22);
        r12.writeValue(Boolean.valueOf(this.f13777c));
    }
}
