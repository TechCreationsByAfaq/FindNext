package com.mapbox.maps;

import com.mapbox.common.Cancelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.A;
import o5.C1514n;
import o5.InterfaceC1501a;
import p4.C1530a;
import p4.C1531b;
import p4.C1532c;
import p4.C1533d;
import q4.C1580e;
import q4.EnumC1576a;
import q4.EnumC1577b;
import q4.EnumC1578c;
import q4.EnumC1579d;

/* loaded from: classes.dex */
public final class NativeObserver {
    private final Set<? extends Cancelable> _cancelableSet;
    private final Set<? extends Cancelable> _resubscribableSet;
    private final CopyOnWriteArraySet<ExtendedCancelable> cancelableSet;
    private final CopyOnWriteArraySet<MapLoadingErrorCallback> mapLoadingErrorCallbackSet;
    private final NativeMapImpl observable;
    private final CopyOnWriteArraySet<ResubscribeExtendedCancelable> resubscribableSet;

    public class ExtendedCancelable implements Cancelable {
        private final Set<ExtendedCancelable> cancelableSet;
        private final Object listener;
        private final B5.a onCancel;
        private final Cancelable originalCancelable;
        final /* synthetic */ NativeObserver this$0;

        public ExtendedCancelable(NativeObserver r22, Cancelable r32, B5.a r42, Set<ExtendedCancelable> r52, Object r6) {
            kotlin.jvm.internal.l.g(r32, "originalCancelable");
            kotlin.jvm.internal.l.g(r52, "cancelableSet");
            this.this$0 = r22;
            this.originalCancelable = r32;
            this.onCancel = r42;
            this.cancelableSet = r52;
            this.listener = r6;
            r52.add(this);
        }

        @Override // com.mapbox.common.Cancelable
        public void cancel() {
            this.cancelableSet.remove(this);
            getOriginalCancelable().cancel();
            B5.a r02 = this.onCancel;
            if (r02 == null) goto L6;
            r02.invoke();
            return;
        }

        public boolean equals(Object r52) {
            if (this != r52) goto L5;
            return true;
        L5:
            Class<?> r12 = getClass();
            if (r52 == null) goto L8;
            Class<?> r22 = r52.getClass();
        L10:
            if (r12.equals(r22) == true) goto L12;
            return false;
        L12:
            kotlin.jvm.internal.l.e(r52, "null cannot be cast to non-null type com.mapbox.maps.NativeObserver.ExtendedCancelable");
            ExtendedCancelable r53 = (ExtendedCancelable) r52;
            if (kotlin.jvm.internal.l.c(getOriginalCancelable(), r53.getOriginalCancelable()) == true) goto L16;
            return false;
        L16:
            if (kotlin.jvm.internal.l.c(this.cancelableSet, r53.cancelableSet) == true) goto L19;
            return false;
        L19:
            if (kotlin.jvm.internal.l.c(this.onCancel, r53.onCancel) == true) goto L22;
            return false;
        L22:
            if (kotlin.jvm.internal.l.c(this.listener, r53.listener) == true) goto L24;
            return false;
        L24:
            return true;
        L8:
            r22 = null;
            goto L10
        }

        public final Object getListener() {
            return this.listener;
        }

        public final B5.a getOnCancel() {
            return this.onCancel;
        }

        public Cancelable getOriginalCancelable() {
            return this.originalCancelable;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{getOriginalCancelable(), this.cancelableSet, this.onCancel, this.listener});
        }

