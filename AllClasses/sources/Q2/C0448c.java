package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: Q2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0448c extends AbstractC1960a {
    public static final Parcelable.Creator<C0448c> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f5769a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5770b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5771c;

    static {
        CREATOR = new P2.i(22);
    }

    public C0448c(int r12, long r22, int r42) {
        C0447b.b(r42);
        this.f5769a = r12;
        this.f5770b = r42;
        this.f5771c = r22;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0448c) == true) goto L8;
        return false;
    L8:
        C0448c r82 = (C0448c) r8;
        int r12 = r82.f5769a;
        if (this.f5769a == r12) goto L11;
    L15:
        return false;
    L11:
        if (this.f5770b != r82.f5770b) goto L15;
        if (this.f5771c != r82.f5771c) goto L15;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5769a), Integer.valueOf(this.f5770b), Long.valueOf(this.f5771c)});
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        int r12 = this.f5769a;
        StringBuilder r32 = new StringBuilder(String.valueOf(r12).length() + 13);
        r32.append("ActivityType ");
        r32.append(r12);
        r02.append(r32.toString());
        r02.append(" ");
        int r22 = this.f5770b;
        StringBuilder r42 = new StringBuilder(String.valueOf(r22).length() + 15);
        r42.append("TransitionType ");
        r42.append(r22);
        r02.append(r42.toString());
        r02.append(" ");
        long r13 = this.f5771c;
        StringBuilder r43 = new StringBuilder(String.valueOf(r13).length() + 21);
        r43.append("ElapsedRealTimeNanos ");
        r43.append(r13);
        r02.append(r43.toString());
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        com.google.android.gms.common.internal.I.g(r32);
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f5769a);
        AbstractC1812s.r(r32, 2, 4);
        r32.writeInt(this.f5770b);
        AbstractC1812s.r(r32, 3, 8);
        r32.writeLong(this.f5771c);
        AbstractC1812s.t(r43, r32);
    }
}
