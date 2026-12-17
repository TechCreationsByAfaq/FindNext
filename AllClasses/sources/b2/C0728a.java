package b2;

/* renamed from: b2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0728a extends AbstractC0730c {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f9533a;

    public C0728a(Object r22) {
        if (r22 == null) goto L7;
        this.f9533a = (byte[]) r22;
        return;
    L7:
        throw new NullPointerException("Null payload");
    }

    public final boolean equals(Object r42) {
        if (r42 != this) goto L6;
        return true;
    L6:
        if ((r42 instanceof AbstractC0730c) == false) goto L14;
        C0728a r43 = (C0728a) ((AbstractC0730c) r42);
        r43.getClass();
        byte[] r44 = r43.f9533a;
        if (this.f9533a.equals(r44) == false) goto L13;
        Object r45 = EnumC0731d.f9536b;
        if (r45.equals(r45) == false) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public final int hashCode() {
        int r12 = ((1000003 * 1000003) ^ this.f9533a.hashCode()) * 1000003;
        return EnumC0731d.f9536b.hashCode() ^ r12;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f9533a + ", priority=" + EnumC0731d.f9536b + "}";
    }
}
