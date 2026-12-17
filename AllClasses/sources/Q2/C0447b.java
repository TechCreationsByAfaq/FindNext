package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: Q2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0447b extends AbstractC1960a {
    public static final Parcelable.Creator<C0447b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f5767a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5768b;

    static {
        CREATOR = new P2.i(21);
    }

    public C0447b(int r12, int r22) {
        this.f5767a = r12;
        this.f5768b = r22;
    }

    public static void b(int r32) {
        boolean r02 = false;
        if (r32 >= 0) goto L5;
    L7:
        StringBuilder r22 = new StringBuilder(String.valueOf(r32).length() + 30);
        r22.append("Transition type ");
        r22.append(r32);
        r22.append(" is not valid.");
        com.google.android.gms.common.internal.I.a(r22.toString(), r02);
        return;
    L5:
        if (r32 > 1) goto L7;
        r02 = true;
        goto L7
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0447b) == true) goto L8;
        return false;
    L8:
        C0447b r53 = (C0447b) r52;
        int r12 = r53.f5767a;
        if (this.f5767a == r12) goto L11;
    L13:
        return false;
    L11:
        if (this.f5768b != r53.f5768b) goto L13;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5767a), Integer.valueOf(this.f5768b)});
    }

    public final String toString() {
        int r02 = this.f5767a;
        int r12 = String.valueOf(r02).length();
        int r22 = this.f5768b;
        int r13 = r12 + 52;
        StringBuilder r32 = new StringBuilder((r13 + String.valueOf(r22).length()) + 1);
        r32.append("ActivityTransition [mActivityType=");
        r32.append(r02);
        r32.append(", mTransitionType=");
        r32.append(r22);
        r32.append("]");
        return r32.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        com.google.android.gms.common.internal.I.g(r32);
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f5767a);
        AbstractC1812s.r(r32, 2, 4);
        r32.writeInt(this.f5768b);
        AbstractC1812s.t(r43, r32);
    }
}
