package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzel implements Parcelable.Creator {
    public zzel() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r24) {
        int r12 = c.A(r24);
        int r22 = -1;
        int r122 = 0;
        short r13 = 0;
        int r21 = 0;
        long r19 = 0;
        float r18 = 0.0f;
        double r14 = 0.0d;
        double r16 = 0.0d;
        String r11 = null;
    L4:
        if (r24.dataPosition() >= r12) goto L17;
        int r23 = r24.readInt();
        switch(((char) r23)) {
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
        r22 = c.u(r23, r24);
        goto L4
    L9:
        r21 = c.u(r23, r24);
        goto L4
    L10:
        r122 = c.u(r23, r24);
        goto L4
    L11:
        r18 = c.s(r23, r24);
        goto L4
    L12:
        r16 = c.q(r23, r24);
        goto L4
    L13:
        r14 = c.q(r23, r24);
        goto L4
    L14:
        c.B(r24, r23, 4);
        r13 = (short) r24.readInt();
        goto L4
    L15:
        r19 = c.w(r23, r24);
        goto L4
    L16:
        r11 = c.h(r23, r24);
        goto L4
    L7:
        c.z(r23, r24);
        goto L4
    L17:
        c.n(r12, r24);
        return new zzek(r11, r122, r13, r14, r16, r18, r19, r21, r22);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzek[r12];
    }
}
