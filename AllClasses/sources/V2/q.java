package V2;

import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class q extends k implements r {
    @Override // V2.k
    public final boolean a(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 2) goto L5;
        Bundle r13 = (Bundle) l.a(r22, Bundle.CREATOR);
        l.b(r22);
        e(r13);
        return true;
    L5:
        if (r12 != 3) goto L7;
        Bundle r14 = (Bundle) l.a(r22, Bundle.CREATOR);
        l.b(r22);
        c(r14);
        return true;
    L7:
        if (r12 != 4) goto L9;
        Bundle r15 = (Bundle) l.a(r22, Bundle.CREATOR);
        l.b(r22);
        d(r15);
        return true;
    L9:
        if (r12 == 5) goto L12;
        return false;
    L12:
        Bundle r16 = (Bundle) l.a(r22, Bundle.CREATOR);
        l.b(r22);
        b(r16);
        return true;
    }
}
