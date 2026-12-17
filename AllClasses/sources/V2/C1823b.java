package v2;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import t2.s;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: v2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1823b extends AbstractC1960a {
    public static final Parcelable.Creator<C1823b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f16135a;

    /* renamed from: b, reason: collision with root package name */
    public final PendingIntent f16136b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16137c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f16138d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16139e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f16140f;

    static {
        CREATOR = new s(4);
    }

    public C1823b(int r12, int r22, PendingIntent r32, int r42, Bundle r52, byte[] r6) {
        this.f16139e = r12;
        this.f16135a = r22;
        this.f16137c = r42;
        this.f16140f = r52;
        this.f16138d = r6;
        this.f16136b = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f16135a);
        AbstractC1812s.l(r6, 2, this.f16136b, r7, false);
        AbstractC1812s.r(r6, 3, 4);
        r6.writeInt(this.f16137c);
        AbstractC1812s.e(r6, 4, this.f16140f, false);
        AbstractC1812s.f(r6, 5, this.f16138d, false);
        AbstractC1812s.r(r6, 1000, 4);
        r6.writeInt(this.f16139e);
        AbstractC1812s.t(r02, r6);
    }
}
