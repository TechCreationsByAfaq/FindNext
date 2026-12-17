package e2;

import android.util.Base64;
import b2.EnumC0731d;
import java.util.Arrays;

/* renamed from: e2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1011b {

    /* renamed from: a, reason: collision with root package name */
    public final String f11199a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f11200b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC0731d f11201c;

    public C1011b(String r12, byte[] r22, EnumC0731d r32) {
        this.f11199a = r12;
        this.f11200b = r22;
        this.f11201c = r32;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1011b) == false) goto L16;
        C1011b r53 = (C1011b) r52;
        String r12 = r53.f11199a;
        if (this.f11199a.equals(r12) == false) goto L15;
        if (Arrays.equals(this.f11200b, r53.f11200b) == false) goto L15;
        if (this.f11201c.equals(r53.f11201c) == false) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        return ((((this.f11199a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f11200b)) * 1000003) ^ this.f11201c.hashCode();
    }

    public final String toString() {
        byte[] r02 = this.f11200b;
        if (r02 != null) goto L5;
        String r03 = "";
    L7:
        return "TransportContext(" + this.f11199a + ", " + this.f11201c + ", " + r03 + ")";
    L5:
        r03 = Base64.encodeToString(r02, 2);
        goto L7
    }
}
