package com.mapbox.maps;

import B3.C0095u;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.Cancelable;
import com.mapbox.common.MapboxOptions;
import com.mapbox.common.module.provider.MapboxModuleProvider;
import com.mapbox.common.module.provider.ModuleProviderArgument;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.attribution.AttributionLayout;
import com.mapbox.maps.attribution.AttributionMeasure;
import com.mapbox.maps.attribution.AttributionParser;
import com.mapbox.maps.module.MapTelemetry;
import i1.AbstractC1193j;
import i1.AbstractC1196m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import m4.EnumC1377b;
import o5.C1514n;

/* loaded from: classes.dex */
public class Snapshotter {
    public static final Companion Companion = null;
    private static final String TAG = "Snapshotter";
    private List<Cancelable> cancelableEvents;
    private final WeakReference<Context> context;
    private MapSnapshotter coreSnapshotter;
    private Cancelable loadingErrorCancelable;
    private final MapSnapshotOptions mapSnapshotOptions;
    private final float pixelRatio;
    private final SnapshotOverlayOptions snapshotOverlayOptions;
    private SnapshotStyleListener snapshotStyleCallback;
    private Cancelable styleLoadedCancelable;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f r12) {
            this();
        }

        public final void clearData(AsyncOperationResultCallback r22) {
            kotlin.jvm.internal.l.g(r22, "callback");
            MapsResourceOptions.clearData(r22);
        }

        public final /* synthetic */ Snapshotter invoke$maps_sdk_release(WeakReference r8, MapSnapshotOptions r9, SnapshotOverlayOptions r10, MapSnapshotter r11) {
            kotlin.jvm.internal.l.g(r8, "context");
            kotlin.jvm.internal.l.g(r9, "options");
            kotlin.jvm.internal.l.g(r10, "overlayOptions");
            kotlin.jvm.internal.l.g(r11, "coreSnapshotter");
            return new Snapshotter(r8, r9, r10, r11, null);
        }

        private Companion() {
        }
    }

    public static final class Logo {
        private final Bitmap large;
        private final float scale;
        private final Bitmap small;

        public Logo(Bitmap r22, Bitmap r32, float r42) {
            kotlin.jvm.internal.l.g(r22, "large");
            kotlin.jvm.internal.l.g(r32, "small");
            this.large = r22;
            this.small = r32;
            this.scale = r42;
        }

        public static /* synthetic */ Logo copy$default(Logo r02, Bitmap r12, Bitmap r22, float r32, int r42, Object r52) {
            if ((r42 & 1) == 0) goto L6;
            r12 = r02.large;
        L6:
            if ((r42 & 2) == 0) goto L9;
            r22 = r02.small;
        L9:
            if ((r42 & 4) == 0) goto L12;
            r32 = r02.scale;
        L12:
            return r02.copy(r12, r22, r32);
        }

        public final Bitmap component1() {
            return this.large;
        }

        public final Bitmap component2() {
            return this.small;
        }

        public final float component3() {
            return this.scale;
        }

        public final Logo copy(Bitmap r22, Bitmap r32, float r42) {
            kotlin.jvm.internal.l.g(r22, "large");
            kotlin.jvm.internal.l.g(r32, "small");
            return new Logo(r22, r32, r42);
        }

        public boolean equals(Object r52) {
            if (this != r52) goto L6;
            return true;
        L6:
            if ((r52 instanceof Logo) == true) goto L8;
            return false;
        L8:
            Logo r53 = (Logo) r52;
            if (kotlin.jvm.internal.l.c(this.large, r53.large) == true) goto L12;
            return false;
        L12:
            if (kotlin.jvm.internal.l.c(this.small, r53.small) == true) goto L15;
            return false;
        L15:
            if (Float.compare(this.scale, r53.scale) == 0) goto L17;
            return false;
        L17:
            return true;
        }

        public final Bitmap getLarge() {
            return this.large;
        }

        public final float getScale() {
            return this.scale;
        }

        public final Bitmap getSmall() {
            return this.small;
        }

        public int hashCode() {
            int r02 = this.large.hashCode() * 31;
            int r12 = (this.small.hashCode() + r02) * 31;
            return Float.floatToIntBits(this.scale) + r12;
        }

        public String toString() {
            StringBuilder r02 = new StringBuilder("Logo(large=");
            r02.append(this.large);
            r02.append(", small=");
            r02.append(this.small);
            r02.append(", scale=");
            return f5.f.t(r02, this.scale, ')');
        }
    }

    /* renamed from: com.mapbox.maps.Snapshotter$dispatchTelemetryTurnstileEvent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements B5.c {
        final /* synthetic */ Context $context;

        public AnonymousClass1(Context r12) {
            this.$context = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            return invoke((EnumC1377b) r12);
        }

        public final ModuleProviderArgument[] invoke(EnumC1377b r32) {
            kotlin.jvm.internal.l.g(r32, "it");
            return new ModuleProviderArgument[]{new ModuleProviderArgument(Context.class, this.$context.getApplicationContext())};
        }
    }

    static {
        Companion = new Companion(null);
    }

    public Snapshotter(Context r8, MapSnapshotOptions r9) {
        kotlin.jvm.internal.l.g(r8, "context");
        kotlin.jvm.internal.l.g(r9, "options");
        SnapshotOverlayOptions r42 = null;
        this(r8, r9, r42, 4, null);
    }

    private static final void _init_$lambda$1(WeakReference r12, MapLoadingError r22) {
        kotlin.jvm.internal.l.g(r12, "$weakSelf");
        kotlin.jvm.internal.l.g(r22, "it");
        Snapshotter r13 = (Snapshotter) r12.get();
        if (r13 == null) goto L11;
        Cancelable r02 = r13.loadingErrorCancelable;
        if (r02 == null) goto L7;
        r02.cancel();
    L7:
        SnapshotStyleListener r14 = r13.snapshotStyleCallback;
        if (r14 == null) goto L12;
        String r23 = r22.getMessage();
        kotlin.jvm.internal.l.f(r23, "it.message");
        r14.onDidFailLoadingStyle(r23);
        return;
    L12:
        return;
    }

    private static final void _init_$lambda$11(WeakReference r12, StyleImageMissing r22) {
        kotlin.jvm.internal.l.g(r12, "$weakSelf");
        kotlin.jvm.internal.l.g(r22, "it");
        Snapshotter r13 = (Snapshotter) r12.get();
        if (r13 == null) goto L8;
        SnapshotStyleListener r14 = r13.snapshotStyleCallback;
        if (r14 == null) goto L9;
        String r23 = r22.getImageId();
        kotlin.jvm.internal.l.f(r23, "it.imageId");
        r14.onStyleImageMissing(r23);
        return;
    L9:
        return;
    }

    private static final void _init_$lambda$5(WeakReference r42, StyleDataLoaded r52) {
        kotlin.jvm.internal.l.g(r42, "$weakSelf");
        kotlin.jvm.internal.l.g(r52, "it");
        if (r52.getType() != StyleDataLoadedType.STYLE) goto L12;
        Snapshotter r43 = (Snapshotter) r42.get();
        if (r43 == null) goto L13;
        MapSnapshotter r53 = r43.coreSnapshotter;
        if (r53 == null) goto L14;
        SnapshotStyleListener r02 = r43.snapshotStyleCallback;
        if (r02 == null) goto L15;
        r02.onDidFinishLoadingStyle(new Style(r53, r43.pixelRatio, new com.mapbox.common.module.cronet.a(22)));
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private static final void _init_$lambda$5$lambda$4$lambda$3$lambda$2(MapLoadingError r12) {
        kotlin.jvm.internal.l.g(r12, "it");
    }

    private static final void _init_$lambda$9(WeakReference r52, StyleLoaded r6) {
        kotlin.jvm.internal.l.g(r52, "$weakSelf");
        kotlin.jvm.internal.l.g(r6, "it");
        Snapshotter r53 = (Snapshotter) r52.get();
        if (r53 == null) goto L13;
        MapSnapshotter r62 = r53.coreSnapshotter;
        if (r62 == null) goto L9;
        SnapshotStyleListener r02 = r53.snapshotStyleCallback;
        if (r02 == null) goto L9;
        r02.onDidFullyLoadStyle(new Style(r62, r53.pixelRatio, new com.mapbox.common.module.cronet.a(23)));
    L9:
        Cancelable r54 = r53.styleLoadedCancelable;
        if (r54 == null) goto L14;
        r54.cancel();
        return;
    L14:
        return;
    }

    private static final void _init_$lambda$9$lambda$8$lambda$7$lambda$6(MapLoadingError r12) {
        kotlin.jvm.internal.l.g(r12, "it");
    }

    public static /* synthetic */ void a(WeakReference r02, MapLoadingError r12) {
        _init_$lambda$1(r02, r12);
    }

    private final void addOverlay(Bitmap r22, SnapshotOverlay r32) {
        Context r02 = this.context.get();
        if (r02 == null) goto L6;
        drawOverlay(r22, r32, ((int) r02.getResources().getDisplayMetrics().density) * 4);
        return;
    }

    public static /* synthetic */ void b(Snapshotter r02, SnapshotResultCallback r12, SnapshotOverlayCallback r22, Expected r32) {
        start$lambda$17(r02, r12, r22, r32);
    }

    public static /* synthetic */ CameraOptions c(String r02) {
        return cameraForCoordinates$lambda$20(r02);
    }

    private final float calculateLogoScale(Context r32, Bitmap r42, Bitmap r52) {
        kotlin.jvm.internal.l.f(r32.getResources().getDisplayMetrics(), "context.resources.displayMetrics");
        float r02 = r3.widthPixels / r42.getWidth();
        float r33 = r3.heightPixels / r42.getHeight();
        float r34 = Math.min((r52.getWidth() / r02) / r52.getWidth(), (r52.getHeight() / r33) / r52.getHeight()) * 2;
        float r43 = 1.0f;
        if (r34 > 1.0f) goto L8;
        r43 = 0.6f;
        if (r34 < 0.6f) goto L8;
        return r34;
    L8:
        return r43;
    }

    private static final CameraOptions cameraForCoordinates$lambda$20(String r22) {
        kotlin.jvm.internal.l.g(r22, "it");
        MapboxLogger.logE(TAG, "Error occurred in synchronous cameraForCoordinates: " + r22 + ", empty cameraState will be returned");
        CameraOptions r23 = new CameraOptions.Builder().build();
        kotlin.jvm.internal.l.f(r23, "Builder().apply(block).build()");
        return r23;
    }

    public static final void clearData(AsyncOperationResultCallback r12) {
        Companion.clearData(r12);
    }

    private final String createAttributionString(SnapshotOverlay r42, boolean r52) {
        Context r02 = this.context.get();
        if (r02 == null) goto L6;
        AttributionParser.Options r12 = new AttributionParser.Options(r02);
        Object[] r43 = r42.getAttributions().toArray(new String[0]);
        kotlin.jvm.internal.l.e(r43, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] r44 = (String[]) r43;
        return r12.withAttributionData((String[]) Arrays.copyOf(r44, r44.length)).withCopyrightSign(false).withImproveMap(false).withMapboxPrivacyPolicy(false).withTelemetryAttribution(false).withMapboxGeofencingConsent(false).build().createAttributionString(r52);
    L6:
        return "";
    }

    private final Logo createScaledLogo(Context r12, Bitmap r13) {
        Bitmap r32 = BitmapFactory.decodeResource(r12.getResources(), R.drawable.mapbox_logo_icon, null);
        kotlin.jvm.internal.l.f(r32, "logo");
        float r132 = calculateLogoScale(r12, r13, r32);
        Matrix r02 = new Matrix();
        r02.postScale(r132, r132);
        Bitmap r122 = BitmapFactory.decodeResource(r12.getResources(), R.drawable.mapbox_logo_helmet, null);
        Bitmap r14 = Bitmap.createBitmap(r32, 0, 0, r32.getWidth(), r32.getHeight(), r02, true);
        kotlin.jvm.internal.l.f(r14, "createBitmap(logo, 0, 0,…ogo.height, matrix, true)");
        Bitmap r123 = Bitmap.createBitmap(r122, 0, 0, r122.getWidth(), r122.getHeight(), r02, true);
        kotlin.jvm.internal.l.f(r123, "createBitmap(helmet, 0, …met.height, matrix, true)");
        return new Logo(r14, r123, r132);
    }

    private final TextView createTextView(Context r7, SnapshotOverlay r8, boolean r9, float r10) {
        Resources r02 = r7.getResources();
        int r12 = R.color.mapbox_gray_dark;
        Resources.Theme r22 = r7.getTheme();
        ThreadLocal r32 = AbstractC1196m.f12518a;
        int r03 = AbstractC1193j.a(r02, r12, r22);
        int r23 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int r33 = View.MeasureSpec.makeMeasureSpec(0, 0);
        TextView r42 = new TextView(r7);
        r42.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        String r72 = createAttributionString(r8, r9);
        if (r72.length() <= 0) goto L5;
        r42.setSingleLine(true);
        r42.setTextSize(10 * r10);
        r42.setTextColor(r03);
        r42.setBackgroundResource(R.drawable.mapbox_rounded_corner);
        r42.setText(Html.fromHtml(r72));
        r42.measure(r23, r33);
        r42.layout(0, 0, r42.getMeasuredWidth(), r42.getMeasuredHeight());
    L5:
        return r42;
    }

    public static /* synthetic */ void d(WeakReference r02, StyleImageMissing r12) {
        _init_$lambda$11(r02, r12);
    }

    private final void dispatchTelemetryTurnstileEvent(Context r42) {
        ((MapTelemetry) MapboxModuleProvider.INSTANCE.createModule(EnumC1377b.f13429f, new AnonymousClass1(r42))).onAppUserTurnstileEvent();
    }

    private final void drawAttribution(SnapshotOverlay r12, AttributionMeasure r22, AttributionLayout r32) {
        PointF r33 = r32.getAnchorPoint();
        if (r33 == null) goto L5;
        drawAttribution(r12.getCanvas(), r22, r33);
        return;
    L5:
        MapboxLogger.logE(TAG, "Could not generate attribution for snapshot size: " + r12.getCanvas().getWidth() + 'x' + r12.getCanvas().getHeight() + ". You are required to provide your own attribution for the used sources: " + r12.getAttributions());
    }

    private final void drawLogo(Bitmap r32, Canvas r42, int r52, AttributionLayout r6) {
        Bitmap r62 = r6.getLogo();
        if (r62 == null) goto L6;
        r42.drawBitmap(r62, r52, (r32.getHeight() - r62.getHeight()) - r52, null);
        return;
    }

    private final void drawOverlay(Bitmap r42, SnapshotOverlay r52, int r6) {
        Context r02 = this.context.get();
        if (r02 == null) goto L13;
        AttributionMeasure r03 = getAttributionMeasure(r02, r52, r42, r6);
        AttributionLayout r12 = r03.measure();
        if (r12 != null) goto L7;
        return;
    L7:
        if (this.snapshotOverlayOptions.getShowLogo() == false) goto L10;
        drawLogo(r42, r52.getCanvas(), r6, r12);
    L10:
        if (this.snapshotOverlayOptions.getShowAttributes() == false) goto L15;
        drawAttribution(r52, r03, r12);
        return;
    L15:
        return;
    }

    public static /* synthetic */ void e(MapLoadingError r02) {
        _init_$lambda$9$lambda$8$lambda$7$lambda$6(r02);
    }

    public static /* synthetic */ void f(WeakReference r02, StyleDataLoaded r12) {
        _init_$lambda$5(r02, r12);
    }

    public static /* synthetic */ void g(MapLoadingError r02) {
        _init_$lambda$5$lambda$4$lambda$3$lambda$2(r02);
    }

    private final AttributionMeasure getAttributionMeasure(Context r10, SnapshotOverlay r11, Bitmap r12, int r13) {
        Logo r02 = createScaledLogo(r10, r12);
        return new AttributionMeasure(r12, r02.getLarge(), r02.getSmall(), createTextView(r10, r11, false, r02.getScale()), createTextView(r10, r11, true, r02.getScale()), r13);
    }

    public static /* synthetic */ void h(WeakReference r02, StyleLoaded r12) {
        _init_$lambda$9(r02, r12);
    }

    private final MapSnapshotter requireCoreSnapshotter() {
        MapSnapshotter r02 = this.coreSnapshotter;
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new SnapshotterDestroyedException();
    }

    public static /* synthetic */ void start$default(Snapshotter r02, SnapshotOverlayCallback r12, SnapshotResultCallback r22, int r32, Object r42) {
        if (r42 != null) goto L9;
        if ((r32 & 1) == 0) goto L6;
        r12 = null;
    L6:
        r02.start(r12, r22);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
    }

    private static final void start$lambda$17(Snapshotter r52, SnapshotResultCallback r6, SnapshotOverlayCallback r7, Expected r8) {
        kotlin.jvm.internal.l.g(r52, "this$0");
        kotlin.jvm.internal.l.g(r6, "$resultCallback");
        kotlin.jvm.internal.l.g(r8, "result");
        if (r8.isValue() == false) goto L17;
        final MapSnapshot r82 = (MapSnapshot) r8.getValue();
        if (r82 == null) goto L14;
        Image r02 = r82.moveImage();
        if (r02 == null) goto L12;
        Bitmap r22 = Bitmap.createBitmap(r02.getWidth(), r02.getHeight(), Bitmap.Config.ARGB_8888);
        r22.copyPixelsFromBuffer(r02.getData().getBuffer());
        final Canvas r03 = new Canvas(r22);
        SnapshotOverlay r32 = new Snapshotter$start$1$1$snapshotOverlay$1(r03, r82);
        if (r7 == null) goto L11;
        r7.onSnapshotOverlay(r32);
    L11:
        r52.addOverlay(r22, r32);
        r6.onSnapshotResult(r22, null);
    L13:
        C1514n r53 = C1514n.f14137a;
    L15:
        if (r53 != null) goto L22;
        r6.onSnapshotResult(null, "Snapshot was empty.");
        return;
    L22:
        return;
    L12:
        r6.onSnapshotResult(null, "Moving image data failed!");
        goto L13
    L14:
        r53 = null;
        goto L15
    L17:
        String r54 = (String) r8.getError();
        if (r54 != null) goto L20;
        r54 = "Undefined error happened.";
    L20:
        r6.onSnapshotResult(null, r54);
    }

    private final Cancelable subscribeMapLoadingError(MapLoadingErrorCallback r22) {
        Cancelable r23 = requireCoreSnapshotter().subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "requireCoreSnapshotter()…(mapLoadingErrorCallback)");
        return r23;
    }

    private final Cancelable subscribeStyleDataLoaded(StyleDataLoadedCallback r22) {
        Cancelable r23 = requireCoreSnapshotter().subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "requireCoreSnapshotter()…(styleDataLoadedCallback)");
        return r23;
    }

    private final Cancelable subscribeStyleImageMissing(StyleImageMissingCallback r22) {
        Cancelable r23 = requireCoreSnapshotter().subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "requireCoreSnapshotter()…tyleImageMissingCallback)");
        return r23;
    }

    private final Cancelable subscribeStyleLoaded(StyleLoadedCallback r22) {
        Cancelable r23 = requireCoreSnapshotter().subscribe(r22);
        kotlin.jvm.internal.l.f(r23, "requireCoreSnapshotter()…ribe(styleLoadedCallback)");
        return r23;
    }

    public final CameraOptions cameraForCoordinates(List<Point> r8, EdgeInsets r9, Double r10, Double r11) {
        kotlin.jvm.internal.l.g(r8, "coordinates");
        MapSnapshotter r12 = requireCoreSnapshotter();
        CameraOptions.Builder r02 = new CameraOptions.Builder();
        r02.bearing(r10);
        r02.pitch(r11);
        CameraOptions r32 = r02.build();
        kotlin.jvm.internal.l.f(r32, "Builder().apply(block).build()");
        CameraOptions r82 = r12.cameraForCoordinates(r8, r32, r9, null, null).getValueOrElse(new com.mapbox.common.module.cronet.a(24));
        kotlin.jvm.internal.l.f(r82, "requireCoreSnapshotter()…e cameraOptions { }\n    }");
        return r82;
    }

    public final void cancel() {
        requireCoreSnapshotter().cancel();
    }

    public final CoordinateBounds coordinateBoundsForCamera(CameraOptions r22) {
        kotlin.jvm.internal.l.g(r22, "options");
        CoordinateBounds r23 = requireCoreSnapshotter().coordinateBoundsForCamera(r22);
        kotlin.jvm.internal.l.f(r23, "requireCoreSnapshotter()…eBoundsForCamera(options)");
        return r23;
    }

    public final void destroy() {
        cancel();
        Iterator<T> r02 = this.cancelableEvents.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((Cancelable) r02.next()).cancel();
        goto L4
    L6:
        this.cancelableEvents.clear();
        Cancelable r03 = this.loadingErrorCancelable;
        if (r03 == null) goto L9;
        r03.cancel();
    L9:
        Cancelable r04 = this.styleLoadedCancelable;
        if (r04 == null) goto L12;
        r04.cancel();
    L12:
        this.snapshotStyleCallback = null;
        this.coreSnapshotter = null;
    }

    public final CameraState getCameraState() {
        CameraState r02 = requireCoreSnapshotter().getCameraState();
        kotlin.jvm.internal.l.f(r02, "requireCoreSnapshotter().cameraState");
        return r02;
    }

    public final Size getSize() {
        Size r02 = requireCoreSnapshotter().getSize();
        kotlin.jvm.internal.l.f(r02, "requireCoreSnapshotter().size");
        return r02;
    }

    public final /* synthetic */ SnapshotStyleListener getSnapshotStyleCallback$maps_sdk_release() {
        return this.snapshotStyleCallback;
    }

    public final String getStyleJson() {
        String r02 = requireCoreSnapshotter().getStyleJSON();
        kotlin.jvm.internal.l.f(r02, "requireCoreSnapshotter().styleJSON");
        return r02;
    }

    public final String getStyleUri() {
        String r02 = requireCoreSnapshotter().getStyleURI();
        kotlin.jvm.internal.l.f(r02, "requireCoreSnapshotter().styleURI");
        return r02;
    }

    public final void setCamera(CameraOptions r22) {
        kotlin.jvm.internal.l.g(r22, "cameraOptions");
        requireCoreSnapshotter().setCamera(r22);
    }

    public final void setSize(Size r22) {
        kotlin.jvm.internal.l.g(r22, "size");
        requireCoreSnapshotter().setSize(r22);
    }

    public final /* synthetic */ void setSnapshotStyleCallback$maps_sdk_release(SnapshotStyleListener r12) {
        this.snapshotStyleCallback = r12;
    }

    public final void setStyleJson(String r22) {
        kotlin.jvm.internal.l.g(r22, "styleJson");
        requireCoreSnapshotter().setStyleJSON(r22);
    }

    public final void setStyleListener(SnapshotStyleListener r22) {
        kotlin.jvm.internal.l.g(r22, "listener");
        this.snapshotStyleCallback = r22;
    }

    public final void setStyleUri(String r22) {
        kotlin.jvm.internal.l.g(r22, "styleUri");
        requireCoreSnapshotter().setStyleURI(r22);
    }

    public final void start(SnapshotOverlayCallback r42, SnapshotResultCallback r52) {
        kotlin.jvm.internal.l.g(r52, "resultCallback");
        if (getStyleJson().length() == 0) goto L5;
    L9:
        requireCoreSnapshotter().start(new C0095u(this, r52, r42, 7));
        return;
    L5:
        if (getStyleUri().length() != 0) goto L9;
        throw new IllegalStateException("It's required to call setUri or setJson to provide a style definition before calling start.");
    }

    public final List<CanonicalTileID> tileCover(TileCoverOptions r22, CameraOptions r32) {
        kotlin.jvm.internal.l.g(r22, "tileCoverOptions");
        List<CanonicalTileID> r23 = requireCoreSnapshotter().tileCover(r22, r32);
        kotlin.jvm.internal.l.f(r23, "requireCoreSnapshotter()…erOptions, cameraOptions)");
        return r23;
    }

    public /* synthetic */ Snapshotter(WeakReference r12, MapSnapshotOptions r22, SnapshotOverlayOptions r32, MapSnapshotter r42, kotlin.jvm.internal.f r52) {
        this(r12, r22, r32, r42);
    }

    public /* synthetic */ Snapshotter(Context r22, MapSnapshotOptions r32, SnapshotOverlayOptions r42, int r52, kotlin.jvm.internal.f r6) {
        if ((r52 & 4) == 0) goto L5;
        r42 = new SnapshotOverlayOptions(false, false, 3, null);
    L5:
        this(r22, r32, r42);
    }

    public Snapshotter(Context r22, MapSnapshotOptions r32, SnapshotOverlayOptions r42) {
        kotlin.jvm.internal.l.g(r22, "context");
        kotlin.jvm.internal.l.g(r32, "options");
        kotlin.jvm.internal.l.g(r42, "overlayOptions");
        this.cancelableEvents = new ArrayList();
        if (K5.f.t0(MapboxOptions.getAccessToken()) == true) goto L7;
        this.context = new WeakReference(r22);
        this.mapSnapshotOptions = r32;
        this.snapshotOverlayOptions = r42;
        this.pixelRatio = r22.getResources().getDisplayMetrics().density;
        this.coreSnapshotter = new MapSnapshotter(r32);
        dispatchTelemetryTurnstileEvent(r22);
        final WeakReference r23 = new WeakReference(this);
        this.loadingErrorCancelable = subscribeMapLoadingError(new m(r23));
        this.cancelableEvents.add(subscribeStyleDataLoaded(new n(r23)));
        this.styleLoadedCancelable = subscribeStyleLoaded(new n(r23));
        this.cancelableEvents.add(subscribeStyleImageMissing(new n(r23)));
        return;
    L7:
        throw new MapboxConfigurationException();
    }

    private final void drawAttribution(Canvas r22, AttributionMeasure r32, PointF r42) {
        r22.save();
        r22.translate(r42.x, r42.y);
        r32.getTextView().draw(r22);
        r22.restore();
    }

    private Snapshotter(WeakReference<Context> r22, MapSnapshotOptions r32, SnapshotOverlayOptions r42, MapSnapshotter r52) {
        this.cancelableEvents = new ArrayList();
        this.context = r22;
        this.mapSnapshotOptions = r32;
        this.snapshotOverlayOptions = r42;
        this.coreSnapshotter = r52;
        this.pixelRatio = 1.0f;
    }
}
