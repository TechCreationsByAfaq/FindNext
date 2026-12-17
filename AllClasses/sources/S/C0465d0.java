package S;

import A.AbstractC0028w;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: S.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0465d0 implements Parcelable.ClassLoaderCreator {
    public static C0467e0 a(Parcel r22, ClassLoader r32) {
        if (r32 != null) goto L4;
        r32 = C0465d0.class.getClassLoader();
    L4:
        Object r33 = r22.readValue(r32);
        int r23 = r22.readInt();
        if (r23 != 0) goto L7;
        Q r24 = Q.f6393c;
    L16:
        return new C0467e0(r33, r24);
    L7:
        if (r23 != 1) goto L9;
        r24 = Q.f6396f;
        goto L16
    L9:
        if (r23 != 2) goto L12;
        r24 = Q.f6394d;
        goto L16
    L12:
        throw new IllegalStateException(AbstractC0028w.o("Unsupported MutableState policy ", r23, " was restored"));
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r12, ClassLoader r22) {
        return a(r12, r22);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int r12) {
        return new C0467e0[r12];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r22) {
        return a(r22, null);
    }
}
