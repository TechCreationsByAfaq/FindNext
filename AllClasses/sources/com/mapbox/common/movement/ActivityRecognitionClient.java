package com.mapbox.common.movement;

import com.mapbox.common.MovementInfo;

/* loaded from: classes.dex */
public interface ActivityRecognitionClient {

    public interface Observer {
        void onMovementInfo(MovementInfo r12);
    }

    void addObserver(Observer r12);

    boolean isPlatformActivityRecognitionAvailable();

    void removeObserver(Observer r12);

    void start();

    void stop();
}
