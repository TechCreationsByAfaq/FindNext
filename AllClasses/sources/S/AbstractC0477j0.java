package S;

/* renamed from: S.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0477j0 {

    /* renamed from: a, reason: collision with root package name */
    public final P f6448a;

    public AbstractC0477j0(B5.a r22) {
        this.f6448a = new P(r22);
    }

    public abstract C0479k0 a(Object r12);

    public T0 b() {
        return this.f6448a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T0 c(C0479k0 r42, T0 r52) {
        G r12 = null;
        if ((r52 instanceof G) == false) goto L8;
        if (r42.f6453d == false) goto L21;
        r12 = (G) r52;
        r12.f6330a.setValue(r42.a());
    L21:
        if (r12 == null) goto L23;
        return r12;
    L23:
        if (r42.f6453d == false) goto L29;
        F0 r02 = r42.f6452c;
        if (r02 != null) goto L27;
        r02 = Q.f6396f;
    L27:
        T0 r53 = new G(C0464d.M(r42.f6454e, r02));
    L31:
        return r53;
    L29:
        r53 = new S0(r42.a());
        goto L31
    L8:
        if ((r52 instanceof S0) == false) goto L19;
        if (r42.f6451b == true) goto L14;
        if (r42.f6454e == null) goto L21;
    L14:
        if (r42.f6453d == true) goto L21;
        S0 r54 = (S0) r52;
        if (kotlin.jvm.internal.l.c(r42.a(), r54.f6398a) == false) goto L21;
        r12 = r54;
        goto L21
    L19:
        if ((r52 instanceof C0502y) == false) goto L21;
        r42.getClass();
        ((C0502y) r52).getClass();
        goto L21
    }
}
