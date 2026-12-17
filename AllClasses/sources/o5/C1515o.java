package o5;

import java.io.Serializable;

/* renamed from: o5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1515o implements InterfaceC1505e, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.m f14138a;

    /* renamed from: b, reason: collision with root package name */
    public Object f14139b;

    @Override // o5.InterfaceC1505e
    public final boolean a() {
        if (this.f14139b == C1513m.f14136a) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [B5.a, java.lang.Object, kotlin.jvm.internal.m] */
    @Override // o5.InterfaceC1505e
    public final Object getValue() {
        if (this.f14139b != C1513m.f14136a) goto L6;
        ?? r02 = this.f14138a;
        kotlin.jvm.internal.l.d(r02);
        this.f14139b = r02.invoke();
        this.f14138a = null;
    L6:
        return this.f14139b;
    }

    public final String toString() {
        if (a() == true) goto L7;
        return "Lazy value not initialized yet.";
    L7:
        return String.valueOf(getValue());
    }
}
