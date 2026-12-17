package com.google.android.gms.internal.mlkit_code_scanner;

import android.os.Parcel;
import android.os.Parcelable;
import u4.c;

/* loaded from: classes.dex */
public final class zzpe implements Parcelable.Creator {
    public zzpe() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r19) {
        int r12 = c.A(r19);
        String r42 = null;
        String r52 = null;
        String r6 = null;
        String r7 = null;
        String r8 = null;
        String r9 = null;
        String r10 = null;
        String r11 = null;
        String r122 = null;
        String r13 = null;
        String r14 = null;
        String r15 = null;
        String r16 = null;
        String r17 = null;
    L4:
        if (r19.dataPosition() >= r12) goto L22;
        int r22 = r19.readInt();
        switch(((char) r22)) {
            case 1: goto L21;
            case 2: goto L20;
            case 3: goto L19;
            case 4: goto L18;
            case 5: goto L17;
            case 6: goto L16;
            case 7: goto L15;
            case 8: goto L14;
            case 9: goto L13;
            case 10: goto L12;
            case 11: goto L11;
            case 12: goto L10;
            case 13: goto L9;
            case 14: goto L8;
            default: goto L7;
        };
    L8:
        r17 = c.h(r22, r19);
        goto L4
    L9:
        r16 = c.h(r22, r19);
        goto L4
    L10:
        r15 = c.h(r22, r19);
        goto L4
    L11:
        r14 = c.h(r22, r19);
        goto L4
    L12:
        r13 = c.h(r22, r19);
        goto L4
    L13:
        r122 = c.h(r22, r19);
        goto L4
    L14:
        r11 = c.h(r22, r19);
        goto L4
    L15:
        r10 = c.h(r22, r19);
        goto L4
    L16:
        r9 = c.h(r22, r19);
        goto L4
    L17:
        r8 = c.h(r22, r19);
        goto L4
    L18:
        r7 = c.h(r22, r19);
        goto L4
    L19:
        r6 = c.h(r22, r19);
        goto L4
    L20:
        r52 = c.h(r22, r19);
        goto L4
    L21:
        r42 = c.h(r22, r19);
        goto L4
    L7:
        c.z(r22, r19);
        goto L4
    L22:
        c.n(r12, r19);
        return new zzor(r42, r52, r6, r7, r8, r9, r10, r11, r122, r13, r14, r15, r16, r17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzor[r12];
    }
}
