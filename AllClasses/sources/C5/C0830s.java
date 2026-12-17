package c5;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: c5.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0830s {

    /* renamed from: d, reason: collision with root package name */
    public static final C0813a f10045d = null;

    /* renamed from: a, reason: collision with root package name */
    public final List f10046a;

    /* renamed from: b, reason: collision with root package name */
    public final C0814b f10047b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10048c;

    static {
        f10045d = new C0813a("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    }

    public C0830s(SocketAddress r42) {
        C0814b r02 = C0814b.f9926b;
        List r43 = Collections.singletonList(r42);
        v0.c.p("addrs is empty", !r43.isEmpty());
        List r44 = Collections.unmodifiableList(new ArrayList(r43));
        this.f10046a = r44;
        v0.c.t(r02, "attrs");
        this.f10047b = r02;
        this.f10048c = r44.hashCode();
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof C0830s) == true) goto L8;
        return false;
    L8:
        C0830s r72 = (C0830s) r7;
        List r12 = this.f10046a;
        if (r12.size() == r72.f10046a.size()) goto L11;
        return false;
    L11:
        int r32 = 0;
    L13:
        if (r32 >= r12.size()) goto L19;
        if (((SocketAddress) r12.get(r32)).equals(r72.f10046a.get(r32)) == false) goto L16;
        r32 = r32 + 1;
        goto L13
    L16:
        return false;
    L19:
        if (this.f10047b.equals(r72.f10047b) == true) goto L21;
        return false;
    L21:
        return true;
    }

    public final int hashCode() {
        return this.f10048c;
    }

    public final String toString() {
        return "[" + this.f10046a + "/" + this.f10047b + "]";
    }
}
