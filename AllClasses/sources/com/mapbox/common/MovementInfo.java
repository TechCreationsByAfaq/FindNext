package com.mapbox.common;

import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public class MovementInfo implements Serializable {
    private final HashMap<MovementMode, Integer> movementMode;
    private final MovementModeProvider movementProvider;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public MovementInfo(HashMap<MovementMode, Integer> r12, MovementModeProvider r22) {
        this.movementMode = r12;
        this.movementProvider = r22;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L17;
        MovementInfo r53 = (MovementInfo) r52;
        if (Objects.equals(this.movementMode, r53.movementMode) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.movementProvider, r53.movementProvider) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public HashMap<MovementMode, Integer> getMovementMode() {
        return this.movementMode;
    }

    public MovementModeProvider getMovementProvider() {
        return this.movementProvider;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.movementMode, this.movementProvider});
    }

    public String toString() {
        return "[movementMode: " + RecordUtils.fieldToString(this.movementMode) + ", movementProvider: " + RecordUtils.fieldToString(this.movementProvider) + "]";
    }
}
