package o;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* renamed from: o.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1421O extends View.BaseSavedState {
    public static final Parcelable.Creator<C1421O> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public boolean f13722a;

    static {
        CREATOR = new i3.E(3);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        super.writeToParcel(r12, r22);
        r12.writeByte(this.f13722a ? 1 : 0);
    }
}
