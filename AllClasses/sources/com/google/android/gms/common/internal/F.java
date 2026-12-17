package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class F extends AbstractC1960a {
    public static final Parcelable.Creator<F> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10342a;

    /* renamed from: b, reason: collision with root package name */
    public final IBinder f10343b;

    /* renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.common.a f10344c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10345d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f10346e;

    static {
        CREATOR = new S4.c(12);
    }

    public F(int r12, IBinder r22, com.google.android.gms.common.a r32, boolean r42, boolean r52) {
        this.f10342a = r12;
        this.f10343b = r22;
        this.f10344c = r32;
        this.f10345d = r42;
        this.f10346e = r52;
    }

    public final boolean equals(Object r8) {
        if (r8 != null) goto L6;
        return false;
    L6:
        if (this != r8) goto L9;
        return true;
    L9:
        if ((r8 instanceof F) == true) goto L11;
        return false;
    L11:
        F r82 = (F) r8;
        if (this.f10344c.equals(r82.f10344c) == false) goto L30;
        Object r32 = null;
        IBinder r42 = this.f10343b;
        if (r42 != null) goto L16;
        Object r52 = null;
    L20:
        IBinder r83 = r82.f10343b;
        if (r83 == null) goto L28;
        int r33 = AbstractBinderC0866a.f10387a;
        IInterface r34 = r83.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if ((r34 instanceof InterfaceC0880o) == false) goto L26;
        r32 = (InterfaceC0880o) r34;
        goto L28
    L26:
        r32 = new X(r83, "com.google.android.gms.common.internal.IAccountAccessor");
    L28:
        if (I.j(r52, r32) == false) goto L30;
        return true;
    L16:
        int r53 = AbstractBinderC0866a.f10387a;
        IInterface r54 = r42.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if ((r54 instanceof InterfaceC0880o) == false) goto L19;
        r52 = (InterfaceC0880o) r54;
        goto L20
    L19:
        r52 = new X(r42, "com.google.android.gms.common.internal.IAccountAccessor");
    L30:
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f10342a);
        AbstractC1812s.h(r6, 2, this.f10343b);
        AbstractC1812s.l(r6, 3, this.f10344c, r7, false);
        AbstractC1812s.r(r6, 4, 4);
        r6.writeInt(this.f10345d ? 1 : 0);
        AbstractC1812s.r(r6, 5, 4);
        r6.writeInt(this.f10346e ? 1 : 0);
        AbstractC1812s.t(r02, r6);
    }
}
