package M1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class D implements Parcelable {
    public static final Parcelable.Creator<D> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f3856a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3857b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3858c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3859d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3860e;

    /* renamed from: f, reason: collision with root package name */
    public final String f3861f;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f3862l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3863m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f3864n;

    /* renamed from: o, reason: collision with root package name */
    public final Bundle f3865o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f3866p;

    /* renamed from: q, reason: collision with root package name */
    public final int f3867q;

    /* renamed from: r, reason: collision with root package name */
    public Bundle f3868r;

    static {
        CREATOR = new B2.d(17);
    }

    public D(l r22) {
        this.f3856a = r22.getClass().getName();
        this.f3857b = r22.f3966e;
        this.f3858c = r22.f3974r;
        this.f3859d = r22.f3946A;
        this.f3860e = r22.f3947B;
        this.f3861f = r22.f3948C;
        this.f3862l = r22.f3951F;
        this.f3863m = r22.f3973q;
        this.f3864n = r22.f3950E;
        this.f3865o = r22.f3967f;
        this.f3866p = r22.f3949D;
        this.f3867q = r22.f3957O.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder(128);
        r02.append("FragmentState{");
        r02.append(this.f3856a);
        r02.append(" (");
        r02.append(this.f3857b);
        r02.append(")}:");
        if (this.f3858c == false) goto L5;
        r02.append(" fromLayout");
    L5:
        int r12 = this.f3860e;
        if (r12 == 0) goto L8;
        r02.append(" id=0x");
        r02.append(Integer.toHexString(r12));
    L8:
        String r13 = this.f3861f;
        if (r13 == null) goto L14;
        if (r13.isEmpty() == true) goto L14;
        r02.append(" tag=");
        r02.append(r13);
    L14:
        if (this.f3862l == false) goto L17;
        r02.append(" retainInstance");
    L17:
        if (this.f3863m == false) goto L20;
        r02.append(" removing");
    L20:
        if (this.f3864n == false) goto L23;
        r02.append(" detached");
    L23:
        if (this.f3866p == false) goto L26;
        r02.append(" hidden");
    L26:
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeString(this.f3856a);
        r12.writeString(this.f3857b);
        r12.writeInt(this.f3858c ? 1 : 0);
        r12.writeInt(this.f3859d);
        r12.writeInt(this.f3860e);
        r12.writeString(this.f3861f);
        r12.writeInt(this.f3862l ? 1 : 0);
        r12.writeInt(this.f3863m ? 1 : 0);
        r12.writeInt(this.f3864n ? 1 : 0);
        r12.writeBundle(this.f3865o);
        r12.writeInt(this.f3866p ? 1 : 0);
        r12.writeBundle(this.f3868r);
        r12.writeInt(this.f3867q);
    }

    public D(Parcel r42) {
        this.f3856a = r42.readString();
        this.f3857b = r42.readString();
        boolean r12 = false;
        if (r42.readInt() == 0) goto L5;
        boolean r02 = true;
    L6:
        this.f3858c = r02;
        this.f3859d = r42.readInt();
        this.f3860e = r42.readInt();
        this.f3861f = r42.readString();
        if (r42.readInt() == 0) goto L9;
        boolean r03 = true;
    L10:
        this.f3862l = r03;
        if (r42.readInt() == 0) goto L13;
        boolean r04 = true;
    L14:
        this.f3863m = r04;
        if (r42.readInt() == 0) goto L17;
        boolean r05 = true;
    L18:
        this.f3864n = r05;
        this.f3865o = r42.readBundle();
        if (r42.readInt() == 0) goto L21;
        r12 = true;
    L21:
        this.f3866p = r12;
        this.f3868r = r42.readBundle();
        this.f3867q = r42.readInt();
        return;
    L17:
        r05 = false;
        goto L18
    L13:
        r04 = false;
        goto L14
    L9:
        r03 = false;
        goto L10
    L5:
        r02 = false;
        goto L6
    }
}
