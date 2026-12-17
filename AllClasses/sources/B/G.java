package B;

import b0.C0714b;
import b0.InterfaceC0715c;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class G extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public static final G f282a = null;

    static {
        f282a = new G(2);
    }

    @Override // B5.e
    public final Object invoke(Object r32, Object r42) {
        C0714b r33 = (C0714b) r32;
        I r43 = (I) r42;
        InterfaceC0715c r34 = (InterfaceC0715c) r43.f289b.getValue();
        if (r34 == null) goto L8;
        Iterator r02 = r43.f290c.iterator();
    L6:
        if (r02.hasNext() == false) goto L8;
        r34.e(r02.next());
    L8:
        Map r35 = r43.f288a.a();
        if (r35.isEmpty() == false) goto L13;
        return null;
    L13:
        return r35;
    }
}
