package c0;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes.dex */
public final class w implements Map.Entry, C5.d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f9729a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9730b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f9731c;

    public w(x r22) {
        this.f9731c = r22;
        Map.Entry r02 = r22.f9735d;
        kotlin.jvm.internal.l.d(r02);
        this.f9729a = r02.getKey();
        Map.Entry r23 = r22.f9735d;
        kotlin.jvm.internal.l.d(r23);
        this.f9730b = r23.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f9729a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f9730b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r42) {
        x r02 = this.f9731c;
        if (r02.f9732a.b().f9706d != r02.f9734c) goto L7;
        Object r12 = this.f9730b;
        r02.f9732a.put(this.f9729a, r42);
        this.f9730b = r42;
        return r12;
    L7:
        throw new ConcurrentModificationException();
    }
}
