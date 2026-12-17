package com.mapbox.common.geofencing;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10923a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f10924b;

    public /* synthetic */ a(int r12, long r22) {
        this.f10923a = r12;
        this.f10924b = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f10923a) {
            case 0: goto L28;
            case 1: goto L26;
            case 2: goto L24;
            case 3: goto L22;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L16;
            case 7: goto L14;
            case 8: goto L12;
            case 9: goto L10;
            case 10: goto L8;
            case 11: goto L6;
            default: goto L4;
        };
    L4:
        GeofencingUtils.a(this.f10924b);
        return;
    L6:
        GeofencingServiceNative.a(this.f10924b);
        return;
    L8:
        GeofencingObserverNative.a(this.f10924b);
        return;
    L10:
        GeofencingFactory.a(this.f10924b);
        return;
    L12:
        RemoveObserverCallbackNative.a(this.f10924b);
        return;
    L14:
        RemoveFeatureCallbackNative.a(this.f10924b);
        return;
    L16:
        GetOptionsCallbackNative.a(this.f10924b);
        return;
    L18:
        GetFeatureCallbackNative.a(this.f10924b);
        return;
    L20:
        GeofencingUtilsUserConsentResponseCallbackNative.a(this.f10924b);
        return;
    L22:
        ConfigureCallbackNative.a(this.f10924b);
        return;
    L24:
        ClearFeaturesCallbackNative.a(this.f10924b);
        return;
    L26:
        AddObserverCallbackNative.a(this.f10924b);
        return;
    L28:
        AddFeatureCallbackNative.a(this.f10924b);
    }
}
