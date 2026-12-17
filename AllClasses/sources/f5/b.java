package F5;

import E0.C0195j0;
import java.util.Random;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: c, reason: collision with root package name */
    public final C0195j0 f2309c;

    public b() {
        this.f2309c = new C0195j0(1);
    }

    @Override // F5.a
    public final Random a() {
        Object r02 = this.f2309c.get();
        l.f(r02, "get(...)");
        return (Random) r02;
    }
}
