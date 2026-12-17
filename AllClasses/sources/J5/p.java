package J5;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class p implements Iterable, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f3154a;

    public p(g r12) {
        this.f3154a = r12;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new K5.b(this.f3154a);
    }
}
