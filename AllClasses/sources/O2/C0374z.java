package O2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzbc;
import com.google.android.gms.internal.fido.zzh;
import java.util.ArrayList;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: O2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0374z extends AbstractC1960a {
    public static final Parcelable.Creator<C0374z> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final E f4591a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f4592b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f4593c;

    static {
        zzbc.zzk(zzh.zza, zzh.zzb);
        CREATOR = new B2.d(28);
    }

    public C0374z(String r12, byte[] r22, ArrayList r32) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4591a = E.a(r12);     // Catch: D -> L6
        com.google.android.gms.common.internal.I.g(r22);
        this.f4592b = r22;
        this.f4593c = r32;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof C0374z) == true) goto L5;
        return false;
    L5:
        C0374z r53 = (C0374z) r52;
        E r02 = r53.f4591a;
        if (this.f4591a.equals(r02) == true) goto L9;
        return false;
    L9:
        if (Arrays.equals(this.f4592b, r53.f4592b) == true) goto L11;
        return false;
    L11:
        ArrayList r22 = this.f4593c;
        ArrayList r54 = r53.f4593c;
        if (r22 != null) goto L16;
        if (r54 != null) goto L16;
        return true;
    L16:
        if (r22 == null) goto L24;
        if (r54 == null) goto L24;
        if (r22.containsAll(r54) == false) goto L24;
        if (r54.containsAll(r22) == false) goto L24;
        return true;
    L24:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4591a, Integer.valueOf(Arrays.hashCode(this.f4592b)), this.f4593c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        this.f4591a.getClass();
        AbstractC1812s.m(r42, 2, "public-key", false);
        AbstractC1812s.f(r42, 3, this.f4592b, false);
        AbstractC1812s.q(r42, 4, this.f4593c, false);
        AbstractC1812s.t(r53, r42);
    }
}
