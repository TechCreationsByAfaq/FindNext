package com.mapbox.maps;

import com.mapbox.common.Cancelable;
import com.mapbox.maps.Style;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import o5.C1514n;

/* loaded from: classes.dex */
public final class StyleObserver implements StyleLoadedCallback, MapLoadingErrorCallback, StyleDataLoadedCallback {
    public static final Companion Companion = null;
    public static final String TAG = "Mbgl-StyleObserver";
    private final CopyOnWriteArraySet<Cancelable> cancelableList;
    private final CopyOnWriteArraySet<Style.OnStyleLoaded> getStyleListeners;
    private Style loadedStyle;
    private final MapLoadingErrorDelegate mapLoadingErrorDelegate;
    private final NativeObserver nativeObserver;
    private final float pixelRatio;
    private Style preLoadedStyle;
    private Style.OnStyleLoaded styleDataSourcesLoadedListener;
    private Style.OnStyleLoaded styleDataSpritesLoadedListener;
    private Style.OnStyleLoaded styleDataStyleLoadedListener;
    private final Style.OnStyleLoaded styleLoadedListener;
    private final StyleManager styleManager;
    private Style.OnStyleLoaded userStyleLoadedListener;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[StyleDataLoadedType.values().length];
            r02[StyleDataLoadedType.STYLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r02[StyleDataLoadedType.SPRITE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r02[StyleDataLoadedType.SOURCES.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r02;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public StyleObserver(StyleManager r7, Style.OnStyleLoaded r8, NativeObserver r9, float r10, MapLoadingErrorDelegate r11) {
        kotlin.jvm.internal.l.g(r7, "styleManager");
        kotlin.jvm.internal.l.g(r8, "styleLoadedListener");
        kotlin.jvm.internal.l.g(r9, "nativeObserver");
        kotlin.jvm.internal.l.g(r11, "mapLoadingErrorDelegate");
        this.styleManager = r7;
        this.styleLoadedListener = r8;
        this.nativeObserver = r9;
        this.pixelRatio = r10;
        this.mapLoadingErrorDelegate = r11;
        this.getStyleListeners = new CopyOnWriteArraySet();
        CopyOnWriteArraySet<Cancelable> r72 = new CopyOnWriteArraySet();
        this.cancelableList = r72;
        r72.add(NativeObserver.subscribeStyleLoaded$default(r9, this, null, null, 6, null));
        r72.add(NativeObserver.subscribeMapLoadingError$default(r9, this, null, null, 6, null));
        r72.add(NativeObserver.subscribeStyleDataLoaded$default(r9, this, null, null, 6, null));
    }

    public static /* synthetic */ void getCancelableList$annotations() {
    }

    private final boolean isWaitingStyleDataStyleEvent() {
        if (this.styleDataStyleLoadedListener == null) goto L5;
        return true;
    L5:
        return false;
    }

    private final void onStyleSourcesReady() {
        Style.OnStyleLoaded r02 = this.styleDataSourcesLoadedListener;
        if (r02 == null) goto L10;
        C1514n r12 = null;
        this.styleDataSourcesLoadedListener = null;
        Style r22 = this.preLoadedStyle;
        if (r22 == null) goto L7;
        r02.onStyleLoaded(r22);
        r12 = C1514n.f14137a;
    L7:
        if (r12 != null) goto L11;
        MapboxLogger.logE(TAG, "Style is not initialized yet although SOURCES event has arrived!");
        return;
    L11:
        return;
    }

    private final void onStyleSpritesReady() {
        Style.OnStyleLoaded r02 = this.styleDataSpritesLoadedListener;
        if (r02 == null) goto L10;
        C1514n r12 = null;
        this.styleDataSpritesLoadedListener = null;
        Style r22 = this.preLoadedStyle;
        if (r22 == null) goto L7;
        r02.onStyleLoaded(r22);
        r12 = C1514n.f14137a;
    L7:
        if (r12 != null) goto L11;
        MapboxLogger.logE(TAG, "Style is not initialized yet although SPRITES event has arrived!");
        return;
    L11:
        return;
    }

    public static /* synthetic */ void setLoadStyleListener$default(StyleObserver r12, Style.OnStyleLoaded r22, Style.OnStyleLoaded r32, Style.OnStyleLoaded r42, Style.OnStyleLoaded r52, int r6, Object r7) {
        if ((r6 & 4) == 0) goto L6;
        r42 = null;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r52 = null;
    L8:
        r12.setLoadStyleListener(r22, r32, r42, r52);
    }

    public final void addGetStyleListener(Style.OnStyleLoaded r22) {
        kotlin.jvm.internal.l.g(r22, "loadedListener");
        this.getStyleListeners.add(r22);
    }

    public final CopyOnWriteArraySet<Cancelable> getCancelableList() {
        return this.cancelableList;
    }

    public final void onDestroy() {
        this.userStyleLoadedListener = null;
        this.styleDataStyleLoadedListener = null;
        this.styleDataSpritesLoadedListener = null;
        this.styleDataSourcesLoadedListener = null;
        Style r12 = this.preLoadedStyle;
        if (r12 == null) goto L5;
        r12.markInvalid$maps_sdk_release();
    L5:
        this.preLoadedStyle = null;
        Style r13 = this.loadedStyle;
        if (r13 == null) goto L8;
        r13.markInvalid$maps_sdk_release();
    L8:
        this.loadedStyle = null;
        this.getStyleListeners.clear();
        Iterator<T> r02 = this.cancelableList.iterator();
    L10:
        if (r02.hasNext() == false) goto L12;
        ((Cancelable) r02.next()).cancel();
        goto L10
    L12:
        this.cancelableList.clear();
    }

    @Override // com.mapbox.maps.StyleLoadedCallback
    public void run(StyleLoaded r32) {
        kotlin.jvm.internal.l.g(r32, "eventData");
        Style r33 = this.loadedStyle;
        if (r33 == null) goto L5;
        r33.markInvalid$maps_sdk_release();
    L5:
        Style r34 = this.preLoadedStyle;
        this.loadedStyle = r34;
        if (r34 == null) goto L17;
        onStyleSpritesReady();
        onStyleSourcesReady();
        this.styleLoadedListener.onStyleLoaded(r34);
        Style.OnStyleLoaded r02 = this.userStyleLoadedListener;
        if (r02 == null) goto L10;
        this.userStyleLoadedListener = null;
        r02.onStyleLoaded(r34);
    L10:
        Iterator<T> r03 = this.getStyleListeners.iterator();
    L12:
        if (r03.hasNext() == false) goto L14;
        ((Style.OnStyleLoaded) r03.next()).onStyleLoaded(r34);
        goto L12
    L14:
        this.getStyleListeners.clear();
        return;
    L17:
        throw new MapboxMapException("Style is not initialized on onStyleLoaded callback!");
    }

    public final void setLoadStyleListener(Style.OnStyleLoaded r22, Style.OnStyleLoaded r32, Style.OnStyleLoaded r42, Style.OnStyleLoaded r52) {
        kotlin.jvm.internal.l.g(r32, "styleDataStyleLoadedListener");
        this.nativeObserver.resubscribeStyleLoadListeners();
        this.userStyleLoadedListener = r22;
        this.styleDataStyleLoadedListener = r32;
        this.styleDataSpritesLoadedListener = r42;
        this.styleDataSourcesLoadedListener = r52;
    }

    @Override // com.mapbox.maps.MapLoadingErrorCallback
    public void run(MapLoadingError r32) {
        kotlin.jvm.internal.l.g(r32, "eventData");
        MapboxLogger.logE(TAG, "OnMapLoadError: " + r32.getType() + ", message: " + r32.getMessage() + ", sourceID: " + r32.getSourceId() + ", tileID: " + r32.getTileId());
    }

    @Override // com.mapbox.maps.StyleDataLoadedCallback
    public void run(StyleDataLoaded r42) {
        kotlin.jvm.internal.l.g(r42, "eventData");
        StyleDataLoadedType r43 = r42.getType();
        int r44 = WhenMappings.$EnumSwitchMapping$0[r43.ordinal()];
        if (r44 != 1) goto L5;
        Style r45 = new Style(this.styleManager, this.pixelRatio, this.mapLoadingErrorDelegate);
        Style.OnStyleLoaded r02 = this.styleDataStyleLoadedListener;
        if (r02 == null) goto L18;
        r02.onStyleLoaded(r45);
    L18:
        this.preLoadedStyle = r45;
        this.styleDataStyleLoadedListener = null;
        return;
    L5:
        if (r44 == 2) goto L13;
        if (r44 == 3) goto L10;
        return;
    L10:
        if (isWaitingStyleDataStyleEvent() == true) goto L20;
        onStyleSourcesReady();
        return;
    L20:
        return;
    L13:
        if (isWaitingStyleDataStyleEvent() == true) goto L22;
        onStyleSpritesReady();
        return;
    }
}
