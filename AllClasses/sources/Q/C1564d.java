package q;

import java.util.Iterator;

/* renamed from: q.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1564d extends AbstractC1565e implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public C1563c f14931a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f14932b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1566f f14933c;

    public C1564d(C1566f r12) {
        this.f14933c = r12;
        this.f14932b = true;
    }

    @Override // q.AbstractC1565e
    public final void a(C1563c r22) {
        C1563c r02 = this.f14931a;
        if (r22 != r02) goto L10;
        C1563c r23 = r02.f14930d;
        this.f14931a = r23;
        if (r23 != null) goto L7;
        boolean r24 = true;
    L8:
        this.f14932b = r24;
        return;
    L7:
        r24 = false;
        goto L8
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f14932b == true) goto L5;
        C1563c r02 = this.f14931a;
        if (r02 != null) goto L11;
        return false;
    L11:
        if (r02.f14929c != null) goto L13;
        return false;
    L13:
        return true;
    L5:
        if (this.f14933c.f14934a != null) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f14932b == false) goto L5;
        this.f14932b = false;
        this.f14931a = this.f14933c.f14934a;
    L11:
        return this.f14931a;
    L5:
        C1563c r02 = this.f14931a;
        if (r02 == null) goto L8;
        C1563c r03 = r02.f14929c;
    L9:
        this.f14931a = r03;
        goto L11
    L8:
        r03 = null;
        goto L9
    }
}
