package x1;

import A.AbstractC0028w;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import t2.s;

/* loaded from: classes.dex */
public final class k extends View.BaseSavedState {
    public static final Parcelable.Creator<k> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public int f16819a;

    static {
        CREATOR = new s(5);
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("HorizontalScrollView.SavedState{");
        r02.append(Integer.toHexString(System.identityHashCode(this)));
        r02.append(" scrollPosition=");
        return AbstractC0028w.p(r02, this.f16819a, "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        super.writeToParcel(r12, r22);
        r12.writeInt(this.f16819a);
    }
}
