package com.mapbox.geojson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.geojson.gson.BoundingBoxTypeAdapter;
import java.io.Serializable;

/* loaded from: classes.dex */
public class BoundingBox implements Serializable {
    private final Point northeast;
    private final Point southwest;

    public BoundingBox(Point r12, Point r22) {
        if (r12 == null) goto L11;
        this.southwest = r12;
        if (r22 == null) goto L9;
        this.northeast = r22;
        return;
    L9:
        throw new NullPointerException("Null northeast");
    L11:
        throw new NullPointerException("Null southwest");
    }

    @Deprecated
    public static BoundingBox fromCoordinates(double r02, double r22, double r42, double r6) {
        return fromLngLats(r02, r22, r42, r6);
    }

    public static BoundingBox fromJson(String r32) {
        return (BoundingBox) new GsonBuilder().registerTypeAdapter(BoundingBox.class, new BoundingBoxTypeAdapter()).create().fromJson(r32, BoundingBox.class);
    }

    public static BoundingBox fromLngLats(double r12, double r32, double r52, double r7) {
        return new BoundingBox(Point.fromLngLat(r12, r32), Point.fromLngLat(r52, r7));
    }

    public static BoundingBox fromPoints(Point r12, Point r22) {
        return new BoundingBox(r12, r22);
    }

    public static TypeAdapter<BoundingBox> typeAdapter(Gson r02) {
        return new BoundingBoxTypeAdapter();
    }

    public final double east() {
        return northeast().longitude();
    }

    public boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof BoundingBox) == false) goto L14;
        BoundingBox r53 = (BoundingBox) r52;
        if (this.southwest.equals(r53.southwest()) == false) goto L13;
        if (this.northeast.equals(r53.northeast()) == false) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public int hashCode() {
        return ((this.southwest.hashCode() ^ 1000003) * 1000003) ^ this.northeast.hashCode();
    }

    public final double north() {
        return northeast().latitude();
    }

    public Point northeast() {
        return this.northeast;
    }

    public final double south() {
        return southwest().latitude();
    }

    public Point southwest() {
        return this.southwest;
    }

    public final String toJson() {
        return new GsonBuilder().registerTypeAdapter(BoundingBox.class, new BoundingBoxTypeAdapter()).create().toJson(this, BoundingBox.class);
    }

    public String toString() {
        return "BoundingBox{southwest=" + this.southwest + ", northeast=" + this.northeast + "}";
    }

    public final double west() {
        return southwest().longitude();
    }

    @Deprecated
    public static BoundingBox fromCoordinates(double r02, double r22, double r42, double r6, double r8, double r10) {
        return fromLngLats(r02, r22, r42, r6, r8, r10);
    }

    public static BoundingBox fromLngLats(double r12, double r32, double r52, double r7, double r9, double r11) {
        return new BoundingBox(Point.fromLngLat(r12, r32, r52), Point.fromLngLat(r7, r9, r11));
    }
}
