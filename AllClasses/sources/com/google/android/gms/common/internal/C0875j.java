package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: com.google.android.gms.common.internal.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0875j extends AbstractC1960a {
    public static final Parcelable.Creator<C0875j> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0886v f10399a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10400b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10401c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f10402d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10403e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f10404f;

    static {
        CREATOR = new S4.c(15);
    }

    public C0875j(C0886v r12, boolean r22, boolean r32, int[] r42, int r52, int[] r6) {
        this.f10399a = r12;
        this.f10400b = r22;
        this.f10401c = r32;
        this.f10402d = r42;
        this.f10403e = r52;
        this.f10404f = r6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f10399a, r6, false);
        AbstractC1812s.r(r52, 2, 4);
        r52.writeInt(this.f10400b ? 1 : 0);
        AbstractC1812s.r(r52, 3, 4);
        r52.writeInt(this.f10401c ? 1 : 0);
        AbstractC1812s.i(r52, 4, this.f10402d, false);
        AbstractC1812s.r(r52, 5, 4);
        r52.writeInt(this.f10403e);
        AbstractC1812s.i(r52, 6, this.f10404f, false);
        AbstractC1812s.t(r02, r52);
    }
}
