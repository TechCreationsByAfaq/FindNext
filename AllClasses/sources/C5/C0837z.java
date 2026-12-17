package c5;

import d4.AbstractC0984a;
import e5.C1077s0;
import java.util.Arrays;
import s5.AbstractC1693g;

/* renamed from: c5.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0837z {

    /* renamed from: a, reason: collision with root package name */
    public final String f10061a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC0836y f10062b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10063c;

    /* renamed from: d, reason: collision with root package name */
    public final C1077s0 f10064d;

    public C0837z(String r12, EnumC0836y r22, long r32, C1077s0 r52) {
        this.f10061a = r12;
        this.f10062b = r22;
        this.f10063c = r32;
        this.f10064d = r52;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C0837z) == false) goto L16;
        C0837z r72 = (C0837z) r7;
        String r02 = r72.f10061a;
        if (AbstractC1693g.x(this.f10061a, r02) == true) goto L7;
        return false;
    L7:
        if (AbstractC1693g.x(this.f10062b, r72.f10062b) == true) goto L9;
        return false;
    L9:
        if (this.f10063c == r72.f10063c) goto L11;
        return false;
    L11:
        if (AbstractC1693g.x(null, null) == true) goto L13;
        return false;
    L13:
        if (AbstractC1693g.x(this.f10064d, r72.f10064d) == false) goto L21;
        return true;
    L21:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        Long r02 = Long.valueOf(this.f10063c);
        return Arrays.hashCode(new Object[]{this.f10061a, this.f10062b, r02, null, this.f10064d});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f10061a, "description");
        r02.a(this.f10062b, "severity");
        r02.b("timestampNanos", this.f10063c);
        r02.a(null, "channelRef");
        r02.a(this.f10064d, "subchannelRef");
        return r02.toString();
    }
}
