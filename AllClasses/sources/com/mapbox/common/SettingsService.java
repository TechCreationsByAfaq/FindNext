package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;

/* loaded from: classes.dex */
public final class SettingsService {
    protected long peer;

    public static class SettingsServicePeerCleaner implements Runnable {
        private long peer;

        public SettingsServicePeerCleaner(long r12) {
            this.peer = r12;
        }

        @Override // java.lang.Runnable
        public void run() {
            SettingsService.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public SettingsService(long r12) {
        setPeer(r12);
    }

    public static native void cleanNativePeer(long r02);

    private void setPeer(long r32) {
        this.peer = r32;
        if (r32 != 0) goto L5;
        return;
    L5:
        CleanerService.register(this, new SettingsServicePeerCleaner(r32));
    }

    public native Expected<String, None> erase(String r12);

    public native Expected<String, Value> get(String r12);

    public native Expected<String, Value> get(String r12, Value r22);

    public native Expected<String, Boolean> has(String r12);

    public native int registerObserver(String r12, OnValueChanged r22);

    public native int registerObserverAtSettingsThread(String r12, OnValueChanged r22);

    public native Expected<String, None> set(String r12, Value r22);

    public native Expected<String, None> setFromFile(String r12);

    public native void unregisterObserver(int r12);
}
