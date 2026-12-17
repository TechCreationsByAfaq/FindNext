package Z1;

import S0.r;
import android.os.Parcel;
import android.util.SparseIntArray;
import r.C1596e;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f7605d;

    /* renamed from: e, reason: collision with root package name */
    public final Parcel f7606e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7607f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final String f7608h;

    /* renamed from: i, reason: collision with root package name */
    public int f7609i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f7610k;

    public b(Parcel r9) {
        this(r9, r9.dataPosition(), r9.dataSize(), "", new C1596e(0), new C1596e(0), new C1596e(0));
    }

    @Override // Z1.a
    public final b a() {
        Parcel r12 = this.f7606e;
        int r22 = r12.dataPosition();
        int r02 = this.j;
        if (r02 != this.f7607f) goto L5;
        r02 = this.g;
    L5:
        int r32 = r02;
        String r42 = r.u(new StringBuilder(), this.f7608h, "  ");
        C1596e r6 = this.f7603b;
        C1596e r7 = this.f7604c;
        return new b(r12, r22, r32, r42, this.f7602a, r6, r7);
    }

    @Override // Z1.a
    public final boolean e(int r52) {
    L3:
        if (this.j >= this.g) goto L12;
        int r02 = this.f7610k;
        if (r02 == r52) goto L6;
        if (String.valueOf(r02).compareTo(String.valueOf(r52)) > 0) goto L9;
        int r03 = this.j;
        Parcel r12 = this.f7606e;
        r12.setDataPosition(r03);
        int r04 = r12.readInt();
        this.f7610k = r12.readInt();
        this.j += r04;
        goto L3
    L9:
        return false;
    L6:
        return true;
    L12:
        if (this.f7610k == r52) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // Z1.a
    public final void h(int r6) {
        int r02 = this.f7609i;
        SparseIntArray r12 = this.f7605d;
        Parcel r22 = this.f7606e;
        if (r02 < 0) goto L5;
        int r03 = r12.get(r02);
        int r32 = r22.dataPosition();
        r22.setDataPosition(r03);
        r22.writeInt(r32 - r03);
        r22.setDataPosition(r32);
    L5:
        this.f7609i = r6;
        r12.put(r6, r22.dataPosition());
        r22.writeInt(0);
        r22.writeInt(r6);
    }

    public b(Parcel r12, int r22, int r32, String r42, C1596e r52, C1596e r6, C1596e r7) {
        super(r52, r6, r7);
        this.f7605d = new SparseIntArray();
        this.f7609i = -1;
        this.f7610k = -1;
        this.f7606e = r12;
        this.f7607f = r22;
        this.g = r32;
        this.j = r22;
        this.f7608h = r42;
    }
}
