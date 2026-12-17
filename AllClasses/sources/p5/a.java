package P5;

import O5.InterfaceC0383i;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class a extends CancellationException {

    /* renamed from: a, reason: collision with root package name */
    public final transient InterfaceC0383i f5602a;

    public a(InterfaceC0383i r22) {
        super("Flow was aborted, no more elements needed");
        this.f5602a = r22;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
