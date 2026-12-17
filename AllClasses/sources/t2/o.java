package t2;

import O2.C0372x;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class o extends AbstractC1960a {
    public static final Parcelable.Creator<o> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f15523a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15524b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15525c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15526d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri f15527e;

    /* renamed from: f, reason: collision with root package name */
    public final String f15528f;

    /* renamed from: l, reason: collision with root package name */
    public final String f15529l;

    /* renamed from: m, reason: collision with root package name */
    public final String f15530m;

    /* renamed from: n, reason: collision with root package name */
    public final C0372x f15531n;

    static {
        CREATOR = new s(1);
    }

    public o(String r12, String r22, String r32, String r42, Uri r52, String r6, String r7, String r8, C0372x r9) {
        I.e(r12);
        this.f15523a = r12;
        this.f15524b = r22;
        this.f15525c = r32;
        this.f15526d = r42;
        this.f15527e = r52;
        this.f15528f = r6;
        this.f15529l = r7;
        this.f15530m = r8;
        this.f15531n = r9;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof o) == true) goto L5;
        return false;
    L5:
        o r43 = (o) r42;
        String r02 = r43.f15523a;
        if (I.j(this.f15523a, r02) == true) goto L8;
    L25:
        return false;
    L8:
        if (I.j(this.f15524b, r43.f15524b) == false) goto L25;
        if (I.j(this.f15525c, r43.f15525c) == false) goto L25;
        if (I.j(this.f15526d, r43.f15526d) == false) goto L25;
        if (I.j(this.f15527e, r43.f15527e) == false) goto L25;
        if (I.j(this.f15528f, r43.f15528f) == false) goto L25;
        if (I.j(this.f15529l, r43.f15529l) == false) goto L25;
        if (I.j(this.f15530m, r43.f15530m) == false) goto L25;
        if (I.j(this.f15531n, r43.f15531n) == false) goto L25;
        return true;
    }

    public final int hashCode() {
        String r02 = this.f15530m;
        C0372x r12 = this.f15531n;
        return Arrays.hashCode(new Object[]{this.f15523a, this.f15524b, this.f15525c, this.f15526d, this.f15527e, this.f15528f, this.f15529l, r02, r12});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f15523a, false);
        AbstractC1812s.m(r52, 2, this.f15524b, false);
        AbstractC1812s.m(r52, 3, this.f15525c, false);
        AbstractC1812s.m(r52, 4, this.f15526d, false);
        AbstractC1812s.l(r52, 5, this.f15527e, r6, false);
        AbstractC1812s.m(r52, 6, this.f15528f, false);
        AbstractC1812s.m(r52, 7, this.f15529l, false);
        AbstractC1812s.m(r52, 8, this.f15530m, false);
        AbstractC1812s.l(r52, 9, this.f15531n, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
