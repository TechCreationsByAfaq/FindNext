package com.mapbox.maps;

import A.AbstractC0028w;
import C4.q;
import C4.r;
import android.content.Context;
import android.util.AttributeSet;
import com.mapbox.maps.MapOptions;
import java.util.List;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class MapInitOptions {
    public static final Companion Companion = null;
    private static final List<r> defaultPluginList = null;
    private int antialiasingSampleCount;
    private AttributeSet attrs;
    private CameraOptions cameraOptions;
    private final Context context;
    private String mapName;
    private MapOptions mapOptions;
    private List<? extends r> plugins;
    private final String styleUri;
    private boolean textureView;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        public final MapOptions getDefaultMapOptions(Context r22) {
            kotlin.jvm.internal.l.g(r22, "context");
            MapOptions r23 = MapInitOptionsKt.applyDefaultParams(new MapOptions.Builder(), r22).build();
            kotlin.jvm.internal.l.f(r23, "Builder().applyDefaultParams(context).build()");
            return r23;
        }

        public final List<r> getDefaultPluginList() {
            return MapInitOptions.access$getDefaultPluginList$cp();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        defaultPluginList = AbstractC1546l.e0(new q[]{new q("MAPBOX_CAMERA_PLUGIN_ID", null), new q("MAPBOX_GESTURES_PLUGIN_ID", null), new q("MAPBOX_COMPASS_PLUGIN_ID", null), new q("MAPBOX_LOGO_PLUGIN_ID", null), new q("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new q("MAPBOX_LOCATION_COMPONENT_PLUGIN_ID", null), new q("MAPBOX_SCALEBAR_PLUGIN_ID", null), new q("MAPBOX_ANNOTATION_PLUGIN_ID", null), new q("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new q("MAPBOX_MAP_OVERLAY_PLUGIN_ID", null), new q("MAPBOX_VIEWPORT_PLUGIN_ID", null)});
    }

    public MapInitOptions(Context r14) {
        kotlin.jvm.internal.l.g(r14, "context");
        MapOptions r32 = null;
        List r42 = null;
        CameraOptions r52 = null;
        boolean r6 = false;
        String r7 = null;
        AttributeSet r8 = null;
        int r9 = 0;
        String r10 = null;
        this(r14, r32, r42, r52, r6, r7, r8, r9, r10, 510, null);
    }

    public static final /* synthetic */ List access$getDefaultPluginList$cp() {
        return defaultPluginList;
    }

    public static /* synthetic */ MapInitOptions copy$default(MapInitOptions r10, Context r11, MapOptions r12, List r13, CameraOptions r14, boolean r15, String r16, AttributeSet r17, int r18, String r19, int r20, Object r21) {
        if ((r20 & 1) == 0) goto L5;
        Context r22 = r10.context;
    L7:
        if ((r20 & 2) == 0) goto L9;
        MapOptions r32 = r10.mapOptions;
    L11:
        if ((r20 & 4) == 0) goto L13;
        List r42 = r10.plugins;
    L15:
        if ((r20 & 8) == 0) goto L17;
        CameraOptions r52 = r10.cameraOptions;
    L19:
        if ((r20 & 16) == 0) goto L21;
        boolean r6 = r10.textureView;
    L23:
        if ((r20 & 32) == 0) goto L25;
        String r7 = r10.styleUri;
    L27:
        if ((r20 & 64) == 0) goto L29;
        AttributeSet r8 = r10.attrs;
    L31:
        if ((r20 & 128) == 0) goto L33;
        int r9 = r10.antialiasingSampleCount;
    L35:
        if ((r20 & 256) == 0) goto L37;
        String r110 = r10.mapName;
    L39:
        return r10.copy(r22, r32, r42, r52, r6, r7, r8, r9, r110);
    L37:
        r110 = r19;
        goto L39
    L33:
        r9 = r18;
        goto L35
    L29:
        r8 = r17;
        goto L31
    L25:
        r7 = r16;
        goto L27
    L21:
        r6 = r15;
        goto L23
    L17:
        r52 = r14;
        goto L19
    L13:
        r42 = r13;
        goto L15
    L9:
        r32 = r12;
        goto L11
    L5:
        r22 = r11;
        goto L7
    }

    public final Context component1() {
        return this.context;
    }

    public final MapOptions component2() {
        return this.mapOptions;
    }

    public final List<r> component3() {
        return this.plugins;
    }

    public final CameraOptions component4() {
        return this.cameraOptions;
    }

    public final boolean component5() {
        return this.textureView;
    }

    public final String component6() {
        return this.styleUri;
    }

    public final AttributeSet component7() {
        return this.attrs;
    }

    public final int component8() {
        return this.antialiasingSampleCount;
    }

    public final String component9() {
        return this.mapName;
    }

    public final MapInitOptions copy(Context r12, MapOptions r13, List<? extends r> r14, CameraOptions r15, boolean r16, String r17, AttributeSet r18, int r19, String r20) {
        kotlin.jvm.internal.l.g(r12, "context");
        kotlin.jvm.internal.l.g(r13, "mapOptions");
        kotlin.jvm.internal.l.g(r14, "plugins");
        kotlin.jvm.internal.l.g(r20, "mapName");
        return new MapInitOptions(r12, r13, r14, r15, r16, r17, r18, r19, r20);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof MapInitOptions) == true) goto L8;
        return false;
    L8:
        MapInitOptions r53 = (MapInitOptions) r52;
        if (kotlin.jvm.internal.l.c(this.context, r53.context) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.mapOptions, r53.mapOptions) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.plugins, r53.plugins) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.cameraOptions, r53.cameraOptions) == true) goto L21;
        return false;
    L21:
        if (this.textureView == r53.textureView) goto L24;
        return false;
    L24:
        if (kotlin.jvm.internal.l.c(this.styleUri, r53.styleUri) == true) goto L27;
        return false;
    L27:
        if (kotlin.jvm.internal.l.c(this.attrs, r53.attrs) == true) goto L30;
        return false;
    L30:
        if (this.antialiasingSampleCount == r53.antialiasingSampleCount) goto L33;
        return false;
    L33:
        if (kotlin.jvm.internal.l.c(this.mapName, r53.mapName) == true) goto L35;
        return false;
    L35:
        return true;
    }

    public final int getAntialiasingSampleCount() {
        return this.antialiasingSampleCount;
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final CameraOptions getCameraOptions() {
        return this.cameraOptions;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getMapName() {
        return this.mapName;
    }

    public final MapOptions getMapOptions() {
        return this.mapOptions;
    }

    public final List<r> getPlugins() {
        return this.plugins;
    }

    public final String getStyleUri() {
        return this.styleUri;
    }

    public final boolean getTextureView() {
        return this.textureView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int r02 = (this.plugins.hashCode() + ((this.mapOptions.hashCode() + (this.context.hashCode() * 31)) * 31)) * 31;
        CameraOptions r12 = this.cameraOptions;
        int r22 = 0;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r03 = (r02 + r13) * 31;
        boolean r14 = this.textureView;
        int r15 = r14;
        if (r14 == 0) goto L9;
        r15 = 1;
    L9:
        int r04 = (r03 + r15) * 31;
        String r16 = this.styleUri;
        if (r16 != null) goto L12;
        int r17 = 0;
    L13:
        int r05 = (r04 + r17) * 31;
        AttributeSet r18 = this.attrs;
        if (r18 == null) goto L18;
        r22 = r18.hashCode();
    L18:
        return this.mapName.hashCode() + ((((r05 + r22) * 31) + this.antialiasingSampleCount) * 31);
    L12:
        r17 = r16.hashCode();
        goto L13
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final void setAntialiasingSampleCount(int r12) {
        this.antialiasingSampleCount = r12;
    }

    public final void setAttrs(AttributeSet r12) {
        this.attrs = r12;
    }

    public final void setCameraOptions(CameraOptions r12) {
        this.cameraOptions = r12;
    }

    public final void setMapName(String r22) {
        kotlin.jvm.internal.l.g(r22, "<set-?>");
        this.mapName = r22;
    }

    public final void setMapOptions(MapOptions r22) {
        kotlin.jvm.internal.l.g(r22, "<set-?>");
        this.mapOptions = r22;
    }

    public final void setPlugins(List<? extends r> r22) {
        kotlin.jvm.internal.l.g(r22, "<set-?>");
        this.plugins = r22;
    }

    public final void setTextureView(boolean r12) {
        this.textureView = r12;
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("MapInitOptions(context=");
        r02.append(this.context);
        r02.append(", mapOptions=");
        r02.append(this.mapOptions);
        r02.append(", plugins=");
        r02.append(this.plugins);
        r02.append(", cameraOptions=");
        r02.append(this.cameraOptions);
        r02.append(", textureView=");
        r02.append(this.textureView);
        r02.append(", styleUri=");
        r02.append(this.styleUri);
        r02.append(", attrs=");
        r02.append(this.attrs);
        r02.append(", antialiasingSampleCount=");
        r02.append(this.antialiasingSampleCount);
        r02.append(", mapName=");
        return AbstractC0028w.q(r02, this.mapName, ')');
    }

    public MapInitOptions(Context r14, MapOptions r15) {
        kotlin.jvm.internal.l.g(r14, "context");
        kotlin.jvm.internal.l.g(r15, "mapOptions");
        List r42 = null;
        CameraOptions r52 = null;
        boolean r6 = false;
        String r7 = null;
        AttributeSet r8 = null;
        int r9 = 0;
        String r10 = null;
        this(r14, r15, r42, r52, r6, r7, r8, r9, r10, 508, null);
    }

    public MapInitOptions(Context r14, MapOptions r15, List<? extends r> r16) {
        kotlin.jvm.internal.l.g(r14, "context");
        kotlin.jvm.internal.l.g(r15, "mapOptions");
        kotlin.jvm.internal.l.g(r16, "plugins");
        CameraOptions r52 = null;
        boolean r6 = false;
        String r7 = null;
        AttributeSet r8 = null;
        int r9 = 0;
        String r10 = null;
        this(r14, r15, r16, r52, r6, r7, r8, r9, r10, 504, null);
    }

    public MapInitOptions(Context r14, MapOptions r15, List<? extends r> r16, CameraOptions r17) {
        kotlin.jvm.internal.l.g(r14, "context");
        kotlin.jvm.internal.l.g(r15, "mapOptions");
        kotlin.jvm.internal.l.g(r16, "plugins");
        boolean r6 = false;
        String r7 = null;
        AttributeSet r8 = null;
        int r9 = 0;
        String r10 = null;
        this(r14, r15, r16, r17, r6, r7, r8, r9, r10, 496, null);
    }

    public MapInitOptions(Context r14, MapOptions r15, List<? extends r> r16, CameraOptions r17, boolean r18) {
        kotlin.jvm.internal.l.g(r14, "context");
        kotlin.jvm.internal.l.g(r15, "mapOptions");
        kotlin.jvm.internal.l.g(r16, "plugins");
        String r7 = null;
        AttributeSet r8 = null;
        int r9 = 0;
        String r10 = null;
        this(r14, r15, r16, r17, r18, r7, r8, r9, r10, 480, null);
    }

    public MapInitOptions(Context r14, MapOptions r15, List<? extends r> r16, CameraOptions r17, boolean r18, String r19) {
        kotlin.jvm.internal.l.g(r14, "context");
        kotlin.jvm.internal.l.g(r15, "mapOptions");
        kotlin.jvm.internal.l.g(r16, "plugins");
        AttributeSet r8 = null;
        int r9 = 0;
        String r10 = null;
        this(r14, r15, r16, r17, r18, r19, r8, r9, r10, 448, null);
    }

    public MapInitOptions(Context r14, MapOptions r15, List<? extends r> r16, CameraOptions r17, boolean r18, String r19, AttributeSet r20) {
        kotlin.jvm.internal.l.g(r14, "context");
        kotlin.jvm.internal.l.g(r15, "mapOptions");
        kotlin.jvm.internal.l.g(r16, "plugins");
        int r9 = 0;
        String r10 = null;
        this(r14, r15, r16, r17, r18, r19, r20, r9, r10, 384, null);
    }

    public MapInitOptions(Context r14, MapOptions r15, List<? extends r> r16, CameraOptions r17, boolean r18, String r19, AttributeSet r20, int r21) {
        kotlin.jvm.internal.l.g(r14, "context");
        kotlin.jvm.internal.l.g(r15, "mapOptions");
        kotlin.jvm.internal.l.g(r16, "plugins");
        String r10 = null;
        this(r14, r15, r16, r17, r18, r19, r20, r21, r10, 256, null);
    }

    public MapInitOptions(Context r22, MapOptions r32, List<? extends r> r42, CameraOptions r52, boolean r6, String r7, AttributeSet r8, int r9, String r10) {
        kotlin.jvm.internal.l.g(r22, "context");
        kotlin.jvm.internal.l.g(r32, "mapOptions");
        kotlin.jvm.internal.l.g(r42, "plugins");
        kotlin.jvm.internal.l.g(r10, "mapName");
        this.context = r22;
        this.mapOptions = r32;
        this.plugins = r42;
        this.cameraOptions = r52;
        this.textureView = r6;
        this.styleUri = r7;
        this.attrs = r8;
        this.antialiasingSampleCount = r9;
        this.mapName = r10;
    }

    public /* synthetic */ MapInitOptions(Context r10, MapOptions r11, List r12, CameraOptions r13, boolean r14, String r15, AttributeSet r16, int r17, String r18, int r19, kotlin.jvm.internal.f r20) {
        if ((r19 & 2) == 0) goto L5;
        MapOptions r110 = Companion.getDefaultMapOptions(r10);
    L7:
        if ((r19 & 4) == 0) goto L9;
        List r32 = defaultPluginList;
    L10:
        AttributeSet r52 = null;
        if ((r19 & 8) == 0) goto L13;
        CameraOptions r42 = null;
    L15:
        if ((r19 & 16) == 0) goto L17;
        boolean r6 = false;
    L19:
        if ((r19 & 32) == 0) goto L21;
        String r7 = Style.STANDARD;
    L23:
        if ((r19 & 64) != 0) goto L27;
        r52 = r16;
    L27:
        if ((r19 & 128) == 0) goto L29;
        int r8 = 1;
    L31:
        if ((r19 & 256) == 0) goto L33;
        String r02 = "";
    L34:
        this(r10, r110, r32, r42, r6, r7, r52, r8, r02);
        return;
    L33:
        r02 = r18;
        goto L34
    L29:
        r8 = r17;
        goto L31
    L21:
        r7 = r15;
        goto L23
    L17:
        r6 = r14;
        goto L19
    L13:
        r42 = r13;
        goto L15
    L9:
        r32 = r12;
        goto L10
    L5:
        r110 = r11;
        goto L7
    }
}
