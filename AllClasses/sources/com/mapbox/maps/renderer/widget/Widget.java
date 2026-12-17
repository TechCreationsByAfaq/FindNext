package com.mapbox.maps.renderer.widget;

import B5.a;

/* loaded from: classes.dex */
public abstract class Widget {
    private a triggerRepaintAction;

    public Widget() {
    }

    public abstract WidgetPosition getPosition();

    public abstract WidgetRenderer getRenderer$maps_sdk_release();

    public abstract float getRotation();

    public abstract void setPosition(WidgetPosition r12);

    public abstract void setRotation(float r12);

    public final /* synthetic */ void setTriggerRepaintAction$maps_sdk_release(a r12) {
        this.triggerRepaintAction = r12;
    }

    public final /* synthetic */ void triggerRepaint$maps_sdk_release() {
        a r02 = this.triggerRepaintAction;
        if (r02 == null) goto L6;
        r02.invoke();
        return;
    }
}
