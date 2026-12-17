package D1;

import java.io.FileInputStream;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class S extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public Object f1406a;

    /* renamed from: b, reason: collision with root package name */
    public FileInputStream f1407b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1408c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T f1409d;

    /* renamed from: e, reason: collision with root package name */
    public int f1410e;

    public S(T r12, AbstractC1783c r22) {
        this.f1409d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1408c = r22;
        this.f1410e |= Integer.MIN_VALUE;
        return T.a(this.f1409d, this);
    }
}
