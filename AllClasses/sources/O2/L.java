package O2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzao;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class L extends AbstractC1960a {
    public static final Parcelable.Creator<L> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final J f4499a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4500b;

    static {
        CREATOR = new U(6);
        new L("supported", null);
        new L("not-supported", null);
    }

    public L(String r12, String r22) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4499a = J.a(r12);     // Catch: K -> L6
        this.f4500b = r22;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof L) == true) goto L5;
        return false;
    L5:
        L r43 = (L) r42;
        J r02 = r43.f4499a;
        if (zzao.zza(this.f4499a, r02) == true) goto L8;
    L11:
        return false;
    L8:
        if (zzao.zza(this.f4500b, r43.f4500b) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4499a, this.f4500b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 2, this.f4499a.f4498a, false);
        AbstractC1812s.m(r42, 3, this.f4500b, false);
        AbstractC1812s.t(r53, r42);
    }
}
