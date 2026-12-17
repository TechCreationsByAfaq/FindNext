package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: com.google.android.gms.common.internal.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0886v extends AbstractC1960a {
    public static final Parcelable.Creator<C0886v> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10442a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10443b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10444c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10445d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10446e;

    static {
        CREATOR = new S4.c(13);
    }

    public C0886v(int r12, boolean r22, boolean r32, int r42, int r52) {
        this.f10442a = r12;
        this.f10443b = r22;
        this.f10444c = r32;
        this.f10445d = r42;
        this.f10446e = r52;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f10442a);
        AbstractC1812s.r(r32, 2, 4);
        r32.writeInt(this.f10443b ? 1 : 0);
        AbstractC1812s.r(r32, 3, 4);
        r32.writeInt(this.f10444c ? 1 : 0);
        AbstractC1812s.r(r32, 4, 4);
        r32.writeInt(this.f10445d);
        AbstractC1812s.r(r32, 5, 4);
        r32.writeInt(this.f10446e);
        AbstractC1812s.t(r43, r32);
    }
}
