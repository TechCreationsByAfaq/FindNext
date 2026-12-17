package i3;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import v.AbstractC1812s;

/* renamed from: i3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1203d extends AbstractC1202c {
    public static final Parcelable.Creator<C1203d> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12581a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12582b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12583c;

    /* renamed from: d, reason: collision with root package name */
    public String f12584d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12585e;

    static {
        CREATOR = new E(1);
    }

    public C1203d(String r12, String r22, String r32, String r42, boolean r52) {
        com.google.android.gms.common.internal.I.e(r12);
        this.f12581a = r12;
        if (TextUtils.isEmpty(r22) == true) goto L5;
    L9:
        this.f12582b = r22;
        this.f12583c = r32;
        this.f12584d = r42;
        this.f12585e = r52;
        return;
    L5:
        if (TextUtils.isEmpty(r32) == false) goto L9;
        throw new IllegalArgumentException("Cannot create an EmailAuthCredential without a password or emailLink.");
    }

    @Override // i3.AbstractC1202c
    public final String b() {
        return "password";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f12581a, false);
        AbstractC1812s.m(r42, 2, this.f12582b, false);
        AbstractC1812s.m(r42, 3, this.f12583c, false);
        AbstractC1812s.m(r42, 4, this.f12584d, false);
        boolean r02 = this.f12585e;
        AbstractC1812s.r(r42, 5, 4);
        r42.writeInt(r02 ? 1 : 0);
        AbstractC1812s.t(r53, r42);
    }
}
