package P5;

import e0.AbstractC0990a;
import java.util.concurrent.CancellationException;
import x0.AbstractC1925n;

/* loaded from: classes.dex */
public final class o extends CancellationException {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5637a;

    public /* synthetic */ o(String r12, int r22) {
        this.f5637a = r22;
        super(r12);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch(this.f5637a) {
            case 0: goto L14;
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        setStackTrace(AbstractC1925n.f16746b);
        return this;
    L6:
        setStackTrace(new StackTraceElement[0]);
        return this;
    L8:
        setStackTrace(new StackTraceElement[0]);
        return this;
    L10:
        setStackTrace(AbstractC0990a.f11139e);
        return this;
    L12:
        setStackTrace(new StackTraceElement[0]);
        return this;
    L14:
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public o() {
        this.f5637a = 1;
        super("The coroutine scope left the composition");
    }
}
