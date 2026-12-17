package com.mapbox.maps;

import B3.C0091p;
import com.mapbox.bindgen.DataRef;
import com.mapbox.maps.MapPlayerOptions;
import com.mapbox.maps.MapRecorderOptions;
import java.nio.ByteBuffer;
import o5.C1514n;

/* loaded from: classes.dex */
public final class MapboxMapRecorder {
    private final MapRecorder mapRecorder;

    /* renamed from: com.mapbox.maps.MapboxMapRecorder$replay$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.m implements B5.a {
        public static final AnonymousClass2 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass2();
        }

        public AnonymousClass2() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m35invoke() {
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m35invoke();
            return C1514n.f14137a;
        }
    }

    public MapboxMapRecorder(MapRecorder r22) {
        kotlin.jvm.internal.l.g(r22, "mapRecorder");
        this.mapRecorder = r22;
    }

    public static /* synthetic */ void a(B5.a r02) {
        replay$lambda$4(r02);
    }

    public static /* synthetic */ void replay$default(MapboxMapRecorder r02, ByteBuffer r12, MapPlayerOptions r22, B5.a r32, int r42, Object r52) {
        if ((r42 & 2) == 0) goto L6;
        r22 = new MapPlayerOptions.Builder().build();
        kotlin.jvm.internal.l.f(r22, "mapPlayerOptions");
    L6:
        if ((r42 & 4) == 0) goto L8;
        r32 = AnonymousClass2.INSTANCE;
    L8:
        r02.replay(r12, r22, r32);
    }

    private static final void replay$lambda$4(B5.a r12) {
        kotlin.jvm.internal.l.g(r12, "$onEnded");
        r12.invoke();
    }

    public static /* synthetic */ void startRecording$default(MapboxMapRecorder r02, MapRecorderOptions r12, int r22, Object r32) {
        if ((r22 & 1) == 0) goto L5;
        r12 = new MapRecorderOptions.Builder().build();
        kotlin.jvm.internal.l.f(r12, "Builder().apply(block).build()");
    L5:
        r02.startRecording(r12);
    }

    public final String getPlaybackState() {
        String r02 = this.mapRecorder.getPlaybackState();
        kotlin.jvm.internal.l.f(r02, "mapRecorder.playbackState");
        return r02;
    }

    public final void replay(ByteBuffer r8) {
        kotlin.jvm.internal.l.g(r8, "recordedSequence");
        replay$default(this, r8, null, null, 6, null);
    }

    public final void startRecording() {
        startRecording$default(this, null, 1, null);
    }

    public final ByteBuffer stopRecording() {
        ByteBuffer r02 = this.mapRecorder.stopRecording().getBuffer();
        kotlin.jvm.internal.l.f(r02, "data.buffer");
        r02.rewind();
        return r02;
    }

    public final void togglePauseReplay() {
        this.mapRecorder.togglePauseReplay();
    }

    public final void replay(ByteBuffer r8, MapPlayerOptions r9) {
        kotlin.jvm.internal.l.g(r8, "recordedSequence");
        kotlin.jvm.internal.l.g(r9, "options");
        replay$default(this, r8, r9, null, 4, null);
    }

    public final void startRecording(MapRecorderOptions r22) {
        kotlin.jvm.internal.l.g(r22, "options");
        this.mapRecorder.startRecording(r22);
    }

    public final void replay(ByteBuffer r42, MapPlayerOptions r52, B5.a r6) {
        kotlin.jvm.internal.l.g(r42, "recordedSequence");
        kotlin.jvm.internal.l.g(r52, "options");
        kotlin.jvm.internal.l.g(r6, "onEnded");
        DataRef r02 = DataRef.allocateNative(r42.limit());
        ByteBuffer r12 = r02.getBuffer();
        r42.rewind();
        r12.put(r42).rewind();
        this.mapRecorder.replay(r02, r52, new C0091p(r6, 15));
    }
}
