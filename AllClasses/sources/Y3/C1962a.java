package y3;

import java.util.ArrayList;
import java.util.Iterator;
import u.AbstractC1756i;

/* renamed from: y3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1962a {

    /* renamed from: e, reason: collision with root package name */
    public static final C1964c f17052e = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f17053a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17054b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f17055c;

    /* renamed from: d, reason: collision with root package name */
    public final C1964c f17056d;

    static {
        f17052e = new C1964c(0, C1963b.f17057d);
    }

    public C1962a(int r12, String r22, ArrayList r32, C1964c r42) {
        this.f17053a = r12;
        if (r22 == null) goto L11;
        this.f17054b = r22;
        this.f17055c = r32;
        if (r42 == null) goto L9;
        this.f17056d = r42;
        return;
    L9:
        throw new NullPointerException("Null indexState");
    L11:
        throw new NullPointerException("Null collectionGroup");
    }

    public final C1965d a() {
        Iterator r02 = this.f17055c.iterator();
    L4:
        if (r02.hasNext() == false) goto L8;
        C1965d r12 = (C1965d) r02.next();
        if (AbstractC1756i.c(r12.f17065b, 3) == false) goto L4;
        return r12;
    L8:
        return null;
    }

    public final ArrayList b() {
        ArrayList r02 = new ArrayList();
        Iterator r12 = this.f17055c.iterator();
    L4:
        if (r12.hasNext() == false) goto L8;
        C1965d r22 = (C1965d) r12.next();
        if (AbstractC1756i.c(r22.f17065b, 3) == true) goto L4;
        r02.add(r22);
        goto L4
    L8:
        return r02;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1962a) == false) goto L18;
        C1962a r53 = (C1962a) r52;
        int r12 = r53.f17053a;
        if (this.f17053a != r12) goto L17;
        if (this.f17054b.equals(r53.f17054b) == false) goto L17;
        if (this.f17055c.equals(r53.f17055c) == false) goto L17;
        if (this.f17056d.equals(r53.f17056d) == false) goto L17;
        return true;
    L17:
        return false;
    L18:
        return false;
    }

    public final int hashCode() {
        int r12 = (((((this.f17053a ^ 1000003) * 1000003) ^ this.f17054b.hashCode()) * 1000003) ^ this.f17055c.hashCode()) * 1000003;
        return this.f17056d.hashCode() ^ r12;
    }

    public final String toString() {
        return "FieldIndex{indexId=" + this.f17053a + ", collectionGroup=" + this.f17054b + ", segments=" + this.f17055c + ", indexState=" + this.f17056d + "}";
    }
}
