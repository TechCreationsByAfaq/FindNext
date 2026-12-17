package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class Scope extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10156a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10157b;

    static {
        CREATOR = new C(0);
    }

    public Scope(int r22, String r32) {
        I.f(r32, "scopeUri must not be null or empty");
        this.f10156a = r22;
        this.f10157b = r32;
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof Scope) == true) goto L9;
        return false;
    L9:
        String r23 = ((Scope) r22).f10157b;
        return this.f10157b.equals(r23);
    }

    public final int hashCode() {
        return this.f10157b.hashCode();
    }

    public final String toString() {
        return this.f10157b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(this.f10156a);
        AbstractC1812s.m(r42, 2, this.f10157b, false);
        AbstractC1812s.t(r53, r42);
    }
}
