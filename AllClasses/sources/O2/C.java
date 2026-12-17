package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class C extends AbstractC1960a {
    public static final Parcelable.Creator<C> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f4483a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4484b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4485c;

    static {
        CREATOR = new U(1);
    }

    public C(String r12, String r22, String r32) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4483a = r12;
        com.google.android.gms.common.internal.I.g(r22);
        this.f4484b = r22;
        this.f4485c = r32;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C) == true) goto L5;
        return false;
    L5:
        C r43 = (C) r42;
        String r02 = r43.f4483a;
        if (com.google.android.gms.common.internal.I.j(this.f4483a, r02) == true) goto L8;
    L13:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f4484b, r43.f4484b) == false) goto L13;
        if (com.google.android.gms.common.internal.I.j(this.f4485c, r43.f4485c) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4483a, this.f4484b, this.f4485c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 2, this.f4483a, false);
        AbstractC1812s.m(r42, 3, this.f4484b, false);
        AbstractC1812s.m(r42, 4, this.f4485c, false);
        AbstractC1812s.t(r53, r42);
    }
}
