package E2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r14) {
        int r02 = u4.c.A(r14);
        String r9 = null;
        String r11 = null;
        D2.b r12 = null;
        int r42 = 0;
        int r52 = 0;
        boolean r6 = false;
        int r7 = 0;
        boolean r8 = false;
        int r10 = 0;
    L4:
        if (r14.dataPosition() >= r02) goto L17;
        int r13 = r14.readInt();
        switch(((char) r13)) {
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            default: goto L7;
        };
    L8:
        r12 = (D2.b) u4.c.g(r14, r13, D2.b.CREATOR);
        goto L4
    L9:
        r11 = u4.c.h(r13, r14);
        goto L4
    L10:
        r10 = u4.c.u(r13, r14);
        goto L4
    L11:
        r9 = u4.c.h(r13, r14);
        goto L4
    L12:
        r8 = u4.c.p(r13, r14);
        goto L4
    L13:
        r7 = u4.c.u(r13, r14);
        goto L4
    L14:
        r6 = u4.c.p(r13, r14);
        goto L4
    L15:
        r52 = u4.c.u(r13, r14);
        goto L4
    L16:
        r42 = u4.c.u(r13, r14);
        goto L4
    L7:
        u4.c.z(r13, r14);
        goto L4
    L17:
        u4.c.n(r02, r14);
        return new a(r42, r52, r6, r7, r8, r9, r10, r11, r12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new a[r12];
    }
}
