package i3;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class o extends AbstractC1202c {
    public static final Parcelable.Creator<o> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12594a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12595b;

    static {
        CREATOR = new S4.c(21);
    }

    public o(String r22, String r32) {
        if (r22 != null) goto L8;
        if (r32 != null) goto L8;
        throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
    L8:
        if (r22 != null) goto L10;
    L14:
        if (r32 != null) goto L16;
    L20:
        this.f12594a = r22;
        this.f12595b = r32;
        return;
    L16:
        if (r32.length() != 0) goto L20;
        throw new IllegalArgumentException("accessToken cannot be empty");
    L10:
        if (r22.length() != 0) goto L14;
        throw new IllegalArgumentException("idToken cannot be empty");
    }

    @Override // i3.AbstractC1202c
    public final String b() {
        return "google.com";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f12594a, false);
        AbstractC1812s.m(r42, 2, this.f12595b, false);
        AbstractC1812s.t(r53, r42);
    }
}
