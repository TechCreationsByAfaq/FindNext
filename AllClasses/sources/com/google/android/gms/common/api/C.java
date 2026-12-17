package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class C implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10153a;

    public /* synthetic */ C(int r12) {
        this.f10153a = r12;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r9) {
        switch(this.f10153a) {
            case 0: goto L22;
            default: goto L4;
        };
    L4:
        int r02 = u4.c.A(r9);
        String r12 = null;
        com.google.android.gms.common.a r32 = null;
        int r42 = 0;
        PendingIntent r22 = null;
    L6:
        if (r9.dataPosition() >= r02) goto L20;
        int r52 = r9.readInt();
        char r6 = (char) r52;
        if (r6 != 1) goto L10;
        r42 = u4.c.u(r52, r9);
        goto L6
    L10:
        if (r6 != 2) goto L12;
        r12 = u4.c.h(r52, r9);
        goto L6
    L12:
        if (r6 != 3) goto L14;
        r22 = (PendingIntent) u4.c.g(r9, r52, PendingIntent.CREATOR);
        goto L6
    L14:
        if (r6 != 4) goto L15;
        r32 = (com.google.android.gms.common.a) u4.c.g(r9, r52, com.google.android.gms.common.a.CREATOR);
        goto L6
    L15:
        u4.c.z(r52, r9);
        goto L6
    L20:
        u4.c.n(r02, r9);
        return new Status(r42, r12, r22, r32);
    L22:
        int r03 = u4.c.A(r9);
        String r13 = null;
        int r23 = 0;
    L24:
        if (r9.dataPosition() >= r03) goto L32;
        int r33 = r9.readInt();
        char r43 = (char) r33;
        if (r43 != 1) goto L28;
        r23 = u4.c.u(r33, r9);
        goto L24
    L28:
        if (r43 != 2) goto L29;
        r13 = u4.c.h(r33, r9);
        goto L24
    L29:
        u4.c.z(r33, r9);
        goto L24
    L32:
        u4.c.n(r03, r9);
        return new Scope(r23, r13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r22) {
        switch(this.f10153a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return new Status[r22];
    L7:
        return new Scope[r22];
    }
}
