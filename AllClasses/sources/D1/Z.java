package D1;

import java.io.FileOutputStream;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class Z extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public FileOutputStream f1436a;

    /* renamed from: b, reason: collision with root package name */
    public FileOutputStream f1437b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1438c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f1439d;

    /* renamed from: e, reason: collision with root package name */
    public int f1440e;

    public Z(a0 r12, AbstractC1783c r22) {
        this.f1439d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1438c = r22;
        this.f1440e |= Integer.MIN_VALUE;
        return this.f1439d.b(null, this);
    }
}
