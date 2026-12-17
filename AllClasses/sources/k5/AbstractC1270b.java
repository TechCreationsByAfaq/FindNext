package k5;

import L3.c;
import java.util.logging.Logger;

/* renamed from: k5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1270b {

    /* renamed from: a, reason: collision with root package name */
    public static final c f12968a = null;

    static {
        Logger.getLogger(AbstractC1270b.class.getName());
        if (D5.b.E(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) == true) goto L5;
        Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
    L5:
        f12968a = new c("internal-stub-type", 14);
    }
}
