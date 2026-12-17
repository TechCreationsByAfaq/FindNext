package O5;

import s5.InterfaceC1690d;
import u5.AbstractC1783c;

/* renamed from: O5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0389o extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public C0379e f4723a;

    /* renamed from: b, reason: collision with root package name */
    public Object f4724b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4725c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0379e f4726d;

    /* renamed from: e, reason: collision with root package name */
    public int f4727e;

    public C0389o(C0379e r12, InterfaceC1690d r22) {
        this.f4726d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f4725c = r22;
        this.f4727e |= Integer.MIN_VALUE;
        return this.f4726d.b(null, this);
    }
}
