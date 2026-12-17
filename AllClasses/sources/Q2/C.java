package Q2;

/* loaded from: classes.dex */
public abstract class C {

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.c f5759a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.common.c f5760b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.common.c f5761c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.common.c f5762d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.c f5763e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.common.c f5764f = null;
    public static final com.google.android.gms.common.c g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.common.c f5765h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final com.google.android.gms.common.c[] f5766i = null;

    static {
        com.google.android.gms.common.c r02 = new com.google.android.gms.common.c("name_ulr_private", 1);
        com.google.android.gms.common.c r12 = new com.google.android.gms.common.c("name_sleep_segment_request", 1);
        f5759a = r12;
        com.google.android.gms.common.c r42 = new com.google.android.gms.common.c("get_last_activity_feature_id", 1);
        com.google.android.gms.common.c r52 = new com.google.android.gms.common.c("support_context_feature_id", 1);
        com.google.android.gms.common.c r6 = new com.google.android.gms.common.c("get_current_location", 2);
        f5760b = r6;
        com.google.android.gms.common.c r7 = new com.google.android.gms.common.c("get_last_location_with_request", 1);
        f5761c = r7;
        com.google.android.gms.common.c r8 = new com.google.android.gms.common.c("set_mock_mode_with_callback", 1);
        f5762d = r8;
        com.google.android.gms.common.c r9 = new com.google.android.gms.common.c("set_mock_location_with_callback", 1);
        f5763e = r9;
        com.google.android.gms.common.c r10 = new com.google.android.gms.common.c("inject_location_with_callback", 1);
        com.google.android.gms.common.c r11 = new com.google.android.gms.common.c("location_updates_with_callback", 1);
        f5764f = r11;
        com.google.android.gms.common.c r122 = new com.google.android.gms.common.c("use_safe_parcelable_in_intents", 1);
        com.google.android.gms.common.c r13 = new com.google.android.gms.common.c("flp_debug_updates", 1);
        com.google.android.gms.common.c r14 = new com.google.android.gms.common.c("google_location_accuracy_enabled", 1);
        g = r14;
        com.google.android.gms.common.c r15 = new com.google.android.gms.common.c("geofences_with_callback", 1);
        f5765h = r15;
        f5766i = new com.google.android.gms.common.c[]{r02, r12, r42, r52, r6, r7, r8, r9, r10, r11, r122, r13, r14, r15, new com.google.android.gms.common.c("location_enabled", 1)};
    }

    public static String a(int r22) {
        switch(r22) {
            case -1: goto L23;
            case 0: goto L22;
            case 1: goto L3;
            case 2: goto L21;
            case 3: goto L20;
            case 4: goto L19;
            case 5: goto L18;
            case 6: goto L17;
            case 7: goto L16;
            case 8: goto L15;
            case 9: goto L3;
            case 10: goto L14;
            case 11: goto L3;
            case 12: goto L3;
            case 13: goto L13;
            case 14: goto L12;
            case 15: goto L11;
            case 16: goto L10;
            case 17: goto L9;
            case 18: goto L8;
            case 19: goto L7;
            case 20: goto L6;
            case 21: goto L5;
            case 22: goto L4;
            default: goto L3;
        };
    L3:
        StringBuilder r12 = new StringBuilder(String.valueOf(r22).length() + 21);
        r12.append("unknown status code: ");
        r12.append(r22);
        return r12.toString();
    L4:
        return "RECONNECTION_TIMED_OUT";
    L5:
        return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
    L6:
        return "CONNECTION_SUSPENDED_DURING_CALL";
    L7:
        return "REMOTE_EXCEPTION";
    L8:
        return "DEAD_CLIENT";
    L9:
        return "API_NOT_CONNECTED";
    L10:
        return "CANCELED";
    L11:
        return "TIMEOUT";
    L12:
        return "INTERRUPTED";
    L13:
        return "ERROR";
    L14:
        return "DEVELOPER_ERROR";
    L15:
        return "INTERNAL_ERROR";
    L16:
        return "NETWORK_ERROR";
    L17:
        return "RESOLUTION_REQUIRED";
    L18:
        return "INVALID_ACCOUNT";
    L19:
        return "SIGN_IN_REQUIRED";
    L20:
        return "SERVICE_DISABLED";
    L21:
        return "SERVICE_VERSION_UPDATE_REQUIRED";
    L22:
        return "SUCCESS";
    L23:
        return "SUCCESS_CACHE";
    }

    public static void b(int r32) {
        if (r32 != 100) goto L5;
    L11:
        boolean r12 = true;
    L13:
        com.google.android.gms.common.internal.I.c(r12, "priority %d must be a Priority.PRIORITY_* constant", new Object[]{Integer.valueOf(r32)});
        return;
    L5:
        if (r32 == 102) goto L11;
        if (r32 == 104) goto L11;
        if (r32 != 105) goto L12;
        r32 = 105;
        goto L11
    L12:
        r12 = false;
        goto L13
    }

    public static String c(int r12) {
        if (r12 != 100) goto L5;
        return "HIGH_ACCURACY";
    L5:
        if (r12 != 102) goto L7;
        return "BALANCED_POWER_ACCURACY";
    L7:
        if (r12 != 104) goto L9;
        return "LOW_POWER";
    L9:
        if (r12 != 105) goto L13;
        return "PASSIVE";
    L13:
        throw new IllegalArgumentException();
    }

    public static String d(int r12) {
        if (r12 != 0) goto L4;
        return "GRANULARITY_PERMISSION_LEVEL";
    L4:
        if (r12 != 1) goto L6;
        return "GRANULARITY_COARSE";
    L6:
        if (r12 != 2) goto L10;
        return "GRANULARITY_FINE";
    L10:
        throw new IllegalArgumentException();
    }
}
