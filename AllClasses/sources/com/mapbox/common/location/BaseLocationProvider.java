package com.mapbox.common.location;

import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class BaseLocationProvider implements LocationProvider {
    protected static final Companion Companion = null;
    protected static final Handler EMPTY_HANDLER = null;
    private final ConcurrentHashMap<LocationObserver, Handler> observers;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        EMPTY_HANDLER = new Handler(Looper.getMainLooper());
    }

    public BaseLocationProvider() {
        this.observers = new ConcurrentHashMap();
    }

    public static /* synthetic */ void a(LocationObserver r02, List r12) {
        notifyLocationUpdate$lambda$1$lambda$0(r02, r12);
    }

    private static final void notifyLocationUpdate$lambda$1$lambda$0(LocationObserver r12, List r22) {
        l.g(r12, "$observer");
        l.g(r22, "$locations");
        r12.onLocationUpdateReceived(r22);
    }

    @Override // com.mapbox.common.location.LocationProvider
    public void addLocationObserver(LocationObserver r42) {
        l.g(r42, "observer");
        ConcurrentHashMap<LocationObserver, Handler> r02 = this.observers;
        Looper r12 = Looper.myLooper();
        if (r12 == null) goto L5;
        Handler r22 = new Handler(r12);
    L6:
        r02.put(r42, r22);
        return;
    L5:
        r22 = EMPTY_HANDLER;
        goto L6
    }

    public final ConcurrentHashMap<LocationObserver, Handler> getObservers() {
        return this.observers;
    }

    public void notifyLocationUpdate(List<? extends Location> r6) {
        l.g(r6, "locations");
        Iterator<Map.Entry<LocationObserver, Handler>> r02 = this.observers.entrySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L12;
        Map.Entry<LocationObserver, Handler> r12 = r02.next();
        LocationObserver r22 = r12.getKey();
        Handler r13 = r12.getValue();
        if (l.c(r13, EMPTY_HANDLER) == true) goto L11;
        if (l.c(r13.getLooper(), Looper.myLooper()) == true) goto L11;
        r13.post(new d(3, r22, r6));
    L11:
        r22.onLocationUpdateReceived(r6);
        goto L4
    }

    @Override // com.mapbox.common.location.LocationProvider
    public void removeLocationObserver(LocationObserver r22) {
        l.g(r22, "observer");
        this.observers.remove(r22);
    }

    @Override // com.mapbox.common.location.LocationProvider
    public void addLocationObserver(LocationObserver r32, Looper r42) {
        l.g(r32, "observer");
        l.g(r42, "looper");
        this.observers.put(r32, new Handler(r42));
    }
}
