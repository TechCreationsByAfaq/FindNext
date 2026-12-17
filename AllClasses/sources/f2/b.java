package f2;

import S0.r;
import android.content.Context;
import m2.InterfaceC1365a;

/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11950a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1365a f11951b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1365a f11952c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11953d;

    public b(Context r12, InterfaceC1365a r22, InterfaceC1365a r32, String r42) {
        if (r12 == null) goto L19;
        this.f11950a = r12;
        if (r22 == null) goto L17;
        this.f11951b = r22;
        if (r32 == null) goto L15;
        this.f11952c = r32;
        if (r42 == null) goto L13;
        this.f11953d = r42;
        return;
    L13:
        throw new NullPointerException("Null backendName");
    L15:
        throw new NullPointerException("Null monotonicClock");
    L17:
        throw new NullPointerException("Null wallClock");
    L19:
        throw new NullPointerException("Null applicationContext");
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof c) == false) goto L18;
        c r53 = (c) r52;
        Context r12 = ((b) r53).f11950a;
        if (this.f11950a.equals(r12) == false) goto L17;
        b r54 = (b) r53;
        if (this.f11951b.equals(r54.f11951b) == false) goto L17;
        if (this.f11952c.equals(r54.f11952c) == false) goto L17;
        if (this.f11953d.equals(r54.f11953d) == false) goto L17;
        return true;
    L17:
        return false;
    L18:
        return false;
    }

    public final int hashCode() {
        return ((((((this.f11950a.hashCode() ^ 1000003) * 1000003) ^ this.f11951b.hashCode()) * 1000003) ^ this.f11952c.hashCode()) * 1000003) ^ this.f11953d.hashCode();
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("CreationContext{applicationContext=");
        r02.append(this.f11950a);
        r02.append(", wallClock=");
        r02.append(this.f11951b);
        r02.append(", monotonicClock=");
        r02.append(this.f11952c);
        r02.append(", backendName=");
        return r.u(r02, this.f11953d, "}");
    }
}
