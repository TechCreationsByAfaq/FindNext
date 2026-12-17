package D1;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* renamed from: D1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0161s extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f1528a;

    /* renamed from: b, reason: collision with root package name */
    public int f1529b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0162t f1530c;

    public C0161s(C0162t r12, InterfaceC1690d r22) {
        this.f1530c = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1528a = r22;
        this.f1529b |= Integer.MIN_VALUE;
        return this.f1530c.b(null, this);
    }
}
