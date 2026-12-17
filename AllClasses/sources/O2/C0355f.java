package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: O2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0355f extends AbstractC1960a {
    public static final Parcelable.Creator<C0355f> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0370v f4528a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f4529b;

    /* renamed from: c, reason: collision with root package name */
    public final M f4530c;

    /* renamed from: d, reason: collision with root package name */
    public final c0 f4531d;

    /* renamed from: e, reason: collision with root package name */
    public final P f4532e;

    /* renamed from: f, reason: collision with root package name */
    public final Q f4533f;

    /* renamed from: l, reason: collision with root package name */
    public final b0 f4534l;

    /* renamed from: m, reason: collision with root package name */
    public final S f4535m;

    /* renamed from: n, reason: collision with root package name */
    public final C0371w f4536n;

    /* renamed from: o, reason: collision with root package name */
    public final T f4537o;

    static {
        CREATOR = new U(13);
    }

    public C0355f(C0370v r12, a0 r22, M r32, c0 r42, P r52, Q r6, b0 r7, S r8, C0371w r9, T r10) {
        this.f4528a = r12;
        this.f4530c = r32;
        this.f4529b = r22;
        this.f4531d = r42;
        this.f4532e = r52;
        this.f4533f = r6;
        this.f4534l = r7;
        this.f4535m = r8;
        this.f4536n = r9;
        this.f4537o = r10;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0355f) == true) goto L5;
        return false;
    L5:
        C0355f r43 = (C0355f) r42;
        C0370v r02 = r43.f4528a;
        if (com.google.android.gms.common.internal.I.j(this.f4528a, r02) == true) goto L8;
    L27:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f4529b, r43.f4529b) == false) goto L27;
        if (com.google.android.gms.common.internal.I.j(this.f4530c, r43.f4530c) == false) goto L27;
        if (com.google.android.gms.common.internal.I.j(this.f4531d, r43.f4531d) == false) goto L27;
        if (com.google.android.gms.common.internal.I.j(this.f4532e, r43.f4532e) == false) goto L27;
        if (com.google.android.gms.common.internal.I.j(this.f4533f, r43.f4533f) == false) goto L27;
        if (com.google.android.gms.common.internal.I.j(this.f4534l, r43.f4534l) == false) goto L27;
        if (com.google.android.gms.common.internal.I.j(this.f4535m, r43.f4535m) == false) goto L27;
        if (com.google.android.gms.common.internal.I.j(this.f4536n, r43.f4536n) == false) goto L27;
        if (com.google.android.gms.common.internal.I.j(this.f4537o, r43.f4537o) == false) goto L27;
        return true;
    }

    public final int hashCode() {
        C0371w r02 = this.f4536n;
        T r12 = this.f4537o;
        return Arrays.hashCode(new Object[]{this.f4528a, this.f4529b, this.f4530c, this.f4531d, this.f4532e, this.f4533f, this.f4534l, this.f4535m, r02, r12});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 2, this.f4528a, r6, false);
        AbstractC1812s.l(r52, 3, this.f4529b, r6, false);
        AbstractC1812s.l(r52, 4, this.f4530c, r6, false);
        AbstractC1812s.l(r52, 5, this.f4531d, r6, false);
        AbstractC1812s.l(r52, 6, this.f4532e, r6, false);
        AbstractC1812s.l(r52, 7, this.f4533f, r6, false);
        AbstractC1812s.l(r52, 8, this.f4534l, r6, false);
        AbstractC1812s.l(r52, 9, this.f4535m, r6, false);
        AbstractC1812s.l(r52, 10, this.f4536n, r6, false);
        AbstractC1812s.l(r52, 11, this.f4537o, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
