package S;

import android.os.Parcel;
import android.os.Parcelable;
import c0.AbstractC0771A;
import c0.AbstractC0782g;

/* renamed from: S.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0459a0 extends c0.z implements Parcelable, X, Q0, c0.o {
    public static final Parcelable.Creator<C0459a0> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public B0 f6407b;

    static {
        CREATOR = new Z(0);
    }

    public C0459a0(float r32) {
        B0 r02 = new B0(r32);
        if (c0.m.f9688a.get() == null) goto L5;
        B0 r12 = new B0(r32);
        r12.f9634a = 1;
        r02.f9635b = r12;
    L5:
        this.f6407b = r02;
    }

    @Override // c0.o
    public final F0 a() {
        return Q.f6396f;
    }

    @Override // c0.y
    public final AbstractC0771A c() {
        return this.f6407b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // c0.z, c0.y
    public final AbstractC0771A e(AbstractC0771A r12, AbstractC0771A r22, AbstractC0771A r32) {
        if (((B0) r22).f6321c == ((B0) r32).f6321c) goto L7;
        return null;
    L7:
        return r22;
    }

    public final float f() {
        return ((B0) c0.m.u(this.f6407b, this)).f6321c;
    }

    public final void g(float r52) {
        B0 r02 = (B0) c0.m.i(this.f6407b);
        if (r02.f6321c == r52) goto L16;
        B0 r12 = this.f6407b;
        Object r22 = c0.m.f9689b;
        monitor-enter(r22);
        AbstractC0782g r32 = c0.m.k();     // Catch: Throwable -> L11
        ((B0) c0.m.p(r12, this, r32, r02)).f6321c = r52;     // Catch: Throwable -> L11
        monitor-exit(r22);
        c0.m.o(r32, this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // S.Q0
    public final Object getValue() {
        return Float.valueOf(f());
    }

    @Override // c0.y
    public final void k(AbstractC0771A r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f6407b = (B0) r22;
    }

    @Override // S.X
    public final void setValue(Object r12) {
        g(((Number) r12).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((B0) c0.m.i(this.f6407b)).f6321c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        r12.writeFloat(f());
    }
}
