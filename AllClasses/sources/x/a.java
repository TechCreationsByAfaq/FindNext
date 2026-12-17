package X;

import java.util.Map;

/* loaded from: classes.dex */
public class a implements Map.Entry, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f7218a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7219b;

    public a(Object r12, Object r22) {
        this.f7218a = r12;
        this.f7219b = r22;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object r42) {
        if ((r42 instanceof Map.Entry) == false) goto L5;
        Map.Entry r43 = (Map.Entry) r42;
    L7:
        if (r43 != null) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(r43.getKey(), this.f7218a) == true) goto L11;
        return false;
    L11:
        if (kotlin.jvm.internal.l.c(r43.getValue(), getValue()) == false) goto L16;
        return true;
    L16:
        return false;
    L5:
        r43 = null;
        goto L7
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f7218a;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f7219b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int r02 = 0;
        Object r12 = this.f7218a;
        if (r12 == null) goto L5;
        int r13 = r12.hashCode();
    L6:
        Object r22 = getValue();
        if (r22 == null) goto L10;
        r02 = r22.hashCode();
    L10:
        return r02 ^ r13;
    L5:
        r13 = 0;
        goto L6
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object r22) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(this.f7218a);
        r02.append('=');
        r02.append(getValue());
        return r02.toString();
    }
}
