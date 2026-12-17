package Y3;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* loaded from: classes.dex */
public final class m extends PhantomReference {

    /* renamed from: a, reason: collision with root package name */
    public final Set f7513a;

    /* renamed from: b, reason: collision with root package name */
    public final l f7514b;

    public /* synthetic */ m(a r22, ReferenceQueue r32, Set r42) {
        l r02 = l.f7512a;
        super(r22, r32);
        this.f7513a = r42;
        this.f7514b = r02;
    }
}
