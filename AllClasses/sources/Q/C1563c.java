package q;

import java.util.Map;

/* renamed from: q.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1563c implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final Object f14927a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f14928b;

    /* renamed from: c, reason: collision with root package name */
    public C1563c f14929c;

    /* renamed from: d, reason: collision with root package name */
    public C1563c f14930d;

    public C1563c(Object r12, Object r22) {
        this.f14927a = r12;
        this.f14928b = r22;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1563c) == true) goto L8;
        return false;
    L8:
        C1563c r53 = (C1563c) r52;
        Object r12 = r53.f14927a;
        if (this.f14927a.equals(r12) == false) goto L14;
        if (this.f14928b.equals(r53.f14928b) == false) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f14927a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f14928b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f14927a.hashCode() ^ this.f14928b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r22) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f14927a + "=" + this.f14928b;
    }
}
