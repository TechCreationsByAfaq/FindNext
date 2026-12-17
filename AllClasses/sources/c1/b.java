package C1;

import android.os.Parcel;
import android.os.Parcelable;
import o.d1;
import o.p1;

/* loaded from: classes.dex */
public final class b implements Parcelable.ClassLoaderCreator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f889a;

    public /* synthetic */ b(int r12) {
        this.f889a = r12;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel r22, ClassLoader r32) {
        switch(this.f889a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return new p1(r22, r32);
    L7:
        return new d1(r22, r32);
    L9:
        if (r22.readParcelable(r32) != null) goto L13;
        return c.f890b;
    L13:
        throw new IllegalStateException("superState must be null");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r22) {
        switch(this.f889a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return new p1[r22];
    L7:
        return new d1[r22];
    L9:
        return new c[r22];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r32) {
        switch(this.f889a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return new p1(r32, null);
    L7:
        return new d1(r32, null);
    L9:
        if (r32.readParcelable(null) != null) goto L13;
        return c.f890b;
    L13:
        throw new IllegalStateException("superState must be null");
    }
}
