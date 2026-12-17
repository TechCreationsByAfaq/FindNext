package O2;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;

/* renamed from: O2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0363n extends AbstractC0365p {
    public static final Parcelable.Creator<C0363n> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0373y f4559a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f4560b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f4561c;

    static {
        CREATOR = new U(21);
    }

    public C0363n(C0373y r42, Uri r52, byte[] r6) {
        com.google.android.gms.common.internal.I.g(r42);
        this.f4559a = r42;
        com.google.android.gms.common.internal.I.g(r52);
        boolean r02 = true;
        if (r52.getScheme() == null) goto L5;
        boolean r43 = true;
    L6:
        com.google.android.gms.common.internal.I.a("origin scheme must be non-empty", r43);
        if (r52.getAuthority() == null) goto L9;
        boolean r44 = true;
    L10:
        com.google.android.gms.common.internal.I.a("origin authority must be non-empty", r44);
        this.f4560b = r52;
        if (r6 != null) goto L13;
    L16:
        com.google.android.gms.common.internal.I.a("clientDataHash must be 32 bytes long", r02);
        this.f4561c = r6;
        return;
    L13:
        if (r6.length == 32) goto L16;
        r02 = false;
        goto L16
    L9:
        r44 = false;
        goto L10
    L5:
        r43 = false;
        goto L6
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0363n) == true) goto L5;
        return false;
    L5:
        C0363n r43 = (C0363n) r42;
        C0373y r02 = r43.f4559a;
        if (com.google.android.gms.common.internal.I.j(this.f4559a, r02) == true) goto L8;
    L11:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f4560b, r43.f4560b) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4559a, this.f4560b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 2, this.f4559a, r6, false);
        AbstractC1812s.l(r52, 3, this.f4560b, r6, false);
        AbstractC1812s.f(r52, 4, this.f4561c, false);
        AbstractC1812s.t(r02, r52);
    }
}
