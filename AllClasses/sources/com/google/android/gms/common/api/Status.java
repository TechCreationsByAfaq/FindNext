package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import c5.p0;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class Status extends AbstractC1960a implements v, ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Status f10158e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final Status f10159f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final Status f10160l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final Status f10161m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final Status f10162n = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10163a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10164b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f10165c;

    /* renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.common.a f10166d;

    static {
        f10158e = new Status(0, null, null, null);
        f10159f = new Status(14, null, null, null);
        f10160l = new Status(8, null, null, null);
        f10161m = new Status(15, null, null, null);
        f10162n = new Status(16, null, null, null);
        CREATOR = new C(1);
    }

    public Status(int r12, String r22, PendingIntent r32, com.google.android.gms.common.a r42) {
        this.f10163a = r12;
        this.f10164b = r22;
        this.f10165c = r32;
        this.f10166d = r42;
    }

    public final boolean b() {
        if (this.f10163a > 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof Status) == true) goto L5;
        return false;
    L5:
        Status r43 = (Status) r42;
        int r02 = r43.f10163a;
        if (this.f10163a == r02) goto L8;
    L15:
        return false;
    L8:
        if (I.j(this.f10164b, r43.f10164b) == false) goto L15;
        if (I.j(this.f10165c, r43.f10165c) == false) goto L15;
        if (I.j(this.f10166d, r43.f10166d) == false) goto L15;
        return true;
    }

    @Override // com.google.android.gms.common.api.v
    public final Status getStatus() {
        return this;
    }

    public final int hashCode() {
        Integer r02 = Integer.valueOf(this.f10163a);
        PendingIntent r12 = this.f10165c;
        com.google.android.gms.common.a r22 = this.f10166d;
        return Arrays.hashCode(new Object[]{r02, this.f10164b, r12, r22});
    }

    public final String toString() {
        p0 r02 = new p0(this);
        String r12 = this.f10164b;
        if (r12 != null) goto L6;
        r12 = Q2.C.a(this.f10163a);
    L6:
        r02.b(r12, "statusCode");
        r02.b(this.f10165c, "resolution");
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f10163a);
        AbstractC1812s.m(r6, 2, this.f10164b, false);
        AbstractC1812s.l(r6, 3, this.f10165c, r7, false);
        AbstractC1812s.l(r6, 4, this.f10166d, r7, false);
        AbstractC1812s.t(r02, r6);
    }
}
