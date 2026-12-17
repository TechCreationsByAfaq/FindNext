package G5;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a extends F5.a {
    @Override // F5.a
    public final Random a() {
        ThreadLocalRandom r02 = ThreadLocalRandom.current();
        l.f(r02, "current(...)");
        return r02;
    }
}
