package com.mapbox.common.location;

import J5.k;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.MapboxSDKCommonInitializer;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class LocationUpdatesReceiver extends BroadcastReceiver {
    public static final String ACTION_PROCESS_LOCATION_UPDATES = "com.mapbox.common.location.action.PROCESS_LOCATION_UPDATES";
    public static final Companion Companion = null;
    public static final String LOCATION_PROVIDER_ID_KEY = "com.mapbox.common.location.DeviceLocationProvider.ID";
    private static final String TAG = "LUReceiver";
    private static final ConcurrentHashMap<Integer, WeakReference<BaseDeviceLocationProvider>> backgroundDeviceLocationProviders = null;
    private static final ConcurrentHashMap<Integer, CircularArray<Intent>> pendingIntents = null;

    public static final class CircularArray<T> implements Iterable<T>, C5.a {
        private final T[] arr;
        private int currentSize;
        private int tail;

        public CircularArray(int r12) {
            this.arr = (T[]) new Object[r12];
            this.tail = -1;
        }

        private static /* synthetic */ void getArr$annotations() {
        }

        private final int getHead() {
            int r02 = this.currentSize;
            if (r02 == this.arr.length) goto L7;
            return 0;
        L7:
            return (this.tail + 1) % r02;
        }

        public final void add(T r42) {
            l.g(r42, "item");
            int r02 = this.tail + 1;
            T[] r12 = this.arr;
            int r03 = r02 % r12.length;
            this.tail = r03;
            r12[r03] = r42;
            int r43 = this.currentSize;
            if (r43 >= r12.length) goto L6;
            this.currentSize = r43 + 1;
            return;
        }

        public final T get(int r42) {
            int r02 = this.currentSize;
            if (r02 == 0) goto L13;
            if (r42 >= r02) goto L13;
            if (r42 < 0) goto L13;
            T[] r12 = this.arr;
            if (r02 != r12.length) goto L9;
            T r43 = r12[(getHead() + r42) % this.arr.length];
        L10:
            l.e(r43, "null cannot be cast to non-null type T of com.mapbox.common.location.LocationUpdatesReceiver.CircularArray");
            return r43;
        L9:
            r43 = r12[r42];
        L13:
            throw new IndexOutOfBoundsException(String.valueOf(r42));
        }

        public final int getSize() {
            return this.currentSize;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new LocationUpdatesReceiver$CircularArray$iterator$1(this);
        }

        public final List<T> toList() {
            Iterator<T> r02 = iterator();
            l.g(r02, "<this>");
            return k.b0(new J5.a(new J5.l(r02, 1)));
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final void addDeviceLocationProvider$common_release(int r42, BaseDeviceLocationProvider r52) {
            l.g(r52, "locationProvider");
            Integer r02 = Integer.valueOf(r42);
            LocationUpdatesReceiver.access$getBackgroundDeviceLocationProviders$cp().put(r02, new WeakReference(r52));
            CircularArray r43 = (CircularArray) LocationUpdatesReceiver.access$getPendingIntents$cp().remove(Integer.valueOf(r42));
            if (r43 == null) goto L10;
            Iterator r44 = r43.toList().iterator();
        L6:
            if (r44.hasNext() == false) goto L16;
            List<Location> r03 = r52.extractResult((Intent) r44.next());
            if (r03.isEmpty() == true) goto L6;
            r52.notifyLocationUpdate(r03);
            goto L6
        L16:
            return;
        }

        public final void removeDeviceLocationProvider$common_release(int r22) {
            LocationUpdatesReceiver.access$getBackgroundDeviceLocationProviders$cp().remove(Integer.valueOf(r22));
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        pendingIntents = new ConcurrentHashMap();
        backgroundDeviceLocationProviders = new ConcurrentHashMap();
    }

    public LocationUpdatesReceiver() {
    }

    public static final /* synthetic */ ConcurrentHashMap access$getBackgroundDeviceLocationProviders$cp() {
        return backgroundDeviceLocationProviders;
    }

    public static final /* synthetic */ ConcurrentHashMap access$getPendingIntents$cp() {
        return pendingIntents;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r6, Intent r7) {
        l.g(r6, "context");
        if (r7 != null) goto L5;
        return;
    L5:
        if (l.c(r7.getAction(), ACTION_PROCESS_LOCATION_UPDATES) == false) goto L41;
        W1.a.c(r6).d(MapboxSDKCommonInitializer.class);
        if (r7.hasExtra(LOCATION_PROVIDER_ID_KEY) == false) goto L32;
        int r62 = r7.getIntExtra(LOCATION_PROVIDER_ID_KEY, 0);
        WeakReference<BaseDeviceLocationProvider> r02 = backgroundDeviceLocationProviders.get(Integer.valueOf(r62));
        if (r02 != null) goto L26;
        ConcurrentHashMap<Integer, CircularArray<Intent>> r03 = pendingIntents;
        Integer r22 = Integer.valueOf(r62);
        CircularArray<Intent> r32 = r03.get(r22);
        if (r32 != null) goto L22;
        r32 = new CircularArray(5);
        CircularArray<Intent> r04 = r03.putIfAbsent(r22, r32);
        if (r04 == null) goto L22;
        r32 = r04;
    L22:
        r32.add(r7);
        String r63 = "DeviceLocationProvider with id " + r62 + " not found.";
        MapboxCommonLogger.INSTANCE.logE$common_release(TAG, r63);     // Catch: Throwable -> L25
        return;
    L25:
        Log.e(TAG, r63);
        return;
    L26:
        BaseDeviceLocationProvider r64 = r02.get();
        if (r64 == null) goto L39;
        List<Location> r72 = r64.extractResult(r7);
        if (r72.isEmpty() == true) goto L40;
        r64.notifyLocationUpdate(r72);
        return;
    L40:
        return;
    L39:
        return;
    L32:
        MapboxCommonLogger.INSTANCE.logW$common_release(TAG, "Missing location provider persistent id");     // Catch: Throwable -> L12
        return;
    L12:
        Log.w(TAG, "Missing location provider persistent id");
        return;
    }
}
