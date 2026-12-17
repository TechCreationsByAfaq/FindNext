package c5;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import s5.AbstractC1693g;

/* renamed from: c5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0814b {

    /* renamed from: b, reason: collision with root package name */
    public static final C0814b f9926b = null;

    /* renamed from: a, reason: collision with root package name */
    public final IdentityHashMap f9927a;

    static {
        f9926b = new C0814b(new IdentityHashMap());
    }

    public C0814b(IdentityHashMap r12) {
        this.f9927a = r12;
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 != null) goto L8;
    L23:
        return false;
    L8:
        if (C0814b.class != r6.getClass()) goto L23;
        IdentityHashMap r22 = this.f9927a;
        int r32 = r22.size();
        IdentityHashMap r62 = ((C0814b) r6).f9927a;
        if (r32 == r62.size()) goto L13;
        return false;
    L13:
        Iterator r23 = r22.entrySet().iterator();
    L15:
        if (r23.hasNext() == false) goto L22;
        Map.Entry r33 = (Map.Entry) r23.next();
        if (r62.containsKey(r33.getKey()) == false) goto L18;
        if (AbstractC1693g.x(r33.getValue(), r62.get(r33.getKey())) == true) goto L15;
        return false;
    L18:
        return false;
    L22:
        return true;
    }

    public final int hashCode() {
        Iterator r02 = this.f9927a.entrySet().iterator();
        int r22 = 0;
    L4:
        if (r02.hasNext() == false) goto L6;
        Map.Entry r32 = (Map.Entry) r02.next();
        r22 = r22 + Arrays.hashCode(new Object[]{r32.getKey(), r32.getValue()});
        goto L4
    L6:
        return r22;
    }

    public final String toString() {
        return this.f9927a.toString();
    }
}
