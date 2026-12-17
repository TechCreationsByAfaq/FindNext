package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: com.google.android.gms.common.internal.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0887w extends AbstractC1960a {
    public static final Parcelable.Creator<C0887w> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10447a;

    /* renamed from: b, reason: collision with root package name */
    public List f10448b;

    static {
        CREATOR = new S4.c(9);
    }

    public C0887w(int r12, List r22) {
        this.f10447a = r12;
        this.f10448b = r22;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(this.f10447a);
        AbstractC1812s.q(r42, 2, this.f10448b, false);
        AbstractC1812s.t(r53, r42);
    }
}
