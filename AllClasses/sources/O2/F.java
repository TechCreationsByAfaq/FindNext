package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class F extends AbstractC1960a {
    public static final Parcelable.Creator<F> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4487a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4488b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4489c;

    /* renamed from: d, reason: collision with root package name */
    public final String f4490d;

    static {
        CREATOR = new U(3);
    }

    public F(byte[] r12, String r22, String r32, String r42) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4487a = r12;
        com.google.android.gms.common.internal.I.g(r22);
        this.f4488b = r22;
        this.f4489c = r32;
        com.google.android.gms.common.internal.I.g(r42);
        this.f4490d = r42;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof F) == true) goto L5;
        return false;
    L5:
        F r43 = (F) r42;
        byte[] r02 = r43.f4487a;
        if (Arrays.equals(this.f4487a, r02) == true) goto L8;
    L15:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f4488b, r43.f4488b) == false) goto L15;
        if (com.google.android.gms.common.internal.I.j(this.f4489c, r43.f4489c) == false) goto L15;
        if (com.google.android.gms.common.internal.I.j(this.f4490d, r43.f4490d) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        String r02 = this.f4489c;
        String r12 = this.f4490d;
        return Arrays.hashCode(new Object[]{this.f4487a, this.f4488b, r02, r12});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.f(r42, 2, this.f4487a, false);
        AbstractC1812s.m(r42, 3, this.f4488b, false);
        AbstractC1812s.m(r42, 4, this.f4489c, false);
        AbstractC1812s.m(r42, 5, this.f4490d, false);
        AbstractC1812s.t(r53, r42);
    }
}
