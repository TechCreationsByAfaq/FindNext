package r;

import androidx.datastore.preferences.protobuf.c0;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: r.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1596e extends C1590H implements Map {

    /* renamed from: d, reason: collision with root package name */
    public c0 f15022d;

    /* renamed from: e, reason: collision with root package name */
    public C1593b f15023e;

    /* renamed from: f, reason: collision with root package name */
    public C1595d f15024f;

    @Override // java.util.Map
    public final Set entrySet() {
        c0 r02 = this.f15022d;
        if (r02 != null) goto L6;
        c0 r03 = new c0(this, 2);
        this.f15022d = r03;
        return r03;
    L6:
        return r02;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C1593b r02 = this.f15023e;
        if (r02 != null) goto L6;
        C1593b r03 = new C1593b(this);
        this.f15023e = r03;
        return r03;
    L6:
        return r02;
    }

    public final boolean l(Collection r22) {
        Iterator r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L9;
        if (super.containsKey(r23.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    public final boolean m(Collection r32) {
        int r02 = this.f15007c;
        Iterator r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L7;
        super.remove(r33.next());
        goto L4
    L7:
        if (r02 == this.f15007c) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.util.Map
    public final void putAll(Map r52) {
        int r02 = this.f15007c;
        int r12 = r52.size() + r02;
        int r03 = this.f15007c;
        int[] r22 = this.f15005a;
        if (r22.length >= r12) goto L6;
        int[] r23 = Arrays.copyOf(r22, r12);
        kotlin.jvm.internal.l.f(r23, "copyOf(this, newSize)");
        this.f15005a = r23;
        Object[] r13 = Arrays.copyOf(this.f15006b, r12 * 2);
        kotlin.jvm.internal.l.f(r13, "copyOf(this, newSize)");
        this.f15006b = r13;
    L6:
        if (this.f15007c != r03) goto L13;
        Iterator r53 = r52.entrySet().iterator();
    L9:
        if (r53.hasNext() == false) goto L11;
        Map.Entry r04 = (Map.Entry) r53.next();
        put(r04.getKey(), r04.getValue());
        goto L9
    L11:
        return;
    L13:
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Map
    public final Collection values() {
        C1595d r02 = this.f15024f;
        if (r02 != null) goto L6;
        C1595d r03 = new C1595d(this);
        this.f15024f = r03;
        return r03;
    L6:
        return r02;
    }
}
