package C2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.internal.I;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class a extends AbstractC1960a {
    public static final Parcelable.Creator<a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f892a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f893b;

    /* renamed from: c, reason: collision with root package name */
    public final String f894c;

    /* renamed from: d, reason: collision with root package name */
    public final String f895d;

    static {
        CREATOR = new c();
    }

    public a(ArrayList r12, boolean r22, String r32, String r42) {
        I.g(r12);
        this.f892a = r12;
        this.f893b = r22;
        this.f894c = r32;
        this.f895d = r42;
    }

    public static a b(List r22, boolean r32) {
        TreeSet r02 = new TreeSet(b.f896a);
        Iterator r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L7;
        Collections.addAll(r02, ((r) r23.next()).a());
        goto L4
    L7:
        return new a(new ArrayList(r02), r32, null, null);
    }

    public final boolean equals(Object r42) {
        if (r42 != null) goto L6;
        return false;
    L6:
        if ((r42 instanceof a) == true) goto L8;
        return false;
    L8:
        a r43 = (a) r42;
        if (this.f893b == r43.f893b) goto L11;
    L18:
        return false;
    L11:
        if (I.j(this.f892a, r43.f892a) == false) goto L18;
        if (I.j(this.f894c, r43.f894c) == false) goto L18;
        if (I.j(this.f895d, r43.f895d) == false) goto L18;
        return true;
    }

    public final int hashCode() {
        Boolean r02 = Boolean.valueOf(this.f893b);
        String r12 = this.f895d;
        return Arrays.hashCode(new Object[]{r02, this.f892a, this.f894c, r12});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.q(r52, 1, this.f892a, false);
        AbstractC1812s.r(r52, 2, 4);
        r52.writeInt(this.f893b ? 1 : 0);
        AbstractC1812s.m(r52, 3, this.f894c, false);
        AbstractC1812s.m(r52, 4, this.f895d, false);
        AbstractC1812s.t(r62, r52);
    }
}
