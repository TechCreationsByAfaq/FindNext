package com.mapbox.maps;

/* loaded from: classes.dex */
public interface SnapshotStyleListener {

    public static final class DefaultImpls {
        public static void onDidFailLoadingStyle(SnapshotStyleListener r02, String r12) {
            kotlin.jvm.internal.l.g(r12, "message");
        }

        public static void onDidFullyLoadStyle(SnapshotStyleListener r02, Style r12) {
            kotlin.jvm.internal.l.g(r12, "style");
        }

        public static void onStyleImageMissing(SnapshotStyleListener r02, String r12) {
            kotlin.jvm.internal.l.g(r12, "imageId");
        }
    }

    void onDidFailLoadingStyle(String r12);

    void onDidFinishLoadingStyle(Style r12);

    void onDidFullyLoadStyle(Style r12);

    void onStyleImageMissing(String r12);
}
