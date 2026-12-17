package S;

import android.os.Parcel;
import android.os.Parcelable;
import c0.AbstractC0771A;
import c0.AbstractC0782g;

/* renamed from: S.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0467e0 extends c0.z implements Parcelable, c0.o {
    public static final Parcelable.Creator<C0467e0> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public final F0 f6420b;

    /* renamed from: c, reason: collision with root package name */
    public E0 f6421c;

    static {
        CREATOR = new C0465d0();
    }

    public C0467e0(Object r32, F0 r42) {
        this.f6420b = r42;
        E0 r43 = new E0(r32);
        if (c0.m.f9688a.get() == null) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == false) goto L8;
        E0 r03 = new E0(r32);
        r03.f9634a = 1;
        r43.f9635b = r03;
    L8:
        this.f6421c = r43;
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // c0.o
    public final F0 a() {
        return this.f6420b;
    }

    @Override // c0.y
    public final AbstractC0771A c() {
        return this.f6421c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // c0.z, c0.y
    public final AbstractC0771A e(AbstractC0771A r22, AbstractC0771A r32, AbstractC0771A r42) {
        E0 r23 = (E0) r22;
        Object r24 = ((E0) r32).f6329c;
        Object r43 = ((E0) r42).f6329c;
        if (this.f6420b.a(r24, r43) == true) goto L7;
        return null;
    L7:
        return r32;
    }

    @Override // S.Q0
    public final Object getValue() {
        return ((E0) c0.m.u(this.f6421c, this)).f6329c;
    }

    @Override // c0.y
    public final void k(AbstractC0771A r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f6421c = (E0) r22;
    }

    @Override // S.X
    public final void setValue(Object r52) {
        E0 r02 = (E0) c0.m.i(this.f6421c);
        if (this.f6420b.a(r02.f6329c, r52) == true) goto L12;
        E0 r12 = this.f6421c;
        Object r22 = c0.m.f9689b;
        monitor-enter(r22);
        AbstractC0782g r32 = c0.m.k();     // Catch: Throwable -> L9
        ((E0) c0.m.p(r12, this, r32, r02)).f6329c = r52;     // Catch: Throwable -> L9
        monitor-exit(r22);
        c0.m.o(r32, this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final String toString() {
        return "MutableState(value=" + ((E0) c0.m.i(this.f6421c)).f6329c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r22, int r32) {
        r22.writeValue(getValue());
        Q r33 = Q.f6393c;
        F0 r02 = this.f6420b;
        if (kotlin.jvm.internal.l.c(r02, r33) == false) goto L6;
        int r34 = 0;
    L11:
        r22.writeInt(r34);
        return;
    L6:
        if (kotlin.jvm.internal.l.c(r02, Q.f6396f) == false) goto L9;
        r34 = 1;
        goto L11
    L9:
        if (kotlin.jvm.internal.l.c(r02, Q.f6394d) == false) goto L14;
        r34 = 2;
        goto L11
    L14:
        throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
    }
}
