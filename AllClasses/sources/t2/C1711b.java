package t2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: t2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1711b extends AbstractC1960a {
    public static final Parcelable.Creator<C1711b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15490a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15491b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15492c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15493d;

    /* renamed from: e, reason: collision with root package name */
    public final String f15494e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f15495f;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f15496l;

    static {
        CREATOR = new E(23);
    }

    public C1711b(boolean r32, String r42, String r52, boolean r6, String r7, ArrayList r8, boolean r9) {
        boolean r02 = true;
        if (r6 == false) goto L7;
        if (r9 == false) goto L7;
        r02 = false;
    L7:
        I.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", r02);
        this.f15490a = r32;
        if (r32 == false) goto L10;
        I.h(r42, "serverClientId must be provided if Google ID tokens are requested");
    L10:
        this.f15491b = r42;
        this.f15492c = r52;
        this.f15493d = r6;
        ArrayList r33 = null;
        if (r8 != null) goto L13;
    L16:
        this.f15495f = r33;
        this.f15494e = r7;
        this.f15496l = r9;
        return;
    L13:
        if (r8.isEmpty() == true) goto L16;
        r33 = new ArrayList(r8);
        Collections.sort(r33);
        goto L16
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C1711b) == true) goto L5;
        return false;
    L5:
        C1711b r43 = (C1711b) r42;
        boolean r02 = r43.f15490a;
        if (this.f15490a == r02) goto L8;
    L21:
        return false;
    L8:
        if (I.j(this.f15491b, r43.f15491b) == false) goto L21;
        if (I.j(this.f15492c, r43.f15492c) == false) goto L21;
        if (this.f15493d != r43.f15493d) goto L21;
        if (I.j(this.f15494e, r43.f15494e) == false) goto L21;
        if (I.j(this.f15495f, r43.f15495f) == false) goto L21;
        if (this.f15496l != r43.f15496l) goto L21;
        return true;
    }

    public final int hashCode() {
        Boolean r02 = Boolean.valueOf(this.f15490a);
        Boolean r12 = Boolean.valueOf(this.f15493d);
        Boolean r22 = Boolean.valueOf(this.f15496l);
        String r32 = this.f15492c;
        String r42 = this.f15494e;
        return Arrays.hashCode(new Object[]{r02, this.f15491b, r32, r12, r42, this.f15495f, r22});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f15490a ? 1 : 0);
        AbstractC1812s.m(r52, 2, this.f15491b, false);
        AbstractC1812s.m(r52, 3, this.f15492c, false);
        AbstractC1812s.r(r52, 4, 4);
        r52.writeInt(this.f15493d ? 1 : 0);
        AbstractC1812s.m(r52, 5, this.f15494e, false);
        AbstractC1812s.o(r52, 6, this.f15495f);
        AbstractC1812s.r(r52, 7, 4);
        r52.writeInt(this.f15496l ? 1 : 0);
        AbstractC1812s.t(r62, r52);
    }
}
