package S;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class z0 implements Iterable, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final y0 f6620a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6621b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6622c;

    public z0(y0 r12, int r22, int r32) {
        this.f6620a = r12;
        this.f6621b = r22;
        this.f6622c = r32;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        y0 r02 = this.f6620a;
        if (r02.f6616l != this.f6622c) goto L21;
        HashMap r12 = r02.f6618n;
        C0462c r22 = null;
        int r32 = this.f6621b;
        if (r12 == null) goto L19;
        if (r02.f6615f == true) goto L16;
        if (r32 < 0) goto L14;
        int r42 = r02.f6611b;
        if (r32 >= r42) goto L14;
        ArrayList r52 = r02.f6617m;
        int r43 = C0464d.S(r32, r42, r52);
        if (r43 < 0) goto L14;
        r22 = (C0462c) r52.get(r43);
    L14:
        if (r22 == null) goto L19;
        J r13 = (J) r12.get(r22);
        goto L19
    L16:
        C0464d.x("use active SlotWriter to crate an anchor for location instead");
        throw null;
    L19:
        return new I(r02, r32 + 1, r02.f6610a[(r32 * 5) + 3] + r32);
    L21:
        throw new ConcurrentModificationException();
    }
}
