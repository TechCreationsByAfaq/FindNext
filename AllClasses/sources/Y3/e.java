package Y3;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class e {
    private final Map zza;

    public e() {
        this.zza = new HashMap();
    }

    public abstract Object create(Object r12);

    public Object get(Object r42) {
        Map r02 = this.zza;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zza.containsKey(r42) == false) goto L11;
        Object r43 = this.zza.get(r42);     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r43;
    L11:
        Object r12 = create(r42);     // Catch: Throwable -> L9
        this.zza.put(r42, r12);     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return r12;
    }
}
