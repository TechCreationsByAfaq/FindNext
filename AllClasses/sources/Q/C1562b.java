package q;

import java.util.Iterator;

/* renamed from: q.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1562b extends AbstractC1565e implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public C1563c f14924a;

    /* renamed from: b, reason: collision with root package name */
    public C1563c f14925b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14926c;

    public C1562b(C1563c r12, C1563c r22, int r32) {
        this.f14926c = r32;
        this.f14924a = r22;
        this.f14925b = r12;
    }

    @Override // q.AbstractC1565e
    public final void a(C1563c r42) {
        C1563c r12 = null;
        if (this.f14924a == r42) goto L5;
    L7:
        C1563c r02 = this.f14924a;
        if (r02 == r42) goto L10;
    L14:
        C1563c r03 = this.f14925b;
        if (r03 != r42) goto L23;
        C1563c r43 = this.f14924a;
        if (r03 == r43) goto L21;
        if (r43 == null) goto L21;
        r12 = b(r03);
    L21:
        this.f14925b = r12;
        return;
    L23:
        return;
    L10:
        switch(this.f14926c) {
            case 0: goto L12;
            default: goto L11;
        };
    L11:
        C1563c r04 = r02.f14929c;
    L13:
        this.f14924a = r04;
        goto L14
    L12:
        r04 = r02.f14930d;
        goto L13
    L5:
        if (r42 != this.f14925b) goto L7;
        this.f14925b = null;
        this.f14924a = null;
        goto L7
    }

    public final C1563c b(C1563c r22) {
        switch(this.f14926c) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return r22.f14930d;
    L7:
        return r22.f14929c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f14925b == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1563c r02 = this.f14925b;
        C1563c r12 = this.f14924a;
        if (r02 == r12) goto L7;
        if (r12 == null) goto L7;
        C1563c r13 = b(r02);
    L8:
        this.f14925b = r13;
        return r02;
    L7:
        r13 = null;
        goto L8
    }
}
