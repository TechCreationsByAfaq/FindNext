package e5;

/* renamed from: e5.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1030c0 extends Enum {

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1030c0 f11617c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1030c0[] f11618d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC1030c0[] f11619e = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f11620a;

    /* renamed from: b, reason: collision with root package name */
    public final c5.j0 f11621b;

    static {
        c5.j0 r12 = c5.j0.f9992n;
        EnumC1030c0 r02 = new EnumC1030c0("NO_ERROR", 0, 0, r12);
        c5.j0 r42 = c5.j0.f9991m;
        EnumC1030c0 r22 = new EnumC1030c0("PROTOCOL_ERROR", 1, 1, r42);
        EnumC1030c0 r52 = new EnumC1030c0("INTERNAL_ERROR", 2, 2, r42);
        f11617c = r52;
        f11619e = new EnumC1030c0[]{r02, r22, r52, new EnumC1030c0("FLOW_CONTROL_ERROR", 3, 3, r42), new EnumC1030c0("SETTINGS_TIMEOUT", 4, 4, r42), new EnumC1030c0("STREAM_CLOSED", 5, 5, r42), new EnumC1030c0("FRAME_SIZE_ERROR", 6, 6, r42), new EnumC1030c0("REFUSED_STREAM", 7, 7, r12), new EnumC1030c0("CANCEL", 8, 8, c5.j0.f9986f), new EnumC1030c0("COMPRESSION_ERROR", 9, 9, r42), new EnumC1030c0("CONNECT_ERROR", 10, 10, r42), new EnumC1030c0("ENHANCE_YOUR_CALM", 11, 11, c5.j0.f9989k.g("Bandwidth exhausted")), new EnumC1030c0("INADEQUATE_SECURITY", 12, 12, c5.j0.f9988i.g("Permission denied as protocol is not secure enough to call")), new EnumC1030c0("HTTP_1_1_REQUIRED", 13, 13, c5.j0.g)};
        EnumC1030c0[] r03 = values();
        EnumC1030c0[] r13 = new EnumC1030c0[r03[r03.length - 1].f11620a + 1];
        int r23 = r03.length;
        int r32 = 0;
    L3:
        if (r32 >= r23) goto L5;
        r13[r4.f11620a] = r03[r32];
        r32 = r32 + 1;
        goto L3
    L5:
        f11618d = r13;
    }

    EnumC1030c0(String r12, int r22, int r32, c5.j0 r42) {
        this.f11620a = r32;
        String r13 = "HTTP/2 error code: " + name();
        if (r42.f9996b == null) goto L5;
        StringBuilder r23 = new StringBuilder();
        r23.append(r13);
        r23.append(" (");
        r13 = S0.r.u(r23, r42.f9996b, ")");
    L5:
        this.f11621b = r42.g(r13);
    }

    public static EnumC1030c0 valueOf(String r12) {
        return (EnumC1030c0) Enum.valueOf(EnumC1030c0.class, r12);
    }

    public static EnumC1030c0[] values() {
        return (EnumC1030c0[]) f11619e.clone();
    }
}
