package X;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b extends a implements C5.d {

    /* renamed from: c, reason: collision with root package name */
    public final h f7220c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7221d;

    public b(h r12, Object r22, Object r32) {
        super(r22, r32);
        this.f7220c = r12;
        this.f7221d = r32;
    }

    @Override // X.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f7221d;
    }

    @Override // X.a, java.util.Map.Entry
    public final Object setValue(Object r7) {
        Object r02 = this.f7221d;
        this.f7221d = r7;
        f r12 = (f) this.f7220c.f7241b;
        e r22 = r12.f7234d;
        Object r32 = this.f7218a;
        if (r22.containsKey(r32) == false) goto L17;
        boolean r42 = r12.f7227c;
        if (r42 == false) goto L15;
        if (r42 == false) goto L14;
        o r43 = r12.f7225a[r12.f7226b];
        Object r44 = r43.f7251a[r43.f7253c];
        r22.put(r32, r7);
        if (r44 == null) goto L11;
        int r33 = r44.hashCode();
    L12:
        r12.e(r33, r22.f7230c, r44, 0);
    L16:
        r12.f7237l = r22.f7232e;
        goto L17
    L11:
        r33 = 0;
        goto L12
    L14:
        throw new NoSuchElementException();
    L15:
        r22.put(r32, r7);
    L17:
        return r02;
    }
}
