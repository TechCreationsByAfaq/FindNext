package i3;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: i3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1200a extends AbstractC1960a {
    public static final Parcelable.Creator<C1200a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12567a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12568b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12569c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12570d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12571e;

    /* renamed from: f, reason: collision with root package name */
    public final String f12572f;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f12573l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12574m;

    /* renamed from: n, reason: collision with root package name */
    public int f12575n;

    /* renamed from: o, reason: collision with root package name */
    public final String f12576o;

    /* renamed from: p, reason: collision with root package name */
    public final String f12577p;

    static {
        CREATOR = new S4.c(19);
    }

    public C1200a(String r12, String r22, String r32, String r42, boolean r52, String r6, boolean r7, String r8, int r9, String r10, String r11) {
        this.f12567a = r12;
        this.f12568b = r22;
        this.f12569c = r32;
        this.f12570d = r42;
        this.f12571e = r52;
        this.f12572f = r6;
        this.f12573l = r7;
        this.f12574m = r8;
        this.f12575n = r9;
        this.f12576o = r10;
        this.f12577p = r11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f12567a, false);
        AbstractC1812s.m(r52, 2, this.f12568b, false);
        AbstractC1812s.m(r52, 3, this.f12569c, false);
        AbstractC1812s.m(r52, 4, this.f12570d, false);
        AbstractC1812s.r(r52, 5, 4);
        r52.writeInt(this.f12571e ? 1 : 0);
        AbstractC1812s.m(r52, 6, this.f12572f, false);
        AbstractC1812s.r(r52, 7, 4);
        r52.writeInt(this.f12573l ? 1 : 0);
        AbstractC1812s.m(r52, 8, this.f12574m, false);
        int r12 = this.f12575n;
        AbstractC1812s.r(r52, 9, 4);
        r52.writeInt(r12);
        AbstractC1812s.m(r52, 10, this.f12576o, false);
        AbstractC1812s.m(r52, 11, this.f12577p, false);
        AbstractC1812s.t(r62, r52);
    }
}
