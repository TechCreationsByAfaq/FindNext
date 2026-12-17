package v2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import t2.s;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: v2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1822a extends AbstractC1960a {
    public static final Parcelable.Creator<C1822a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f16129a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16130b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16131c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f16132d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16133e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f16134f;

    static {
        CREATOR = new s(3);
    }

    public C1822a(int r12, String r22, int r32, long r42, byte[] r6, Bundle r7) {
        this.f16133e = r12;
        this.f16129a = r22;
        this.f16130b = r32;
        this.f16131c = r42;
        this.f16132d = r6;
        this.f16134f = r7;
    }

    public final String toString() {
        return "ProxyRequest[ url: " + this.f16129a + ", method: " + this.f16130b + " ]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r72 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.m(r6, 1, this.f16129a, false);
        AbstractC1812s.r(r6, 2, 4);
        r6.writeInt(this.f16130b);
        AbstractC1812s.r(r6, 3, 8);
        r6.writeLong(this.f16131c);
        AbstractC1812s.f(r6, 4, this.f16132d, false);
        AbstractC1812s.e(r6, 5, this.f16134f, false);
        AbstractC1812s.r(r6, 1000, 4);
        r6.writeInt(this.f16133e);
        AbstractC1812s.t(r72, r6);
    }
}
