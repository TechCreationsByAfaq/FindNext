package C2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r9) {
        int r02 = u4.c.A(r9);
        ArrayList r12 = null;
        String r32 = null;
        boolean r42 = false;
        String r22 = null;
    L4:
        if (r9.dataPosition() >= r02) goto L18;
        int r52 = r9.readInt();
        char r6 = (char) r52;
        if (r6 != 1) goto L8;
        r12 = u4.c.l(r9, r52, com.google.android.gms.common.c.CREATOR);
        goto L4
    L8:
        if (r6 != 2) goto L10;
        r42 = u4.c.p(r52, r9);
        goto L4
    L10:
        if (r6 != 3) goto L12;
        r22 = u4.c.h(r52, r9);
        goto L4
    L12:
        if (r6 != 4) goto L13;
        r32 = u4.c.h(r52, r9);
        goto L4
    L13:
        u4.c.z(r52, r9);
        goto L4
    L18:
        u4.c.n(r02, r9);
        return new a(r12, r42, r22, r32);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new a[r12];
    }
}
