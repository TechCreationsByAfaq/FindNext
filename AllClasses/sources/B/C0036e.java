package B;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: B.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0036e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r22) {
        return new C0037f(r22.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r12) {
        return new C0037f[r12];
    }
}
