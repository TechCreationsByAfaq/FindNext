package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class m implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10462a;

    public /* synthetic */ m(int r12) {
        this.f10462a = r12;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel r9) {
        switch(this.f10462a) {
            case 0: goto L19;
            default: goto L4;
        };
    L4:
        int r02 = u4.c.A(r9);
        long r12 = -1;
        int r32 = 0;
        String r42 = null;
    L6:
        if (r9.dataPosition() >= r02) goto L17;
        int r52 = r9.readInt();
        char r6 = (char) r52;
        if (r6 != 1) goto L10;
        r42 = u4.c.h(r52, r9);
        goto L6
    L10:
        if (r6 != 2) goto L12;
        r32 = u4.c.u(r52, r9);
        goto L6
    L12:
        if (r6 != 3) goto L13;
        r12 = u4.c.w(r52, r9);
        goto L6
    L13:
        u4.c.z(r52, r9);
        goto L6
    L17:
        u4.c.n(r02, r9);
        return new c(r42, r12, r32);
    L19:
        int r03 = u4.c.A(r9);
        PendingIntent r13 = null;
        int r33 = 0;
        int r43 = 0;
        String r22 = null;
    L21:
        if (r9.dataPosition() >= r03) goto L35;
        int r53 = r9.readInt();
        char r62 = (char) r53;
        if (r62 != 1) goto L25;
        r33 = u4.c.u(r53, r9);
        goto L21
    L25:
        if (r62 != 2) goto L27;
        r43 = u4.c.u(r53, r9);
        goto L21
    L27:
        if (r62 != 3) goto L29;
        r13 = (PendingIntent) u4.c.g(r9, r53, PendingIntent.CREATOR);
        goto L21
    L29:
        if (r62 != 4) goto L30;
        r22 = u4.c.h(r53, r9);
        goto L21
    L30:
        u4.c.z(r53, r9);
        goto L21
    L35:
        u4.c.n(r03, r9);
        return new a(r33, r43, r13, r22);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r22) {
        switch(this.f10462a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return new c[r22];
    L7:
        return new a[r22];
    }
}
