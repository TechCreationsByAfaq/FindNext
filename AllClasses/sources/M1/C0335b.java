package M1;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: M1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0335b implements Parcelable {
    public static final Parcelable.Creator<C0335b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f3899a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f3900b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f3901c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f3902d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3903e;

    /* renamed from: f, reason: collision with root package name */
    public final String f3904f;

    /* renamed from: l, reason: collision with root package name */
    public final int f3905l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3906m;

    /* renamed from: n, reason: collision with root package name */
    public final CharSequence f3907n;

    /* renamed from: o, reason: collision with root package name */
    public final int f3908o;

    /* renamed from: p, reason: collision with root package name */
    public final CharSequence f3909p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f3910q;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f3911r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f3912s;

    static {
        CREATOR = new B2.d(14);
    }

    public C0335b(C0334a r9) {
        int r02 = r9.f3883a.size();
        this.f3899a = new int[r02 * 5];
        if (r9.g == false) goto L14;
        this.f3900b = new ArrayList(r02);
        this.f3901c = new int[r02];
        this.f3902d = new int[r02];
        int r12 = 0;
        int r22 = 0;
    L5:
        if (r12 >= r02) goto L11;
        F r32 = (F) r9.f3883a.get(r12);
        int r52 = r22 + 1;
        this.f3899a[r22] = r32.f3874a;
        ArrayList r42 = this.f3900b;
        l r6 = r32.f3875b;
        if (r6 == null) goto L9;
        String r62 = r6.f3966e;
    L10:
        r42.add(r62);
        int[] r43 = this.f3899a;
        r43[r52] = r32.f3876c;
        r43[r22 + 2] = r32.f3877d;
        int r63 = r22 + 4;
        r43[r22 + 3] = r32.f3878e;
        r22 = r22 + 5;
        r43[r63] = r32.f3879f;
        this.f3901c[r12] = r32.g.ordinal();
        this.f3902d[r12] = r32.f3880h.ordinal();
        r12 = r12 + 1;
        goto L5
    L9:
        r62 = null;
        goto L10
    L11:
        this.f3903e = r9.f3888f;
        this.f3904f = r9.f3889h;
        this.f3905l = r9.f3898r;
        this.f3906m = r9.f3890i;
        this.f3907n = r9.j;
        this.f3908o = r9.f3891k;
        this.f3909p = r9.f3892l;
        this.f3910q = r9.f3893m;
        this.f3911r = r9.f3894n;
        this.f3912s = r9.f3895o;
        return;
    L14:
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r22, int r32) {
        r22.writeIntArray(this.f3899a);
        r22.writeStringList(this.f3900b);
        r22.writeIntArray(this.f3901c);
        r22.writeIntArray(this.f3902d);
        r22.writeInt(this.f3903e);
        r22.writeString(this.f3904f);
        r22.writeInt(this.f3905l);
        r22.writeInt(this.f3906m);
        TextUtils.writeToParcel(this.f3907n, r22, 0);
        r22.writeInt(this.f3908o);
        TextUtils.writeToParcel(this.f3909p, r22, 0);
        r22.writeStringList(this.f3910q);
        r22.writeStringList(this.f3911r);
        r22.writeInt(this.f3912s ? 1 : 0);
    }

    public C0335b(Parcel r32) {
        this.f3899a = r32.createIntArray();
        this.f3900b = r32.createStringArrayList();
        this.f3901c = r32.createIntArray();
        this.f3902d = r32.createIntArray();
        this.f3903e = r32.readInt();
        this.f3904f = r32.readString();
        this.f3905l = r32.readInt();
        this.f3906m = r32.readInt();
        Parcelable.Creator r02 = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f3907n = (CharSequence) r02.createFromParcel(r32);
        this.f3908o = r32.readInt();
        this.f3909p = (CharSequence) r02.createFromParcel(r32);
        this.f3910q = r32.createStringArrayList();
        this.f3911r = r32.createStringArrayList();
        if (r32.readInt() == 0) goto L5;
        boolean r33 = true;
    L6:
        this.f3912s = r33;
        return;
    L5:
        r33 = false;
        goto L6
    }
}
