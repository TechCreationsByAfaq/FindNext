package t2;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.ArrayList;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: t2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1710a extends AbstractC1960a {
    public static final Parcelable.Creator<C1710a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f15484a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15485b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15486c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f15487d;

    /* renamed from: e, reason: collision with root package name */
    public final GoogleSignInAccount f15488e;

    /* renamed from: f, reason: collision with root package name */
    public final PendingIntent f15489f;

    static {
        CREATOR = new E(18);
    }

    public C1710a(String r12, String r22, String r32, ArrayList r42, GoogleSignInAccount r52, PendingIntent r6) {
        this.f15484a = r12;
        this.f15485b = r22;
        this.f15486c = r32;
        I.g(r42);
        this.f15487d = r42;
        this.f15489f = r6;
        this.f15488e = r52;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C1710a) == true) goto L5;
        return false;
    L5:
        C1710a r43 = (C1710a) r42;
        String r02 = r43.f15484a;
        if (I.j(this.f15484a, r02) == true) goto L8;
    L19:
        return false;
    L8:
        if (I.j(this.f15485b, r43.f15485b) == false) goto L19;
        if (I.j(this.f15486c, r43.f15486c) == false) goto L19;
        if (I.j(this.f15487d, r43.f15487d) == false) goto L19;
        if (I.j(this.f15489f, r43.f15489f) == false) goto L19;
        if (I.j(this.f15488e, r43.f15488e) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        String r02 = this.f15486c;
        ArrayList r12 = this.f15487d;
        return Arrays.hashCode(new Object[]{this.f15484a, this.f15485b, r02, r12, this.f15489f, this.f15488e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f15484a, false);
        AbstractC1812s.m(r52, 2, this.f15485b, false);
        AbstractC1812s.m(r52, 3, this.f15486c, false);
        AbstractC1812s.o(r52, 4, this.f15487d);
        AbstractC1812s.l(r52, 5, this.f15488e, r6, false);
        AbstractC1812s.l(r52, 6, this.f15489f, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
