package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class A extends AbstractC1960a {
    public static final Parcelable.Creator<A> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final E f4472a;

    /* renamed from: b, reason: collision with root package name */
    public final r f4473b;

    static {
        CREATOR = new B2.d(29);
    }

    public A(String r12, int r22) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4472a = E.a(r12);     // Catch: D -> L9
        this.f4473b = r.a(r22);     // Catch: C0366q -> L6
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L9:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof A) == true) goto L5;
        return false;
    L5:
        A r43 = (A) r42;
        E r02 = r43.f4472a;
        if (this.f4472a.equals(r02) == true) goto L8;
    L11:
        return false;
    L8:
        if (this.f4473b.equals(r43.f4473b) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4472a, this.f4473b});
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [O2.a, java.lang.Enum] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        this.f4472a.getClass();
        AbstractC1812s.m(r42, 2, "public-key", false);
        AbstractC1812s.j(r42, 3, Integer.valueOf(this.f4473b.f4565a.a()));
        AbstractC1812s.t(r53, r42);
    }
}
