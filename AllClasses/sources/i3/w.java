package i3;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class w extends AbstractC1202c {
    public static final Parcelable.Creator<w> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12605a;

    static {
        CREATOR = new S4.c(25);
    }

    public w(String r12) {
        com.google.android.gms.common.internal.I.e(r12);
        this.f12605a = r12;
    }

    @Override // i3.AbstractC1202c
    public final String b() {
        return "playgames.google.com";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f12605a, false);
        AbstractC1812s.t(r53, r42);
    }
}
