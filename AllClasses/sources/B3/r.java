package B3;

import com.mapbox.common.HttpHeaders;
import java.util.Arrays;
import java.util.HashSet;
import t3.EnumC1726n;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f652d = null;

    /* renamed from: a, reason: collision with root package name */
    public final H f653a;

    /* renamed from: b, reason: collision with root package name */
    public final C3.g f654b;

    /* renamed from: c, reason: collision with root package name */
    public final A f655c;

    static {
        f652d = new HashSet(Arrays.asList(new String[]{HttpHeaders.DATE, "x-google-backends", "x-google-netmon-label", "x-google-service", "x-google-gfe-request-trace"}));
    }

    public r(C3.g r12, H r22, A r32) {
        this.f654b = r12;
        this.f653a = r22;
        this.f655c = r32;
    }

    public static boolean a(EnumC1726n r32) {
        switch(r32.ordinal()) {
            case 0: goto L11;
            case 1: goto L8;
            case 2: goto L8;
            case 3: goto L6;
            case 4: goto L8;
            case 5: goto L6;
            case 6: goto L6;
            case 7: goto L6;
            case 8: goto L8;
            case 9: goto L6;
            case 10: goto L6;
            case 11: goto L6;
            case 12: goto L6;
            case 13: goto L8;
            case 14: goto L8;
            case 15: goto L6;
            case 16: goto L8;
            default: goto L5;
        };
    L6:
        return true;
    L8:
        return false;
    L5:
        throw new IllegalArgumentException("Unknown gRPC status code: " + r32);
    L11:
        throw new IllegalArgumentException("Treated status OK as error");
    }
}
