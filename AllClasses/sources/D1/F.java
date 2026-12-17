package D1;

import java.io.Serializable;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class F extends AbstractC1783c {

    /* renamed from: a, reason: collision with root package name */
    public Object f1348a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1349b;

    /* renamed from: c, reason: collision with root package name */
    public Serializable f1350c;

    /* renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.x f1351d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1352e;

    /* renamed from: f, reason: collision with root package name */
    public int f1353f;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f1354l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Q f1355m;

    /* renamed from: n, reason: collision with root package name */
    public int f1356n;

    public F(Q r12, AbstractC1783c r22) {
        this.f1355m = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        this.f1354l = r22;
        this.f1356n |= Integer.MIN_VALUE;
        return Q.g(this.f1355m, false, this);
    }
}
