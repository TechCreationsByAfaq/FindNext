package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class Q extends AbstractC1960a {
    public static final Parcelable.Creator<Q> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public Bundle f10365a;

    /* renamed from: b, reason: collision with root package name */
    public com.google.android.gms.common.c[] f10366b;

    /* renamed from: c, reason: collision with root package name */
    public int f10367c;

    /* renamed from: d, reason: collision with root package name */
    public C0875j f10368d;

    static {
        CREATOR = new S4.c(14);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.e(r52, 1, this.f10365a, false);
        AbstractC1812s.p(r52, 2, this.f10366b, r6);
        AbstractC1812s.r(r52, 3, 4);
        r52.writeInt(this.f10367c);
        AbstractC1812s.l(r52, 4, this.f10368d, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
