package okhttp3.internal.http2;

/* loaded from: classes.dex */
public interface PushObserver {

    /* renamed from: a, reason: collision with root package name */
    public static final PushObserver f14708a = null;

    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14709a = 0;

        public static final class PushObserverCancel implements PushObserver {
            public PushObserverCancel() {
            }
        }

        static {
            new Companion();
        }

        private Companion() {
        }
    }

    static {
        int r02 = Companion.f14709a;
        f14708a = new Companion.PushObserverCancel();
    }
}
