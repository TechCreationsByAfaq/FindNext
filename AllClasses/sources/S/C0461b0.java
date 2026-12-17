package S;

import android.os.Parcel;
import android.os.Parcelable;
import c0.AbstractC0771A;
import c0.AbstractC0782g;

/* renamed from: S.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0461b0 extends c0.z implements Parcelable, c0.o, X, Q0 {
    public static final Parcelable.Creator<C0461b0> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public C0 f6410b;

    static {
        CREATOR = new Z(1);
    }

    public C0461b0(int r32) {
        C0 r02 = new C0(r32);
        if (c0.m.f9688a.get() == null) goto L5;
        C0 r12 = new C0(r32);
        r12.f9634a = 1;
        r02.f9635b = r12;
    L5:
        this.f6410b = r02;
    }

    @Override // c0.o
    public final F0 a() {
        return Q.f6396f;
    }

    @Override // c0.y
    public final AbstractC0771A c() {
        return this.f6410b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // c0.z, c0.y
    public final AbstractC0771A e(AbstractC0771A r12, AbstractC0771A r22, AbstractC0771A r32) {
        if (((C0) r22).f6325c == ((C0) r32).f6325c) goto L7;
        return null;
    L7:
        return r22;
    }

    public final int f() {
        return ((C0) c0.m.u(this.f6410b, this)).f6325c;
    }

    public final void g(int r52) {
        C0 r02 = (C0) c0.m.i(this.f6410b);
        if (r02.f6325c == r52) goto L12;
        C0 r12 = this.f6410b;
        Object r22 = c0.m.f9689b;
        monitor-enter(r22);
        AbstractC0782g r32 = c0.m.k();     // Catch: Throwable -> L9
        ((C0) c0.m.p(r12, this, r32, r02)).f6325c = r52;     // Catch: Throwable -> L9
        monitor-exit(r22);
        c0.m.o(r32, this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // S.Q0
    public final Object getValue() {
        return Integer.valueOf(f());
    }

    @Override // c0.y
    public final void k(AbstractC0771A r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f6410b = (C0) r22;
    }

    @Override // S.X
    public final void setValue(Object r12) {
        g(((Number) r12).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((C0) c0.m.i(this.f6410b)).f6325c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeInt(f());
    }
}
