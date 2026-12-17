package Y2;

import java.util.AbstractMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class j extends e {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f7468c;

    public j(k r12) {
        this.f7468c = r12;
    }

    @Override // java.util.List
    public final Object get(int r32) {
        k r02 = this.f7468c;
        v0.c.s(r32, r02.f7471f);
        int r33 = r32 * 2;
        Object[] r03 = r02.f7470e;
        Object r12 = r03[r33];
        Objects.requireNonNull(r12);
        Object r34 = r03[r33 + 1];
        Objects.requireNonNull(r34);
        return new AbstractMap.SimpleImmutableEntry(r12, r34);
    }

    @Override // Y2.a
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7468c.f7471f;
    }
}
