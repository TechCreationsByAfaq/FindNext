package e5;

import c5.C0830s;
import java.net.SocketAddress;
import java.util.List;

/* renamed from: e5.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1069p0 {

    /* renamed from: a, reason: collision with root package name */
    public List f11753a;

    /* renamed from: b, reason: collision with root package name */
    public int f11754b;

    /* renamed from: c, reason: collision with root package name */
    public int f11755c;

    public SocketAddress a() {
        if (c() == false) goto L7;
        return (SocketAddress) ((C0830s) this.f11753a.get(this.f11754b)).f10046a.get(this.f11755c);
    L7:
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public boolean b() {
        if (c() == true) goto L5;
        return false;
    L5:
        C0830s r02 = (C0830s) this.f11753a.get(this.f11754b);
        int r22 = this.f11755c + 1;
        this.f11755c = r22;
        if (r22 < r02.f10046a.size()) goto L11;
        int r03 = this.f11754b + 1;
        this.f11754b = r03;
        this.f11755c = 0;
        if (r03 < this.f11753a.size()) goto L10;
        return false;
    L10:
        return true;
    L11:
        return true;
    }

    public boolean c() {
        if (this.f11754b >= this.f11753a.size()) goto L5;
        return true;
    L5:
        return false;
    }

    public void d() {
        this.f11754b = 0;
        this.f11755c = 0;
    }

    public boolean e(SocketAddress r52) {
        int r12 = 0;
    L4:
        if (r12 >= this.f11753a.size()) goto L10;
        int r22 = ((C0830s) this.f11753a.get(r12)).f10046a.indexOf(r52);
        if (r22 != (-1)) goto L8;
        r12 = r12 + 1;
        goto L4
    L8:
        this.f11754b = r12;
        this.f11755c = r22;
        return true;
    L10:
        return false;
    }
}
