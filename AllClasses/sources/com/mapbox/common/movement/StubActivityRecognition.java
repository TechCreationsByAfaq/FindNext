package com.mapbox.common.movement;

import com.mapbox.common.movement.ActivityRecognitionClient;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StubActivityRecognition implements ActivityRecognitionClient {
    public static final StubActivityRecognition INSTANCE = null;

    static {
        INSTANCE = new StubActivityRecognition();
    }

    private StubActivityRecognition() {
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public void addObserver(ActivityRecognitionClient.Observer r22) {
        l.g(r22, "observer");
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public boolean isPlatformActivityRecognitionAvailable() {
        return false;
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public void removeObserver(ActivityRecognitionClient.Observer r22) {
        l.g(r22, "observer");
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public void start() {
    }

    @Override // com.mapbox.common.movement.ActivityRecognitionClient
    public void stop() {
    }
}