        public /* synthetic */ ExtendedCancelable(NativeObserver r8, Cancelable r9, B5.a r10, Set r11, Object r12, int r13, kotlin.jvm.internal.f r14) {
            if ((r13 & 2) == 0) goto L5;
            B5.a r42 = null;
        L7:
            if ((r13 & 4) == 0) goto L9;
            r11 = NativeObserver.access$getCancelableSet$p(r8);
        L9:
            Set r52 = r11;
            if ((r13 & 8) == 0) goto L12;
            Object r6 = null;
        L13:
            this(r8, r9, r42, r52, r6);
            return;
        L12:
            r6 = r12;
            goto L13
        L5:
            r42 = r10;
            goto L7
        }
    }

    public final class ResubscribeExtendedCancelable extends ExtendedCancelable {
        private Cancelable originalCancelable;
        private final B5.a resubscriber;
        final /* synthetic */ NativeObserver this$0;

        public ResubscribeExtendedCancelable(NativeObserver r7, B5.a r8, Cancelable r9, Set<ResubscribeExtendedCancelable> r10, B5.a r11, Object r12) {
            kotlin.jvm.internal.l.g(r8, "resubscriber");
            kotlin.jvm.internal.l.g(r9, "originalCancelable");
            kotlin.jvm.internal.l.g(r10, "cancelableSet");
            this.this$0 = r7;
            if ((r10 instanceof C5.a) == true) goto L5;
        L15:
            super(r7, r9, r11, r10, r12);
            this.resubscriber = r8;
            this.originalCancelable = r9;
            return;
        L12:
            e = move-exception;
            kotlin.jvm.internal.l.j(e, A.class.getName());
            throw e;
        L5:
            if ((r10 instanceof C5.f) == true) goto L15;
            A.f(r10, "kotlin.collections.MutableSet");
            throw null;
        }

        @Override // com.mapbox.maps.NativeObserver.ExtendedCancelable
        public boolean equals(Object r32) {
            if (this != r32) goto L5;
            return true;
        L5:
            if (r32 == null) goto L7;
            Class<?> r02 = r32.getClass();
        L9:
            if (ResubscribeExtendedCancelable.class.equals(r02) == true) goto L12;
            return false;
        L12:
            if (super.equals(r32) == true) goto L14;
            return false;
        L14:
            kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type com.mapbox.maps.NativeObserver.ResubscribeExtendedCancelable");
            return kotlin.jvm.internal.l.c(this.resubscriber, ((ResubscribeExtendedCancelable) r32).resubscriber);
        L7:
            r02 = null;
            goto L9
        }

        @Override // com.mapbox.maps.NativeObserver.ExtendedCancelable
        public Cancelable getOriginalCancelable() {
            return this.originalCancelable;
        }

        @Override // com.mapbox.maps.NativeObserver.ExtendedCancelable
        public int hashCode() {
            return Objects.hash(new Object[]{Integer.valueOf(super.hashCode()), this.resubscriber});
        }

        public final void resubscribe() {
            getOriginalCancelable().cancel();
            setOriginalCancelable((Cancelable) this.resubscriber.invoke());
        }

        public void setOriginalCancelable(Cancelable r22) {
            kotlin.jvm.internal.l.g(r22, "<set-?>");
            this.originalCancelable = r22;
        }

        public /* synthetic */ ResubscribeExtendedCancelable(NativeObserver r10, B5.a r11, Cancelable r12, Set r13, B5.a r14, Object r15, int r16, kotlin.jvm.internal.f r17) {
            if ((r16 & 8) == 0) goto L5;
            B5.a r7 = null;
        L7:
            if ((r16 & 16) == 0) goto L9;
            Object r8 = null;
        L10:
            this(r10, r11, r12, r13, r7, r8);
            return;
        L9:
            r8 = r15;
            goto L10
        L5:
            r7 = r14;
            goto L7
        }
    }

    /* renamed from: com.mapbox.maps.NativeObserver$subscribeMapLoadingError$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements B5.a {
        final /* synthetic */ MapLoadingErrorCallback $mapLoadingErrorCallback;
        final /* synthetic */ B5.a $onCancel;
        final /* synthetic */ NativeObserver this$0;

        public AnonymousClass1(NativeObserver r12, MapLoadingErrorCallback r22, B5.a r32) {
            this.this$0 = r12;
            this.$mapLoadingErrorCallback = r22;
            this.$onCancel = r32;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m36invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m36invoke() {
            NativeObserver.access$getMapLoadingErrorCallbackSet$p(this.this$0).remove(this.$mapLoadingErrorCallback);
            B5.a r02 = this.$onCancel;
            if (r02 == null) goto L6;
            r02.invoke();
            return;
        }
    }

    public NativeObserver(NativeMapImpl r22) {
        kotlin.jvm.internal.l.g(r22, "observable");
        this.observable = r22;
        this.mapLoadingErrorCallbackSet = new CopyOnWriteArraySet();
        CopyOnWriteArraySet<ExtendedCancelable> r23 = new CopyOnWriteArraySet();
        this.cancelableSet = r23;
        this._cancelableSet = r23;
        CopyOnWriteArraySet<ResubscribeExtendedCancelable> r24 = new CopyOnWriteArraySet();
        this.resubscribableSet = r24;
        this._resubscribableSet = r24;
    }

    public static /* synthetic */ void a(StyleImageMissing r12) {
        addOnStyleImageMissingListener$lambda$11(null, r12);
    }

    public static final /* synthetic */ CopyOnWriteArraySet access$getCancelableSet$p(NativeObserver r02) {
        return r02.cancelableSet;
    }

    public static final /* synthetic */ CopyOnWriteArraySet access$getMapLoadingErrorCallbackSet$p(NativeObserver r02) {
        return r02.mapLoadingErrorCallbackSet;
    }

    public static final /* synthetic */ NativeMapImpl access$getObservable$p(NativeObserver r02) {
        return r02.observable;
    }

    private static final void addOnCameraChangeListener$lambda$2(M4.a r12, CameraChanged r22) {
        kotlin.jvm.internal.l.g(r12, "$onCameraChangeListener");
        kotlin.jvm.internal.l.g(r22, "it");
        r22.getTimestamp().getTime();
        r22.getTimestamp().getTime();
        r12.a();
    }

    private static final void addOnMapIdleListener$lambda$4(M4.b r12, MapIdle r22) {
        kotlin.jvm.internal.l.g(r12, "$onMapIdleListener");
        kotlin.jvm.internal.l.g(r22, "it");
        r22.getTimestamp().getTime();
        r22.getTimestamp().getTime();
        r12.a();
    }

    private static final void addOnMapLoadErrorListener$lambda$5(M4.c r17, MapLoadingError r18) {
        kotlin.jvm.internal.l.g(r17, "$onMapLoadErrorListener");
        kotlin.jvm.internal.l.g(r18, "it");
        long r32 = r18.getTimestamp().getTime();
        Long r52 = Long.valueOf(r18.getTimestamp().getTime());
        EnumC1576a r6 = EnumC1576a.valueOf(r18.getType().name());
        String r7 = r18.getMessage();
        kotlin.jvm.internal.l.f(r7, "this.message");
        String r8 = r18.getSourceId();
        if (r18.getTileId() == null) goto L5;
        C1580e r9 = new C1580e(r2.getZ(), r2.getX(), r2.getY());
    L6:
        new C1530a(r32, r52, r6, r7, r8, r9);
        r17.a();
        return;
    L5:
        r9 = null;
        goto L6
    }

    private static final void addOnMapLoadedListener$lambda$3(M4.d r12, MapLoaded r22) {
        kotlin.jvm.internal.l.g(r12, "$onMapLoadedListener");
        kotlin.jvm.internal.l.g(r22, "it");
        r22.getTimeInterval().getBegin().getTime();
        r22.getTimeInterval().getEnd().getTime();
        r12.a();
    }

    private static final void addOnRenderFrameFinishedListener$lambda$14(M4.e r8, RenderFrameFinished r9) {
        kotlin.jvm.internal.l.g(r8, "$onRenderFrameFinishedListener");
        kotlin.jvm.internal.l.g(r9, "it");
        new C1531b(r9.getTimeInterval().getBegin().getTime(), Long.valueOf(r9.getTimeInterval().getEnd().getTime()), EnumC1577b.valueOf(r9.getRenderMode().name()), r9.getNeedsRepaint(), r9.getPlacementChanged());
        r8.a();
    }

    private static final void addOnRenderFrameStartedListener$lambda$13(M4.f r12, RenderFrameStarted r22) {
        kotlin.jvm.internal.l.g(r12, "$onRenderFrameStartedListener");
        kotlin.jvm.internal.l.g(r22, "it");
        r22.getTimestamp().getTime();
        r22.getTimestamp().getTime();
        r12.a();
    }

    private static final void addOnSourceAddedListener$lambda$9(M4.g r12, SourceAdded r22) {
        kotlin.jvm.internal.l.g(r12, "$onSourceAddedListener");
        kotlin.jvm.internal.l.g(r22, "it");
        r22.getTimestamp().getTime();
        r22.getTimestamp().getTime();
        kotlin.jvm.internal.l.f(r22.getSourceId(), "this.sourceId");
        r12.a();
    }

    private static final void addOnSourceDataLoadedListener$lambda$8(M4.h r17, SourceDataLoaded r18) {
        kotlin.jvm.internal.l.g(r17, "$onSourceDataLoadedListener");
        kotlin.jvm.internal.l.g(r18, "it");
        long r32 = r18.getTimeInterval().getBegin().getTime();
        Long r52 = Long.valueOf(r18.getTimeInterval().getEnd().getTime());
        String r6 = r18.getSourceId();
        kotlin.jvm.internal.l.f(r6, "this.sourceId");
        EnumC1578c r7 = EnumC1578c.valueOf(r18.getType().name());
        Boolean r8 = r18.getLoaded();
        if (r18.getTileId() == null) goto L5;
        C1580e r9 = new C1580e(r2.getZ(), r2.getX(), r2.getY());
    L6:
        new C1532c(r32, r52, r6, r7, r8, r9);
        r17.a();
        return;
    L5:
        r9 = null;
        goto L6
    }

    private static final void addOnSourceRemovedListener$lambda$10(M4.i r12, SourceRemoved r22) {
        kotlin.jvm.internal.l.g(r12, "$onSourceRemovedListener");
        kotlin.jvm.internal.l.g(r22, "it");
        r22.getTimestamp().getTime();
        r22.getTimestamp().getTime();
        kotlin.jvm.internal.l.f(r22.getSourceId(), "this.sourceId");
        r12.a();
    }

    private static final void addOnStyleDataLoadedListener$lambda$7(M4.j r52, StyleDataLoaded r6) {
        kotlin.jvm.internal.l.g(r52, "$onStyleDataLoadedListener");
        kotlin.jvm.internal.l.g(r6, "it");
        new C1533d(r6.getTimeInterval().getBegin().getTime(), Long.valueOf(r6.getTimeInterval().getEnd().getTime()), EnumC1579d.valueOf(r6.getType().name()));
        r52.a();
    }

    private static final void addOnStyleImageMissingListener$lambda$11(M4.k r12, StyleImageMissing r22) {
        kotlin.jvm.internal.l.g(r12, "$onStyleImageMissingListener");
        kotlin.jvm.internal.l.g(r22, "it");
        r22.getTimestamp().getTime();
        r22.getTimestamp().getTime();
        kotlin.jvm.internal.l.f(r22.getImageId(), "this.imageId");
        r12.a();
    }

    private static final void addOnStyleImageUnusedListener$lambda$12(M4.l r12, StyleImageRemoveUnused r22) {
        kotlin.jvm.internal.l.g(r12, "$onStyleImageUnusedListener");
        kotlin.jvm.internal.l.g(r22, "it");
        r22.getTimestamp().getTime();
        r22.getTimestamp().getTime();
        kotlin.jvm.internal.l.f(r22.getImageId(), "this.imageId");
        r12.a();
    }

    private static final void addOnStyleLoadedListener$lambda$6(M4.m r12, StyleLoaded r22) {
        kotlin.jvm.internal.l.g(r12, "$onStyleLoadedListener");
        kotlin.jvm.internal.l.g(r22, "it");
        r22.getTimeInterval().getBegin().getTime();
        r22.getTimeInterval().getEnd().getTime();
        r12.a();
    }

    public static /* synthetic */ void b(StyleLoaded r12) {
        addOnStyleLoadedListener$lambda$6(null, r12);
    }

    public static /* synthetic */ void c(StyleImageRemoveUnused r12) {
        addOnStyleImageUnusedListener$lambda$12(null, r12);
    }

    public static /* synthetic */ void d(SourceAdded r12) {
        addOnSourceAddedListener$lambda$9(null, r12);
    }

    public static /* synthetic */ void e(CameraChanged r12) {
        addOnCameraChangeListener$lambda$2(null, r12);
    }

    public static /* synthetic */ void f(SourceDataLoaded r12) {
        addOnSourceDataLoadedListener$lambda$8(null, r12);
    }

    public static /* synthetic */ void g(MapLoadingError r12) {
        addOnMapLoadErrorListener$lambda$5(null, r12);
    }

    public static /* synthetic */ void get_cancelableSet$maps_sdk_release$annotations() {
    }

    public static /* synthetic */ void get_resubscribableSet$maps_sdk_release$annotations() {
    }

    public static /* synthetic */ void h(RenderFrameStarted r12) {
        addOnRenderFrameStartedListener$lambda$13(null, r12);
    }

    public static /* synthetic */ void i(StyleDataLoaded r12) {
        addOnStyleDataLoadedListener$lambda$7(null, r12);
    }

    public static /* synthetic */ void j(RenderFrameFinished r12) {
        addOnRenderFrameFinishedListener$lambda$14(null, r12);
    }

    public static /* synthetic */ void k(MapLoaded r12) {
        addOnMapLoadedListener$lambda$3(null, r12);
    }

    public static /* synthetic */ void l(MapIdle r12) {
        addOnMapIdleListener$lambda$4(null, r12);
    }

    public static /* synthetic */ void m(SourceRemoved r12) {
        addOnSourceRemovedListener$lambda$10(null, r12);
    }

    public static /* synthetic */ Cancelable subscribeCameraChanged$default(NativeObserver r12, CameraChangedCallback r22, B5.a r32, M4.a r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeCameraChanged(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeCameraChangedCoalesced$default(NativeObserver r02, CameraChangedCoalescedCallback r12, B5.a r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L6;
        r22 = null;
    L6:
        return r02.subscribeCameraChangedCoalesced(r12, r22);
    }

    public static /* synthetic */ Cancelable subscribeGenericEvent$default(NativeObserver r02, String r12, GenericEventCallback r22, B5.a r32, int r42, Object r52) {
        if ((r42 & 4) == 0) goto L6;
        r32 = null;
    L6:
        return r02.subscribeGenericEvent(r12, r22, r32);
    }

    public static /* synthetic */ Cancelable subscribeMapIdle$default(NativeObserver r12, MapIdleCallback r22, B5.a r32, M4.b r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeMapIdle(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeMapLoaded$default(NativeObserver r12, MapLoadedCallback r22, B5.a r32, M4.d r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeMapLoaded(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeMapLoadingError$default(NativeObserver r12, MapLoadingErrorCallback r22, B5.a r32, M4.c r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeMapLoadingError(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeRenderFrameFinished$default(NativeObserver r12, RenderFrameFinishedCallback r22, B5.a r32, M4.e r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeRenderFrameFinished(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeRenderFrameStarted$default(NativeObserver r12, RenderFrameStartedCallback r22, B5.a r32, M4.f r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeRenderFrameStarted(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeResourceRequest$default(NativeObserver r02, ResourceRequestCallback r12, B5.a r22, int r32, Object r42) {
        if ((r32 & 2) == 0) goto L6;
        r22 = null;
    L6:
        return r02.subscribeResourceRequest(r12, r22);
    }

    public static /* synthetic */ Cancelable subscribeSourceAdded$default(NativeObserver r12, SourceAddedCallback r22, B5.a r32, M4.g r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeSourceAdded(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeSourceDataLoaded$default(NativeObserver r12, SourceDataLoadedCallback r22, B5.a r32, M4.h r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeSourceDataLoaded(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeSourceRemoved$default(NativeObserver r12, SourceRemovedCallback r22, B5.a r32, M4.i r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeSourceRemoved(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeStyleDataLoaded$default(NativeObserver r12, StyleDataLoadedCallback r22, B5.a r32, M4.j r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeStyleDataLoaded(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeStyleImageMissing$default(NativeObserver r12, StyleImageMissingCallback r22, B5.a r32, M4.k r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeStyleImageMissing(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeStyleImageRemoveUnused$default(NativeObserver r12, StyleImageRemoveUnusedCallback r22, B5.a r32, M4.l r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeStyleImageRemoveUnused(r22, r32, r42);
    }

    public static /* synthetic */ Cancelable subscribeStyleLoaded$default(NativeObserver r12, StyleLoadedCallback r22, B5.a r32, M4.m r42, int r52, Object r6) {
        if ((r52 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r52 & 4) == 0) goto L9;
        r42 = null;
    L9:
        return r12.subscribeStyleLoaded(r22, r32, r42);
    }

    private final void unsubscribeListener(Object r42, Set<? extends ExtendedCancelable> r52) {
        ArrayList r02 = new ArrayList();
        Iterator<T> r53 = r52.iterator();
    L4:
        if (r53.hasNext() == false) goto L8;
        Object r12 = r53.next();
        if (kotlin.jvm.internal.l.c(((ExtendedCancelable) r12).getListener(), r42) == false) goto L4;
        r02.add(r12);
        goto L4
    L8:
        Iterator r43 = r02.iterator();
    L10:
        if (r43.hasNext() == false) goto L12;
        ((ExtendedCancelable) r43.next()).cancel();
        goto L10
    }

    @InterfaceC1501a
    public final void addOnCameraChangeListener(M4.a r8) {
        kotlin.jvm.internal.l.g(r8, "onCameraChangeListener");
        subscribeCameraChanged$default(this, new com.mapbox.common.module.cronet.a(17), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnMapIdleListener(M4.b r8) {
        kotlin.jvm.internal.l.g(r8, "onMapIdleListener");
        subscribeMapIdle$default(this, new com.mapbox.common.module.cronet.a(10), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnMapLoadErrorListener(M4.c r8) {
        kotlin.jvm.internal.l.g(r8, "onMapLoadErrorListener");
        subscribeMapLoadingError$default(this, new l(), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnMapLoadedListener(M4.d r8) {
        kotlin.jvm.internal.l.g(r8, "onMapLoadedListener");
        subscribeMapLoaded$default(this, new com.mapbox.common.module.cronet.a(12), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnRenderFrameFinishedListener(M4.e r8) {
        kotlin.jvm.internal.l.g(r8, "onRenderFrameFinishedListener");
        subscribeRenderFrameFinished$default(this, new com.mapbox.common.module.cronet.a(14), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnRenderFrameStartedListener(M4.f r8) {
        kotlin.jvm.internal.l.g(r8, "onRenderFrameStartedListener");
        subscribeRenderFrameStarted$default(this, new com.mapbox.common.module.cronet.a(18), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnSourceAddedListener(M4.g r8) {
        kotlin.jvm.internal.l.g(r8, "onSourceAddedListener");
        subscribeSourceAdded$default(this, new com.mapbox.common.module.cronet.a(20), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnSourceDataLoadedListener(M4.h r8) {
        kotlin.jvm.internal.l.g(r8, "onSourceDataLoadedListener");
        subscribeSourceDataLoaded$default(this, new com.mapbox.common.module.cronet.a(21), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnSourceRemovedListener(M4.i r8) {
        kotlin.jvm.internal.l.g(r8, "onSourceRemovedListener");
        subscribeSourceRemoved$default(this, new com.mapbox.common.module.cronet.a(15), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnStyleDataLoadedListener(M4.j r8) {
        kotlin.jvm.internal.l.g(r8, "onStyleDataLoadedListener");
        subscribeStyleDataLoaded$default(this, new com.mapbox.common.module.cronet.a(16), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnStyleImageMissingListener(M4.k r8) {
        kotlin.jvm.internal.l.g(r8, "onStyleImageMissingListener");
        subscribeStyleImageMissing$default(this, new com.mapbox.common.module.cronet.a(11), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnStyleImageUnusedListener(M4.l r8) {
        kotlin.jvm.internal.l.g(r8, "onStyleImageUnusedListener");
        subscribeStyleImageRemoveUnused$default(this, new com.mapbox.common.module.cronet.a(13), null, r8, 2, null);
    }

    @InterfaceC1501a
    public final void addOnStyleLoadedListener(M4.m r8) {
        kotlin.jvm.internal.l.g(r8, "onStyleLoadedListener");
        subscribeStyleLoaded$default(this, new com.mapbox.common.module.cronet.a(19), null, r8, 2, null);
    }

    public final Set<? extends Cancelable> get_cancelableSet$maps_sdk_release() {
        return this._cancelableSet;
    }

    public final Set<? extends Cancelable> get_resubscribableSet$maps_sdk_release() {
        return this._resubscribableSet;
    }

    public final void onDestroy() {
        Iterator<T> r02 = this.cancelableSet.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((Cancelable) r02.next()).cancel();
        goto L4
    L6:
        Iterator<T> r03 = this.resubscribableSet.iterator();
    L8:
        if (r03.hasNext() == false) goto L10;
        ((Cancelable) r03.next()).cancel();
        goto L8
    }

    @InterfaceC1501a
    public final void removeOnCameraChangeListener(M4.a r22) {
        kotlin.jvm.internal.l.g(r22, "onCameraChangeListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnMapIdleListener(M4.b r22) {
        kotlin.jvm.internal.l.g(r22, "onMapIdleListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnMapLoadErrorListener(M4.c r22) {
        kotlin.jvm.internal.l.g(r22, "onMapLoadErrorListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnMapLoadedListener(M4.d r22) {
        kotlin.jvm.internal.l.g(r22, "onMapLoadedListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnRenderFrameFinishedListener(M4.e r22) {
        kotlin.jvm.internal.l.g(r22, "onRenderFrameFinishedListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnRenderFrameStartedListener(M4.f r22) {
        kotlin.jvm.internal.l.g(r22, "onRenderFrameStartedListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnSourceAddedListener(M4.g r22) {
        kotlin.jvm.internal.l.g(r22, "onSourceAddedListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnSourceDataLoadedListener(M4.h r22) {
        kotlin.jvm.internal.l.g(r22, "onSourceDataLoadedListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnSourceRemovedListener(M4.i r22) {
        kotlin.jvm.internal.l.g(r22, "onSourceRemovedListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnStyleDataLoadedListener(M4.j r22) {
        kotlin.jvm.internal.l.g(r22, "onStyleDataLoadedListener");
        unsubscribeListener(r22, this.resubscribableSet);
    }

    @InterfaceC1501a
    public final void removeOnStyleImageMissingListener(M4.k r22) {
        kotlin.jvm.internal.l.g(r22, "onStyleImageMissingListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnStyleImageUnusedListener(M4.l r22) {
        kotlin.jvm.internal.l.g(r22, "onStyleImageUnusedListener");
        unsubscribeListener(r22, this.cancelableSet);
    }

    @InterfaceC1501a
    public final void removeOnStyleLoadedListener(M4.m r22) {
        kotlin.jvm.internal.l.g(r22, "onStyleLoadedListener");
        unsubscribeListener(r22, this.resubscribableSet);
    }

    public final void resubscribeStyleLoadListeners() {
        Iterator<T> r02 = this.resubscribableSet.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((ResubscribeExtendedCancelable) r02.next()).resubscribe();
        goto L4
    }

    public final void sendMapLoadingError(MapLoadingError r32) {
        kotlin.jvm.internal.l.g(r32, "error");
        Iterator<T> r02 = this.mapLoadingErrorCallbackSet.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((MapLoadingErrorCallback) r02.next()).run(r32);
        goto L4
    }

    public final Cancelable subscribeCameraChanged(CameraChangedCallback r10, B5.a r11, M4.a r12) {
        kotlin.jvm.internal.l.g(r10, "cameraChangedCallback");
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r12, 4, null);
    }

    public final Cancelable subscribeCameraChangedCoalesced(CameraChangedCoalescedCallback r10, B5.a r11) {
        kotlin.jvm.internal.l.g(r10, "cameraChangedCoalescedCallback");
        Set r52 = null;
        Object r6 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r6, 12, null);
    }

    public final Cancelable subscribeGenericEvent(String r10, GenericEventCallback r11, B5.a r12) {
        kotlin.jvm.internal.l.g(r10, "eventName");
        kotlin.jvm.internal.l.g(r11, "genericEventCallback");
        Set r52 = null;
        Object r6 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10, r11), r12, r52, r6, 12, null);
    }

    public final Cancelable subscribeMapIdle(MapIdleCallback r10, B5.a r11, M4.b r12) {
        kotlin.jvm.internal.l.g(r10, "mapIdleCallback");
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r12, 4, null);
    }

    public final Cancelable subscribeMapLoaded(MapLoadedCallback r10, B5.a r11, M4.d r12) {
        kotlin.jvm.internal.l.g(r10, "mapLoadedCallback");
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r12, 4, null);
    }

    public final Cancelable subscribeMapLoadingError(MapLoadingErrorCallback r10, B5.a r11, M4.c r12) {
        kotlin.jvm.internal.l.g(r10, "mapLoadingErrorCallback");
        this.mapLoadingErrorCallbackSet.add(r10);
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), new AnonymousClass1(this, r10, r11), r52, r12, 4, null);
    }

    public final Cancelable subscribeRenderFrameFinished(RenderFrameFinishedCallback r10, B5.a r11, M4.e r12) {
        kotlin.jvm.internal.l.g(r10, "renderFrameFinishedCallback");
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r12, 4, null);
    }

    public final Cancelable subscribeRenderFrameStarted(RenderFrameStartedCallback r10, B5.a r11, M4.f r12) {
        kotlin.jvm.internal.l.g(r10, "renderFrameStartedCallback");
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r12, 4, null);
    }

    public final Cancelable subscribeResourceRequest(ResourceRequestCallback r10, B5.a r11) {
        kotlin.jvm.internal.l.g(r10, "resourceRequestCallback");
        Set r52 = null;
        Object r6 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r6, 12, null);
    }

    public final Cancelable subscribeSourceAdded(SourceAddedCallback r10, B5.a r11, M4.g r12) {
        kotlin.jvm.internal.l.g(r10, "sourceAddedCallback");
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r12, 4, null);
    }

    public final Cancelable subscribeSourceDataLoaded(SourceDataLoadedCallback r10, B5.a r11, M4.h r12) {
        kotlin.jvm.internal.l.g(r10, "sourceDataLoadedCallback");
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r12, 4, null);
    }

    public final Cancelable subscribeSourceRemoved(SourceRemovedCallback r10, B5.a r11, M4.i r12) {
        kotlin.jvm.internal.l.g(r10, "sourceRemovedCallback");
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r12, 4, null);
    }

    public final Cancelable subscribeStyleDataLoaded(StyleDataLoadedCallback r9, B5.a r10, M4.j r11) {
        kotlin.jvm.internal.l.g(r9, "styleDataLoadedCallback");
        NativeObserver$subscribeStyleDataLoaded$resubscriber$1 r32 = new NativeObserver$subscribeStyleDataLoaded$resubscriber$1(this, r9);
        return new ResubscribeExtendedCancelable(this, r32, (Cancelable) r32.invoke(), this.resubscribableSet, r10, r11);
    }

    public final Cancelable subscribeStyleImageMissing(StyleImageMissingCallback r10, B5.a r11, M4.k r12) {
        kotlin.jvm.internal.l.g(r10, "styleImageMissingCallback");
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r12, 4, null);
    }

    public final Cancelable subscribeStyleImageRemoveUnused(StyleImageRemoveUnusedCallback r10, B5.a r11, M4.l r12) {
        kotlin.jvm.internal.l.g(r10, "styleImageRemoveUnusedCallback");
        Set r52 = null;
        return new ExtendedCancelable(this, this.observable.subscribe(r10), r11, r52, r12, 4, null);
    }

    public final Cancelable subscribeStyleLoaded(StyleLoadedCallback r9, B5.a r10, M4.m r11) {
        kotlin.jvm.internal.l.g(r9, "styleLoadedCallback");
        NativeObserver$subscribeStyleLoaded$resubscriber$1 r32 = new NativeObserver$subscribeStyleLoaded$resubscriber$1(this, r9);
        return new ResubscribeExtendedCancelable(this, r32, (Cancelable) r32.invoke(), this.resubscribableSet, r10, r11);
    }
}
