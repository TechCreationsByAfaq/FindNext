package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: com.google.android.gms.common.internal.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0872g extends AbstractC1960a {
    public static final Parcelable.Creator<C0872g> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10388a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10389b;

    static {
        CREATOR = new S4.c(8);
    }

    public C0872g(int r12, String r22) {
        this.f10388a = r12;
        this.f10389b = r22;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0872g) == true) goto L8;
        return false;
    L8:
        C0872g r53 = (C0872g) r52;
        if (r53.f10388a == this.f10388a) goto L11;
    L13:
        return false;
    L11:
        if (I.j(r53.f10389b, this.f10389b) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return this.f10388a;
    }

    public final String toString() {
        return this.f10388a + ":" + this.f10389b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(this.f10388a);
        AbstractC1812s.m(r42, 2, this.f10389b, false);
        AbstractC1812s.t(r53, r42);
    }
}
