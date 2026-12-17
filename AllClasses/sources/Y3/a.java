package Y3;

import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ReferenceQueue f7492a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f7493b;

    public a() {
        this.f7492a = new ReferenceQueue();
        this.f7493b = Collections.synchronizedSet(new HashSet());
    }
}
