package okhttp3.internal.http2;

/* loaded from: classes.dex */
public enum ErrorCode extends Enum<ErrorCode> {

    /* renamed from: b, reason: collision with root package name */
    public static final Companion f14553b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final ErrorCode f14554c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final ErrorCode f14555d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final ErrorCode f14556e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final ErrorCode f14557f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final ErrorCode f14558l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final ErrorCode f14559m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ ErrorCode[] f14560n = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f14561a;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        ErrorCode r02 = new ErrorCode("NO_ERROR", 0, 0);
        f14554c = r02;
        ErrorCode r12 = new ErrorCode("PROTOCOL_ERROR", 1, 1);
        f14555d = r12;
        ErrorCode r32 = new ErrorCode("INTERNAL_ERROR", 2, 2);
        f14556e = r32;
        ErrorCode r52 = new ErrorCode("FLOW_CONTROL_ERROR", 3, 3);
        f14557f = r52;
        ErrorCode r7 = new ErrorCode("SETTINGS_TIMEOUT", 4, 4);
        ErrorCode r9 = new ErrorCode("STREAM_CLOSED", 5, 5);
        ErrorCode r11 = new ErrorCode("FRAME_SIZE_ERROR", 6, 6);
        ErrorCode r13 = new ErrorCode("REFUSED_STREAM", 7, 7);
        f14558l = r13;
        ErrorCode r15 = new ErrorCode("CANCEL", 8, 8);
        f14559m = r15;
        f14560n = new ErrorCode[]{r02, r12, r32, r52, r7, r9, r11, r13, r15, new ErrorCode("COMPRESSION_ERROR", 9, 9), new ErrorCode("CONNECT_ERROR", 10, 10), new ErrorCode("ENHANCE_YOUR_CALM", 11, 11), new ErrorCode("INADEQUATE_SECURITY", 12, 12), new ErrorCode("HTTP_1_1_REQUIRED", 13, 13)};
        f14553b = new Companion(0);
    }

    ErrorCode(String r12, int r22, int r32) {
        this.f14561a = r32;
    }

    public static ErrorCode valueOf(String r12) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, r12);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) f14560n.clone();
    }
}
