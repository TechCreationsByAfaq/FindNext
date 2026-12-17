package com.google.android.gms.internal.mlkit_code_scanner;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzpa implements Parcelable.Creator {
    public zzpa() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r21) {
        int r12 = c.A(r21);
        String r6 = null;
        String r7 = null;
        byte[] r8 = null;
        Point[] r9 = null;
        zzos r11 = null;
        zzov r122 = null;
        zzow r13 = null;
        zzoy r14 = null;
        zzox r15 = null;
        zzot r16 = null;
        zzop r17 = null;
        zzoq r18 = null;
        zzor r19 = null;
        int r52 = 0;
        int r10 = 0;
    L4:
        if (r21.dataPosition() >= r12) goto L23;
        int r22 = r21.readInt();
        switch(((char) r22)) {
            case 1: goto L22;
            case 2: goto L21;
            case 3: goto L20;
            case 4: goto L19;
            case 5: goto L18;
            case 6: goto L17;
            case 7: goto L16;
            case 8: goto L15;
            case 9: goto L14;
            case 10: goto L13;
            case 11: goto L12;
            case 12: goto L11;
            case 13: goto L10;
            case 14: goto L9;
            case 15: goto L8;
            default: goto L7;
        };
    L8:
        r19 = (zzor) c.g(r21, r22, zzor.CREATOR);
        goto L4
    L9:
        r18 = (zzoq) c.g(r21, r22, zzoq.CREATOR);
        goto L4
    L10:
        r17 = (zzop) c.g(r21, r22, zzop.CREATOR);
        goto L4
    L11:
        r16 = (zzot) c.g(r21, r22, zzot.CREATOR);
        goto L4
    L12:
        r15 = (zzox) c.g(r21, r22, zzox.CREATOR);
        goto L4
    L13:
        r14 = (zzoy) c.g(r21, r22, zzoy.CREATOR);
        goto L4
    L14:
        r13 = (zzow) c.g(r21, r22, zzow.CREATOR);
        goto L4
    L15:
        r122 = (zzov) c.g(r21, r22, zzov.CREATOR);
        goto L4
    L16:
        r11 = (zzos) c.g(r21, r22, zzos.CREATOR);
        goto L4
    L17:
        r10 = c.u(r22, r21);
        goto L4
    L18:
        r9 = (Point[]) c.k(r21, r22, Point.CREATOR);
        goto L4
    L19:
        r8 = c.e(r22, r21);
        goto L4
    L20:
        r7 = c.h(r22, r21);
        goto L4
    L21:
        r6 = c.h(r22, r21);
        goto L4
    L22:
        r52 = c.u(r22, r21);
        goto L4
    L7:
        c.z(r22, r21);
        goto L4
    L23:
        c.n(r12, r21);
        return new zzoz(r52, r6, r7, r8, r9, r10, r11, r122, r13, r14, r15, r16, r17, r18, r19);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzoz[r12];
    }
}
