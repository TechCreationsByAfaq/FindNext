package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import c5.p0;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class c extends AbstractC1960a {
    public static final Parcelable.Creator<c> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f10317a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10318b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10319c;

    static {
        CREATOR = new m(1);
    }

    public c(String r12, long r22) {
        this.f10317a = r12;
        this.f10319c = r22;
        this.f10318b = -1;
    }

    public final long b() {
        long r22 = this.f10319c;
        if (r22 == (-1)) goto L5;
        return r22;
    L5:
        return this.f10318b;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof c) == false) goto L15;
        c r72 = (c) r7;
        String r02 = this.f10317a;
        if (r02 != null) goto L7;
    L8:
        if (r02 != null) goto L15;
        if (r72.f10317a != null) goto L15;
    L12:
        if (b() != r72.b()) goto L15;
        return true;
    L7:
        if (r02.equals(r72.f10317a) == true) goto L12;
    L15:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10317a, Long.valueOf(b())});
    }

    public final String toString() {
        p0 r02 = new p0(this);
        r02.b(this.f10317a, "name");
        r02.b(Long.valueOf(b()), "version");
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f10317a, false);
        AbstractC1812s.r(r52, 2, 4);
        r52.writeInt(this.f10318b);
        long r02 = b();
        AbstractC1812s.r(r52, 3, 8);
        r52.writeLong(r02);
        AbstractC1812s.t(r62, r52);
    }

    public c(String r12, long r22, int r42) {
        this.f10317a = r12;
        this.f10318b = r42;
        this.f10319c = r22;
    }
}
