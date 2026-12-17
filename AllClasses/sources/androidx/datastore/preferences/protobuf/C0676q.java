package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0676q {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9276c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Z f9277a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9278b;

    static {
        new C0676q(0);
    }

    public C0676q() {
        this.f9277a = Z.h();
    }

    public static void b(C0671l r22, s0 r32, int r42, Object r52) {
        if (r32 != s0.f9287d) goto L5;
        r22.Q0(r42, 3);
        ((AbstractC0660a) r52).b(r22);
        r22.Q0(r42, 4);
        return;
    L5:
        r22.Q0(r42, r32.f9291b);
        switch(r32.ordinal()) {
            case 0: goto L31;
            case 1: goto L30;
            case 2: goto L29;
            case 3: goto L28;
            case 4: goto L27;
            case 5: goto L26;
            case 6: goto L25;
            case 7: goto L24;
            case 8: goto L21;
            case 9: goto L19;
            case 10: goto L18;
            case 11: goto L15;
            case 12: goto L13;
            case 13: goto L12;
            case 14: goto L11;
            case 15: goto L10;
            case 16: goto L9;
            case 17: goto L8;
            default: goto L53;
        };
    L8:
        long r33 = ((Long) r52).longValue();
        long r02 = r33 << 1;
        r22.U0((r33 >> 63) ^ r02);
        return;
    L9:
        int r34 = ((Integer) r52).intValue();
        int r43 = r34 << 1;
        r22.S0((r34 >> 31) ^ r43);
        return;
    L10:
        r22.L0(((Long) r52).longValue());
        return;
    L11:
        r22.J0(((Integer) r52).intValue());
        return;
    L12:
        r22.N0(((Integer) r52).intValue());
        return;
    L13:
        r22.S0(((Integer) r52).intValue());
        return;
    L18:
        AbstractC0660a r53 = (AbstractC0660a) r52;
        r22.getClass();
        r22.S0(((AbstractC0680v) r53).a(null));
        r53.b(r22);
        return;
    L19:
        ((AbstractC0660a) r52).b(r22);
        return;
    L24:
        r22.D0(((Boolean) r52).booleanValue() ? 1 : 0);
        return;
    L25:
        r22.J0(((Integer) r52).intValue());
        return;
    L26:
        r22.L0(((Long) r52).longValue());
        return;
    L27:
        r22.N0(((Integer) r52).intValue());
        return;
    L28:
        r22.U0(((Long) r52).longValue());
        return;
    L29:
        r22.U0(((Long) r52).longValue());
        return;
    L30:
        r22.J0(Float.floatToRawIntBits(((Float) r52).floatValue()));
        return;
    L31:
        r22.L0(Double.doubleToRawLongBits(((Double) r52).doubleValue()));
        return;
    L53:
        return;
    L15:
        if ((r52 instanceof C0666g) == false) goto L17;
        r22.H0((C0666g) r52);
        return;
    L17:
        byte[] r54 = (byte[]) r52;
        int r35 = r54.length;
        r22.S0(r35);
        r22.E0(r54, 0, r35);
        return;
    L21:
        if ((r52 instanceof C0666g) == false) goto L23;
        r22.H0((C0666g) r52);
        return;
    L23:
        r22.P0((String) r52);
    }

    public final void a() {
        if (this.f9278b == false) goto L5;
        return;
    L5:
        Z r02 = this.f9277a;
        int r12 = r02.f9209a.size();
        int r32 = 0;
    L6:
        if (r32 >= r12) goto L12;
        Map.Entry r42 = r02.e(r32);
        if ((r42.getValue() instanceof AbstractC0680v) == false) goto L10;
        AbstractC0680v r43 = (AbstractC0680v) r42.getValue();
        r43.getClass();
        U r52 = U.f9195c;
        r52.getClass();
        r52.a(r43.getClass()).b(r43);
        r43.j();
    L10:
        r32 = r32 + 1;
        goto L6
    L12:
        if (r02.f9211c == true) goto L23;
        if (r02.f9209a.size() > 0) goto L20;
        Iterator r13 = r02.f().iterator();
        if (r13.hasNext() == false) goto L23;
        ((Map.Entry) r13.next()).getKey().getClass();
        throw new ClassCastException();
    L20:
        r02.e(0).getKey().getClass();
        throw new ClassCastException();
    L23:
        if (r02.f9211c == false) goto L25;
    L33:
        this.f9278b = true;
        return;
    L25:
        if (r02.f9210b.isEmpty() == false) goto L27;
        Map r14 = Collections.emptyMap();
    L28:
        r02.f9210b = r14;
        if (r02.f9213e.isEmpty() == false) goto L31;
        Map r15 = Collections.emptyMap();
    L32:
        r02.f9213e = r15;
        r02.f9211c = true;
        goto L33
    L31:
        r15 = Collections.unmodifiableMap(r02.f9213e);
        goto L32
    L27:
        r14 = Collections.unmodifiableMap(r02.f9210b);
        goto L28
    }

    public final Object clone() {
        C0676q r02 = new C0676q();
        Z r12 = this.f9277a;
        if (r12.f9209a.size() > 0) goto L13;
        Iterator r13 = r12.f().iterator();
        if (r13.hasNext() == true) goto L7;
        return r02;
    L7:
        Map.Entry r03 = (Map.Entry) r13.next();
        if (r03.getKey() != null) goto L12;
        r03.getValue();
        throw null;
    L12:
        throw new ClassCastException();
    L13:
        Map.Entry r04 = r12.e(0);
        if (r04.getKey() != null) goto L18;
        r04.getValue();
        throw null;
    L18:
        throw new ClassCastException();
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof C0676q) == true) goto L10;
        return false;
    L10:
        return this.f9277a.equals(((C0676q) r22).f9277a);
    }

    public final int hashCode() {
        return this.f9277a.hashCode();
    }

    public C0676q(int r12) {
        this.f9277a = Z.h();
        a();
        a();
    }
}
