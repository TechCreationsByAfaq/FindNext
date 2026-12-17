package c3;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0800l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r42) {
        kotlin.jvm.internal.l.g(r42, "source");
        long r12 = r42.readLong();
        return new C0803o(r42.readInt(), r12);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r12) {
        return new C0803o[r12];
    }
}
