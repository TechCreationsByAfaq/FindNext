package com.mapbox.maps.renderer.widget;

/* loaded from: classes.dex */
public interface WidgetRenderer {
    boolean getNeedRender();

    WidgetPosition getPosition();

    float getRotation();

    void onSurfaceChanged(int r12, int r22);

    void prepare();

    void release();

    void render();

    void setPosition(WidgetPosition r12);

    void setRotation(float r12);
}
