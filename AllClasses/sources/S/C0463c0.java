package S;

import android.os.Parcel;
import android.os.Parcelable;
import c0.AbstractC0771A;
import c0.AbstractC0782g;

/* renamed from: S.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0463c0 extends c0.z implements Parcelable, c0.o, X, Q0 {
    public static final Parcelable.Creator<C0463c0> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public D0 f6412b;

    static {
        CREATOR = new Z(2);
    }

    public C0463c0(long r32) {
        D0 r02 = new D0(r32);
        if (c0.m.f9688a.get() == null) goto L5;
        D0 r12 = new D0(r32);
        r12.f9634a = 1;
        r02.f9635b = r12;
    L5:
        this.f6412b = r02;
    }

    @Override // c0.o
    public final F0 a() {
        return Q.f6396f;
    }

    @Override // c0.y
    public final AbstractC0771A c() {
        return this.f6412b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // c0.z, c0.y
    public final AbstractC0771A e(AbstractC0771A r52, AbstractC0771A r6, AbstractC0771A r7) {
        if (((D0) r6).f6328c == ((D0) r7).f6328c) goto L7;
        return null;
    L7:
        return r6;
    }

    public final long f() {
        return ((D0) c0.m.u(this.f6412b, this)).f6328c;
    }

    public final void g(long r52) {
        D0 r02 = (D0) c0.m.i(this.f6412b);
        if (r02.f6328c == r52) goto L12;
        D0 r12 = this.f6412b;
        Object r22 = c0.m.f9689b;
        monitor-enter(r22);
        AbstractC0782g r32 = c0.m.k();     // Catch: Throwable -> L9
        ((D0) c0.m.p(r12, this, r32, r02)).f6328c = r52;     // Catch: Throwable -> L9
        monitor-exit(r22);
        c0.m.o(r32, this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // S.Q0
    public final Object getValue() {
        return Long.valueOf(f());
    }

    @Override // c0.y
    public final void k(AbstractC0771A r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f6412b = (D0) r22;
    }

    @Override // S.X
    public final void setValue(Object r32) {
        g(((Number) r32).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((D0) c0.m.i(this.f6412b)).f6328c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        r32.writeLong(f());
    }
}
