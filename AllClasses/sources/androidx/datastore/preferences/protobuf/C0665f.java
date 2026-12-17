package androidx.datastore.preferences.protobuf;

import A.AbstractC0028w;

/* renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0665f extends C0666g {

    /* renamed from: e, reason: collision with root package name */
    public final int f9237e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9238f;

    public C0665f(byte[] r22, int r32, int r42) {
        super(r22);
        C0666g.c(r32, r32 + r42, r22.length);
        this.f9237e = r32;
        this.f9238f = r42;
    }

    @Override // androidx.datastore.preferences.protobuf.C0666g
    public final byte a(int r52) {
        int r12 = this.f9238f;
        if (((r12 - (r52 + 1)) | r52) >= 0) goto L9;
        if (r52 >= 0) goto L8;
        throw new ArrayIndexOutOfBoundsException(f5.f.q(r52, "Index < 0: "));
    L8:
        throw new ArrayIndexOutOfBoundsException(AbstractC0028w.n("Index > length: ", r52, r12, ", "));
    L9:
        int r02 = this.f9237e + r52;
        return this.f9242b[r02];
    }

    @Override // androidx.datastore.preferences.protobuf.C0666g
    public final void e(byte[] r42, int r52) {
        int r02 = this.f9237e;
        System.arraycopy(this.f9242b, r02, r42, 0, r52);
    }

    @Override // androidx.datastore.preferences.protobuf.C0666g
    public final int i() {
        return this.f9237e;
    }

    @Override // androidx.datastore.preferences.protobuf.C0666g
    public final byte k(int r22) {
        int r02 = this.f9237e + r22;
        return this.f9242b[r02];
    }

    @Override // androidx.datastore.preferences.protobuf.C0666g
    public final int size() {
        return this.f9238f;
    }
}
