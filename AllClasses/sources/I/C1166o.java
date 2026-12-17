package i;

import B.O;
import E0.AbstractC0172b;
import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* renamed from: i.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1166o extends AbstractC0172b {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12384c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C1170s f12385d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f12386e;

    public C1166o(LayoutInflaterFactory2C1170s r22, O r32) {
        this.f12384c = 1;
        this.f12385d = r22;
        super(r22);
        this.f12386e = r32;
    }

    @Override // E0.AbstractC0172b
    public final IntentFilter d() {
        switch(this.f12384c) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        IntentFilter r02 = new IntentFilter();
        r02.addAction("android.intent.action.TIME_SET");
        r02.addAction("android.intent.action.TIMEZONE_CHANGED");
        r02.addAction("android.intent.action.TIME_TICK");
        return r02;
    L6:
        IntentFilter r03 = new IntentFilter();
        r03.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        return r03;
    }

    @Override // E0.AbstractC0172b
    public final int f() {
        switch(this.f12384c) {
            case 0: goto L67;
            default: goto L4;
        };
    L4:
        O r02 = (O) this.f12386e;
        X2.f r22 = (X2.f) r02.f320d;
        if (r22.f7298c <= System.currentTimeMillis()) goto L7;
        boolean r03 = r22.f7297b;
    L63:
        if (r03 == false) goto L75;
        return 2;
    L75:
        return 1;
    L7:
        Context r32 = (Context) r02.f318b;
        int r52 = v0.c.x(r32, "android.permission.ACCESS_COARSE_LOCATION");
        Location r8 = null;
        LocationManager r9 = (LocationManager) r02.f319c;
        if (r52 == 0) goto L73;
        Location r53 = null;
    L20:
        if (v0.c.x(r32, "android.permission.ACCESS_FINE_LOCATION") == 0) goto L71;
    L28:
        if (r8 == null) goto L33;
        if (r53 == null) goto L33;
        if (r8.getTime() <= r53.getTime()) goto L35;
    L32:
        r53 = r8;
    L35:
        r03 = false;
        if (r53 == null) goto L58;
        long r6 = System.currentTimeMillis();
        if (C1175x.f12464d != null) goto L40;
        C1175x.f12464d = new C1175x();
    L40:
        C1175x r33 = C1175x.f12464d;
        r33.a(r6 - 86400000, r53.getLatitude(), r53.getLongitude());
        r33.a(r6, r53.getLatitude(), r53.getLongitude());
        if (r33.f12467c != 1) goto L43;
        r03 = true;
    L43:
        long r13 = r33.f12466b;
        long r11 = r33.f12465a;
        r33.a(r6 + 86400000, r53.getLatitude(), r53.getLongitude());
        long r132 = r33.f12466b;
        if (r13 != (-1)) goto L46;
    L56:
        long r133 = r6 + 43200000;
    L57:
        r22.f7297b = r03;
        r22.f7298c = r133;
        goto L63
    L46:
        if (r11 == (-1)) goto L56;
        if (r6 <= r11) goto L52;
    L55:
        r133 = r132 + 60000;
        goto L57
    L52:
        if (r6 <= r13) goto L54;
        r132 = r11;
        goto L55
    L54:
        r132 = r13;
        goto L55
    L58:
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int r23 = Calendar.getInstance().get(11);
        if (r23 >= 6) goto L61;
    L62:
        r03 = true;
        goto L63
    L61:
        if (r23 < 22) goto L63;
    L33:
        if (r8 == null) goto L35;
    L71:
    L26:
        e = move-exception;
        Log.d("TwilightManager", "Failed to get last known location", e);
        goto L28
    L23:
        if (r9.isProviderEnabled("gps") == false) goto L28;
        r8 = r9.getLastKnownLocation("gps");     // Catch: Exception -> L26
        goto L28
    L73:
    L14:
        e = move-exception;
        Log.d("TwilightManager", "Failed to get last known location", e);
    L16:
        Location r04 = null;
    L17:
        r53 = r04;
        goto L20
    L11:
        if (r9.isProviderEnabled("network") == false) goto L16;
        r04 = r9.getLastKnownLocation("network");     // Catch: Exception -> L14
        goto L17
    L67:
        if (((PowerManager) this.f12386e).isPowerSaveMode() == false) goto L69;
        return 2;
    L69:
        return 1;
    }

    @Override // E0.AbstractC0172b
    public final void j() {
        switch(this.f12384c) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        this.f12385d.d(true);
        return;
    L6:
        this.f12385d.d(true);
    }

    public C1166o(LayoutInflaterFactory2C1170s r22, Context r32) {
        this.f12384c = 0;
        this.f12385d = r22;
        super(r22);
        this.f12386e = (PowerManager) r32.getApplicationContext().getSystemService("power");
    }
}
