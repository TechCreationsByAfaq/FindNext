package m3;

import java.util.AbstractMap;
import java.util.Iterator;

/* renamed from: m3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1366a implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13408a;

    /* renamed from: b, reason: collision with root package name */
    public int f13409b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Iterable f13410c;

    public C1366a(C1367b r22, int r32) {
        this.f13408a = 0;
        this.f13410c = r22;
        this.f13409b = r32;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch(this.f13408a) {
            case 0: goto L10;
            default: goto L5;
        };
    L5:
        if (this.f13409b < 0) goto L7;
        return true;
    L7:
        return false;
    L10:
        if (this.f13409b >= ((C1367b) this.f13410c).f13411a.length) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch(this.f13408a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        int r02 = this.f13409b;
        C1372g r12 = new C1372g();
        Math.pow(2.0d, r02);
        this.f13409b--;
        return r12;
    L6:
        C1367b r03 = (C1367b) this.f13410c;
        Object[] r13 = r03.f13411a;
        int r22 = this.f13409b;
        Object r14 = r13[r22];
        Object r04 = r03.f13412b[r22];
        this.f13409b = r22 + 1;
        return new AbstractMap.SimpleImmutableEntry(r14, r04);
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch(this.f13408a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        return;
    L6:
        throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
    }

    public C1366a(k r22) {
        this.f13408a = 1;
        this.f13410c = r22;
        this.f13409b = r22.f13424b - 1;
    }

    private final void a() {
    }
}
