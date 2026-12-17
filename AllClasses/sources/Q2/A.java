package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class A extends AbstractC1960a {
    public static final Parcelable.Creator<A> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f5750a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5751b;

    /* renamed from: c, reason: collision with root package name */
    public final WorkSource f5752c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5753d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f5754e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5755f;

    /* renamed from: l, reason: collision with root package name */
    public final String f5756l;

    /* renamed from: m, reason: collision with root package name */
    public final long f5757m;

    /* renamed from: n, reason: collision with root package name */
    public String f5758n;

    static {
        CREATOR = new P2.i(19);
    }

    public A(long r12, boolean r32, WorkSource r42, String r52, int[] r6, boolean r7, String r8, long r9, String r11) {
        this.f5750a = r12;
        this.f5751b = r32;
        this.f5752c = r42;
        this.f5753d = r52;
        this.f5754e = r6;
        this.f5755f = r7;
        this.f5756l = r8;
        this.f5757m = r9;
        this.f5758n = r11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        com.google.android.gms.common.internal.I.g(r7);
        int r02 = AbstractC1812s.s(20293, r7);
        AbstractC1812s.r(r7, 1, 8);
        r7.writeLong(this.f5750a);
        AbstractC1812s.r(r7, 2, 4);
        r7.writeInt(this.f5751b ? 1 : 0);
        AbstractC1812s.l(r7, 3, this.f5752c, r8, false);
        AbstractC1812s.m(r7, 4, this.f5753d, false);
        AbstractC1812s.i(r7, 5, this.f5754e, false);
        AbstractC1812s.r(r7, 6, 4);
        r7.writeInt(this.f5755f ? 1 : 0);
        AbstractC1812s.m(r7, 7, this.f5756l, false);
        AbstractC1812s.r(r7, 8, 8);
        r7.writeLong(this.f5757m);
        AbstractC1812s.m(r7, 9, this.f5758n, false);
        AbstractC1812s.t(r02, r7);
    }
}
