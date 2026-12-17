package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class C {
    public static void a(long r12, Object r32) {
        AbstractC0661b r13 = (AbstractC0661b) ((InterfaceC0681w) k0.f9261c.h(r12, r32));
        if (r13.f9217a == false) goto L6;
        r13.f9217a = false;
        return;
    }

    public static InterfaceC0681w b(long r22, Object r42) {
        InterfaceC0681w r02 = (InterfaceC0681w) k0.f9261c.h(r22, r42);
        if (((AbstractC0661b) r02).f9217a == true) goto L10;
        V r03 = (V) r02;
        int r12 = r03.f9200c;
        if (r12 != 0) goto L7;
        int r13 = 10;
    L8:
        V r04 = r03.d(r13);
        k0.o(r42, r22, r04);
        return r04;
    L7:
        r13 = r12 * 2;
        goto L8
    L10:
        return r02;
    }
}
