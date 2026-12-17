package V2;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7122a = 0;

    static {
        l.class.getClassLoader();
    }

    public static Parcelable a(Parcel r12, Parcelable.Creator r22) {
        if (r12.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r22.createFromParcel(r12);
    }

    public static void b(Parcel r22) {
        int r23 = r22.dataAvail();
        if (r23 > 0) goto L6;
        return;
    L6:
        throw new BadParcelableException(f5.f.q(r23, "Parcel data not fully consumed, unread size: "));
    }
}
