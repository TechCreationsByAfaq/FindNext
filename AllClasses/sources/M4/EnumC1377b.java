package m4;

/* renamed from: m4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1377b extends Enum {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1377b f13427d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1377b f13428e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1377b f13429f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ EnumC1377b[] f13430l = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f13431a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13432b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13433c;

    static {
        EnumC1377b r6 = new EnumC1377b("CommonLibraryLoader", 0, "LibraryLoader", "com.mapbox.common.module", "LibraryLoader");
        f13427d = r6;
        EnumC1377b r02 = new EnumC1377b("CommonLogger", 1, "Logger", "com.mapbox.base.common.logger", "Logger");
        f13428e = r02;
        EnumC1377b r12 = new EnumC1377b("MapTelemetry", 2, "MapTelemetry", "com.mapbox.maps.module", "MapTelemetry");
        f13429f = r12;
        f13430l = new EnumC1377b[]{r6, r02, r12, new EnumC1377b("NavigationTripNotification", 3, "TripNotification", "com.mapbox.navigation.base.trip.notification", "TripNotification")};
    }

    EnumC1377b(String r12, int r22, String r32, String r42, String r52) {
        this.f13431a = r32;
        this.f13432b = r42;
        this.f13433c = r52;
    }

    public static EnumC1377b valueOf(String r12) {
        return (EnumC1377b) Enum.valueOf(EnumC1377b.class, r12);
    }

    public static EnumC1377b[] values() {
        return (EnumC1377b[]) f13430l.clone();
    }
}
