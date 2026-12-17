package x2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import t2.s;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: x2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1929a extends AbstractC1960a {
    public static final Parcelable.Creator<C1929a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f16826a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16827b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f16828c;

    static {
        CREATOR = new s(6);
    }

    public C1929a(int r12, int r22, Bundle r32) {
        this.f16826a = r12;
        this.f16827b = r22;
        this.f16828c = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(this.f16826a);
        AbstractC1812s.r(r42, 2, 4);
        r42.writeInt(this.f16827b);
        AbstractC1812s.e(r42, 3, this.f16828c, false);
        AbstractC1812s.t(r53, r42);
    }
}
