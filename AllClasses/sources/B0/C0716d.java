package b0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p5.AbstractC1557w;

/* renamed from: b0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0716d extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public static final C0716d f9442b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0716d f9443c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9444a;

    static {
        f9442b = new C0716d(2, 0);
        f9443c = new C0716d(2, 1);
    }

    public /* synthetic */ C0716d(int r12, int r22) {
        this.f9444a = r22;
        super(r12);
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        switch(this.f9444a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C0714b r43 = (C0714b) r42;
        return r52;
    L6:
        C0714b r44 = (C0714b) r42;
        C0719g r53 = (C0719g) r52;
        LinkedHashMap r45 = AbstractC1557w.d0(r53.f9452a);
        Iterator r54 = r53.f9453b.values().iterator();
    L8:
        if (r54.hasNext() == false) goto L16;
        C0718f r02 = (C0718f) r54.next();
        if (r02.f9449b == false) goto L8;
        Map r12 = r02.f9450c.a();
        boolean r22 = r12.isEmpty();
        Object r03 = r02.f9448a;
        if (r22 == true) goto L13;
        r45.put(r03, r12);
        goto L8
    L13:
        r45.remove(r03);
        goto L8
    L16:
        if (r45.isEmpty() == false) goto L27;
        return null;
    L27:
        return r45;
    }
}
