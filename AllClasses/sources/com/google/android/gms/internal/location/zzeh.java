package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0872g;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import u4.c;

/* loaded from: classes.dex */
public final class zzeh implements Parcelable.Creator {
    public zzeh() {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r17) {
        int r12 = c.A(r17);
        long r14 = Long.MAX_VALUE;
        LocationRequest r7 = null;
        ArrayList r8 = null;
        String r13 = null;
        boolean r9 = false;
        boolean r10 = false;
        boolean r11 = false;
        boolean r122 = false;
    L4:
        if (r17.dataPosition() >= r12) goto L23;
        int r22 = r17.readInt();
        char r32 = (char) r22;
        if (r32 != 1) goto L8;
        r7 = (LocationRequest) c.g(r17, r22, LocationRequest.CREATOR);
        goto L4
    L8:
        if (r32 != 5) goto L10;
        r8 = c.l(r17, r22, C0872g.CREATOR);
        goto L4
    L10:
        if (r32 != '\b') goto L12;
        r9 = c.p(r22, r17);
        goto L4
    L12:
        if (r32 != '\t') goto L13;
        r10 = c.p(r22, r17);
        goto L4
    L13:
        switch(r32) {
            case 11: goto L18;
            case 12: goto L17;
            case 13: goto L16;
            case 14: goto L15;
            default: goto L14;
        };
    L15:
        r14 = c.w(r22, r17);
        goto L4
    L16:
        r13 = c.h(r22, r17);
        goto L4
    L17:
        r122 = c.p(r22, r17);
        goto L4
    L18:
        r11 = c.p(r22, r17);
        goto L4
    L14:
        c.z(r22, r17);
        goto L4
    L23:
        c.n(r12, r17);
        return new zzeg(r7, r8, r9, r10, r11, r122, r13, r14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r12) {
        return new zzeg[r12];
    }
}
