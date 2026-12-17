package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: com.google.android.gms.common.internal.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0884t extends AbstractC1960a {
    public static final Parcelable.Creator<C0884t> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10430a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10431b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10432c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10433d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10434e;

    /* renamed from: f, reason: collision with root package name */
    public final String f10435f;

    /* renamed from: l, reason: collision with root package name */
    public final String f10436l;

    /* renamed from: m, reason: collision with root package name */
    public final int f10437m;

    /* renamed from: n, reason: collision with root package name */
    public final int f10438n;

    static {
        CREATOR = new S4.c(10);
    }

    public C0884t(int r12, int r22, int r32, long r42, long r6, String r8, String r9, int r10, int r11) {
        this.f10430a = r12;
        this.f10431b = r22;
        this.f10432c = r32;
        this.f10433d = r42;
        this.f10434e = r6;
        this.f10435f = r8;
        this.f10436l = r9;
        this.f10437m = r10;
        this.f10438n = r11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r72 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f10430a);
        AbstractC1812s.r(r6, 2, 4);
        r6.writeInt(this.f10431b);
        AbstractC1812s.r(r6, 3, 4);
        r6.writeInt(this.f10432c);
        AbstractC1812s.r(r6, 4, 8);
        r6.writeLong(this.f10433d);
        AbstractC1812s.r(r6, 5, 8);
        r6.writeLong(this.f10434e);
        AbstractC1812s.m(r6, 6, this.f10435f, false);
        AbstractC1812s.m(r6, 7, this.f10436l, false);
        AbstractC1812s.r(r6, 8, 4);
        r6.writeInt(this.f10437m);
        AbstractC1812s.r(r6, 9, 4);
        r6.writeInt(this.f10438n);
        AbstractC1812s.t(r72, r6);
    }
}
