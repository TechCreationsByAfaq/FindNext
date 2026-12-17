package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: c, reason: collision with root package name */
    public static final U f9195c = null;

    /* renamed from: a, reason: collision with root package name */
    public final F f9196a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f9197b;

    static {
        f9195c = new U();
    }

    public U() {
        this.f9197b = new ConcurrentHashMap();
        this.f9196a = new F();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.datastore.preferences.protobuf.O] */
    /* JADX WARN: Type inference failed for: r4v8, types: [androidx.datastore.preferences.protobuf.O] */
    public final X a(Class r10) {
        AbstractC0682x.a(r10, "messageType");
        ConcurrentHashMap r02 = this.f9197b;
        X r12 = (X) r02.get(r10);
        if (r12 != null) goto L51;
        F r13 = this.f9196a;
        r13.getClass();
        Class r22 = Y.f9205a;
        if (AbstractC0680v.class.isAssignableFrom(r10) == true) goto L13;
        Class r32 = Y.f9205a;
        if (r32 == null) goto L13;
        if (r32.isAssignableFrom(r10) == true) goto L13;
        throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    L13:
        W r33 = ((E) r13.f9167a).a(r10);
        if ((r33.f9204d & 2) != 2) goto L25;
        boolean r14 = AbstractC0680v.class.isAssignableFrom(r10);
        AbstractC0680v r23 = r33.f9201a;
        if (r14 == false) goto L18;
        N r42 = new O(Y.f9207c, AbstractC0675p.f9274a, r23);
    L21:
        N r15 = r42;
    L46:
        X r102 = (X) r02.putIfAbsent(r10, r15);
        if (r102 != null) goto L53;
        return r15;
    L53:
        return r102;
    L18:
        f0 r16 = Y.f9206b;
        C0674o r34 = AbstractC0675p.f9275b;
        if (r34 == null) goto L23;
        r42 = new O(r16, r34, r23);
        goto L21
    L23:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    L25:
        if (AbstractC0680v.class.isAssignableFrom(r10) == false) goto L35;
        P r17 = Q.f9194b;
        C r52 = D.f9164b;
        f0 r6 = Y.f9207c;
        if (AbstractC1756i.e(r33.d()) == 1) goto L29;
        C0674o r7 = AbstractC0675p.f9274a;
    L30:
        J r8 = K.f9175b;
        int[] r24 = N.f9177n;
        if ((r33 instanceof W) == false) goto L33;
        r15 = N.x(r33, r17, r52, r6, r7, r8);
        goto L46
    L33:
        r33.getClass();
        throw new ClassCastException();
    L29:
        r7 = null;
        goto L30
    L35:
        P r18 = Q.f9193a;
        C r62 = D.f9163a;
        f0 r72 = Y.f9206b;
        if (AbstractC1756i.e(r33.d()) == 1) goto L42;
        C0674o r25 = AbstractC0675p.f9275b;
        if (r25 == null) goto L41;
    L43:
        J r82 = K.f9174a;
        int[] r43 = N.f9177n;
        if ((r33 instanceof W) == false) goto L49;
        r15 = N.x(r33, r18, r62, r72, r25, r82);
        goto L46
    L49:
        r33.getClass();
        throw new ClassCastException();
    L41:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    L42:
        r25 = null;
        goto L43
    L51:
        return r12;
    }
}
