package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: O2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0356g extends AbstractC1960a {
    public static final Parcelable.Creator<C0356g> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final N f4538a;

    /* renamed from: b, reason: collision with root package name */
    public final X f4539b;

    /* renamed from: c, reason: collision with root package name */
    public final C0357h f4540c;

    /* renamed from: d, reason: collision with root package name */
    public final Y f4541d;

    static {
        CREATOR = new U(12);
    }

    public C0356g(N r12, X r22, C0357h r32, Y r42) {
        this.f4538a = r12;
        this.f4539b = r22;
        this.f4540c = r32;
        this.f4541d = r42;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0356g) == true) goto L5;
        return false;
    L5:
        C0356g r43 = (C0356g) r42;
        N r02 = r43.f4538a;
        if (com.google.android.gms.common.internal.I.j(this.f4538a, r02) == true) goto L8;
    L15:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f4539b, r43.f4539b) == false) goto L15;
        if (com.google.android.gms.common.internal.I.j(this.f4540c, r43.f4540c) == false) goto L15;
        if (com.google.android.gms.common.internal.I.j(this.f4541d, r43.f4541d) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        C0357h r02 = this.f4540c;
        Y r12 = this.f4541d;
        return Arrays.hashCode(new Object[]{this.f4538a, this.f4539b, r02, r12});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f4538a, r6, false);
        AbstractC1812s.l(r52, 2, this.f4539b, r6, false);
        AbstractC1812s.l(r52, 3, this.f4540c, r6, false);
        AbstractC1812s.l(r52, 4, this.f4541d, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
