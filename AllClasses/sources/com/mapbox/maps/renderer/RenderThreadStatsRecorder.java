package com.mapbox.maps.renderer;

import android.os.SystemClock;
import com.mapbox.maps.renderer.RenderThreadStats;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.l;
import p5.AbstractC1544j;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class RenderThreadStatsRecorder {
    private final List<Double> frameTimeList;
    private long startTime;
    private long totalDroppedFrames;

    public RenderThreadStatsRecorder() {
        this.frameTimeList = new ArrayList();
    }

    private final Double percentileOfSortedList(List<Double> r32, double r42) {
        return (Double) AbstractC1545k.w0(((int) Math.ceil((r42 / 100.0d) * r32.size())) - 1, r32);
    }

    public final void addFrameStats$maps_sdk_release(double r52, int r7) {
        this.totalDroppedFrames += r7;
        this.frameTimeList.add(Double.valueOf(r52));
    }

    public final RenderThreadStats end() {
        if (isRecording() == false) goto L14;
        List<Double> r02 = AbstractC1545k.J0(this.frameTimeList);
        List<Double> r12 = this.frameTimeList;
        l.g(r12, "<this>");
        if (r12.size() > 1) goto L7;
        List<Double> r13 = AbstractC1545k.J0(r12);
    L11:
        RenderThreadStats r03 = new RenderThreadStats.Builder().setTotalTime(SystemClock.elapsedRealtime() - this.startTime).setTotalFrames(this.frameTimeList.size() + this.totalDroppedFrames).setTotalDroppedFrames(this.totalDroppedFrames).setFrameTimeList(r02).setPercentile50(percentileOfSortedList(r13, 50.0d)).setPercentile90(percentileOfSortedList(r13, 90.0d)).setPercentile95(percentileOfSortedList(r13, 95.0d)).setPercentile99(percentileOfSortedList(r13, 99.0d)).build();
        this.startTime = 0;
        this.totalDroppedFrames = 0;
        this.frameTimeList.clear();
        return r03;
    L7:
        Object[] r14 = r12.toArray(new Comparable[0]);
        Comparable[] r32 = (Comparable[]) r14;
        l.g(r32, "<this>");
        if (r32.length <= 1) goto L10;
        Arrays.sort(r32);
    L10:
        r13 = AbstractC1544j.U(r14);
        goto L11
    L14:
        throw new RuntimeException("RendererStatRecorder: start() was not called!");
    }

    public final boolean isRecording() {
        if (this.startTime == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void start() {
        if (isRecording() == true) goto L7;
        this.startTime = SystemClock.elapsedRealtime();
        return;
    L7:
        throw new RuntimeException("RendererStatRecorder: end() was not called after previous start()!");
    }
}
