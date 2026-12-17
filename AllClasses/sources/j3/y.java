package j3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import v.AbstractC1812s;
import y2.InterfaceC1961b;

/* loaded from: classes.dex */
public final class y implements InterfaceC1961b {
    public static final Parcelable.Creator<y> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12783a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12784b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f12785c;

    static {
        CREATOR = new b(5);
    }

    public y(boolean r12) {
        this.f12785c = r12;
        this.f12784b = null;
        this.f12783a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f12783a, false);
        AbstractC1812s.m(r42, 2, this.f12784b, false);
        AbstractC1812s.r(r42, 3, 4);
        r42.writeInt(this.f12785c ? 1 : 0);
        AbstractC1812s.t(r53, r42);
    }

    public y(String r12, String r22, boolean r32) {
        I.e(r12);
        I.e(r22);
        this.f12783a = r12;
        this.f12784b = r22;
        k.d(r22);
        this.f12785c = r32;
    }
}
