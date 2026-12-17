package S;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Z implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6403a;

    public /* synthetic */ Z(int r12) {
        this.f6403a = r12;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r42) {
        switch(this.f6403a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return new C0463c0(r42.readLong());
    L7:
        return new C0461b0(r42.readInt());
    L9:
        return new C0459a0(r42.readFloat());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r22) {
        switch(this.f6403a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return new C0463c0[r22];
    L7:
        return new C0461b0[r22];
    L9:
        return new C0459a0[r22];
    }
}
