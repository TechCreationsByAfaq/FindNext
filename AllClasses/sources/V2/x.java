package V2;

import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class x extends k implements y {
    @Override // V2.k
    public final boolean a(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 2) goto L6;
        Bundle r13 = (Bundle) l.a(r22, Bundle.CREATOR);
        l.b(r22);
        b(r13);
        return true;
    L6:
        return false;
    }
}
