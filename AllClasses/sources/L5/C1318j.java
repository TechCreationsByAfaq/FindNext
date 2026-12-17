package l5;

import c5.C0830s;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: l5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1318j {

    /* renamed from: a, reason: collision with root package name */
    public final String[] f13209a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13210b;

    public C1318j(C0830s r52) {
        v0.c.t(r52, "eag");
        List r53 = r52.f10046a;
        this.f13209a = new String[r53.size()];
        Iterator r54 = r53.iterator();
        int r02 = 0;
    L4:
        if (r54.hasNext() == false) goto L6;
        SocketAddress r12 = (SocketAddress) r54.next();
        this.f13209a[r02] = r12.toString();
        r02 = r02 + 1;
        goto L4
    L6:
        Arrays.sort(this.f13209a);
        this.f13210b = Arrays.hashCode(this.f13209a);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L9;
        return false;
    L9:
        if ((r52 instanceof C1318j) == true) goto L11;
        return false;
    L11:
        C1318j r53 = (C1318j) r52;
        if (r53.f13210b != this.f13210b) goto L18;
        String[] r54 = r53.f13209a;
        int r12 = r54.length;
        String[] r22 = this.f13209a;
        if (r12 != r22.length) goto L18;
        return Arrays.equals(r54, r22);
    L18:
        return false;
    }

    public final int hashCode() {
        return this.f13210b;
    }

    public final String toString() {
        return Arrays.toString(this.f13209a);
    }
}
