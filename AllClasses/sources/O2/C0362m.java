package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: O2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0362m extends AbstractC1960a {
    public static final Parcelable.Creator<C0362m> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0352c f4555a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f4556b;

    /* renamed from: c, reason: collision with root package name */
    public final W f4557c;

    /* renamed from: d, reason: collision with root package name */
    public final I f4558d;

    static {
        CREATOR = new U(20);
    }

    public C0362m(String r22, Boolean r32, String r42, String r52) {
        I r02 = null;
        if (r22 != null) goto L23;
        EnumC0352c r23 = null;
    L6:
        this.f4555a = r23;     // Catch: H -> L16 Throwable -> L18 C0351b -> L20
        this.f4556b = r32;     // Catch: H -> L16 Throwable -> L18 C0351b -> L20
        if (r42 != null) goto L9;
        W r24 = null;
    L10:
        this.f4557c = r24;     // Catch: H -> L16 Throwable -> L18 C0351b -> L20
        if (r52 == null) goto L14;
        r02 = I.a(r52);     // Catch: H -> L16 Throwable -> L18 C0351b -> L20
    L14:
        this.f4558d = r02;     // Catch: H -> L16 Throwable -> L18 C0351b -> L20
        return;
    L18:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L9:
        r24 = W.a(r42);     // Catch: H -> L16 Throwable -> L18 C0351b -> L20
        goto L10
    L23:
        r23 = EnumC0352c.a(r22);     // Catch: H -> L16 Throwable -> L18 C0351b -> L20
        goto L6
    }

    public final I b() {
        I r02 = this.f4558d;
        if (r02 != null) goto L11;
        Boolean r12 = this.f4556b;
        if (r12 != null) goto L7;
        return null;
    L7:
        if (r12.booleanValue() == true) goto L10;
        return null;
    L10:
        return I.f4494b;
    L11:
        return r02;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0362m) == true) goto L5;
        return false;
    L5:
        C0362m r43 = (C0362m) r42;
        EnumC0352c r02 = r43.f4555a;
        if (com.google.android.gms.common.internal.I.j(this.f4555a, r02) == true) goto L8;
    L15:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f4556b, r43.f4556b) == false) goto L15;
        if (com.google.android.gms.common.internal.I.j(this.f4557c, r43.f4557c) == false) goto L15;
        if (com.google.android.gms.common.internal.I.j(b(), r43.b()) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        W r02 = this.f4557c;
        I r12 = b();
        return Arrays.hashCode(new Object[]{this.f4555a, this.f4556b, r02, r12});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r72 = AbstractC1812s.s(20293, r6);
        String r02 = null;
        EnumC0352c r12 = this.f4555a;
        if (r12 != null) goto L5;
        String r13 = null;
    L6:
        AbstractC1812s.m(r6, 2, r13, false);
        Boolean r22 = this.f4556b;
        if (r22 == null) goto L10;
        AbstractC1812s.r(r6, 3, 4);
        r6.writeInt(r22.booleanValue() ? 1 : 0);
    L10:
        W r23 = this.f4557c;
        if (r23 != null) goto L13;
        String r24 = null;
    L14:
        AbstractC1812s.m(r6, 4, r24, false);
        if (b() == null) goto L18;
        r02 = b().f4496a;
    L18:
        AbstractC1812s.m(r6, 5, r02, false);
        AbstractC1812s.t(r72, r6);
        return;
    L13:
        r24 = r23.f4512a;
        goto L14
    L5:
        r13 = r12.f4524a;
        goto L6
    }
}
