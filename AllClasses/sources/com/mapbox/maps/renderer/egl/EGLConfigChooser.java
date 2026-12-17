package com.mapbox.maps.renderer.egl;

import A.AbstractC0028w;
import K5.m;
import S0.r;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.os.Build;
import com.mapbox.maps.MapboxConstants;
import com.mapbox.maps.MapboxLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import p5.AbstractC1544j;
import p5.C1553s;
import v0.c;

/* loaded from: classes.dex */
public final class EGLConfigChooser {
    public static final Companion Companion = null;
    private static int STENCIL_SIZE;
    private final String TAG;
    private int antialiasingSampleCount;
    private final boolean translucentSurface;

    public enum BufferFormat extends Enum<BufferFormat> {
        private static final /* synthetic */ BufferFormat[] $VALUES = null;
        public static final BufferFormat Format16Bit = null;
        public static final BufferFormat Format24Bit = null;
        public static final BufferFormat Format32BitAlpha = null;
        public static final BufferFormat Format32BitNoAlpha = null;
        public static final BufferFormat Unknown = null;
        private int value;

        private static final /* synthetic */ BufferFormat[] $values() {
            return new BufferFormat[]{Format32BitAlpha, Format32BitNoAlpha, Format24Bit, Format16Bit, Unknown};
        }

        static {
            Format32BitAlpha = new BufferFormat("Format32BitAlpha", 0, 0);
            Format32BitNoAlpha = new BufferFormat("Format32BitNoAlpha", 1, 1);
            Format24Bit = new BufferFormat("Format24Bit", 2, 2);
            Format16Bit = new BufferFormat("Format16Bit", 3, 3);
            Unknown = new BufferFormat("Unknown", 4, 4);
            $VALUES = $values();
        }

        BufferFormat(String r12, int r22, int r32) {
            this.value = r32;
        }

        public static BufferFormat valueOf(String r12) {
            return (BufferFormat) Enum.valueOf(BufferFormat.class, r12);
        }

        public static BufferFormat[] values() {
            return (BufferFormat[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }

        public final void setValue(int r12) {
            this.value = r12;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public static /* synthetic */ void getSTENCIL_SIZE$maps_sdk_release$annotations() {
        }

        public final int getSTENCIL_SIZE$maps_sdk_release() {
            return EGLConfigChooser.access$getSTENCIL_SIZE$cp();
        }

        public final boolean inEmulator$maps_sdk_release() {
            String r02 = Build.FINGERPRINT;
            l.f(r02, "FINGERPRINT");
            if (m.i0(r02, "generic", false) == false) goto L5;
        L22:
            return true;
        L5:
            if (m.i0(r02, "unknown", false) == true) goto L22;
            String r03 = Build.MODEL;
            l.f(r03, "MODEL");
            if (K5.f.l0(r03, "google_sdk", false) == true) goto L22;
            if (K5.f.l0(r03, "Emulator", false) == true) goto L22;
            if (K5.f.l0(r03, "Android SDK built for x86", false) == true) goto L22;
            String r04 = Build.BRAND;
            l.f(r04, "BRAND");
            if (m.i0(r04, "generic", false) == true) goto L22;
            String r05 = Build.DEVICE;
            l.f(r05, "DEVICE");
            if (m.i0(r05, "generic", false) == true) goto L22;
            if (l.c(Build.PRODUCT, "google_sdk") == true) goto L22;
            String r06 = Build.MANUFACTURER;
            l.f(r06, "MANUFACTURER");
            if (K5.f.l0(r06, "Genymotion", false) == true) goto L22;
            if (System.getProperty("ro.kernel.qemu") != null) goto L22;
            return false;
        }

        public final void setSTENCIL_SIZE$maps_sdk_release(int r12) {
            EGLConfigChooser.access$setSTENCIL_SIZE$cp(r12);
        }

        private Companion() {
        }
    }

    public enum DepthStencilFormat extends Enum<DepthStencilFormat> {
        private static final /* synthetic */ DepthStencilFormat[] $VALUES = null;
        public static final DepthStencilFormat Format16Depth8Stencil = null;
        public static final DepthStencilFormat Format24Depth8Stencil = null;
        private int value;

        private static final /* synthetic */ DepthStencilFormat[] $values() {
            return new DepthStencilFormat[]{Format24Depth8Stencil, Format16Depth8Stencil};
        }

        static {
            Format24Depth8Stencil = new DepthStencilFormat("Format24Depth8Stencil", 0, 0);
            Format16Depth8Stencil = new DepthStencilFormat("Format16Depth8Stencil", 1, 1);
            $VALUES = $values();
        }

        DepthStencilFormat(String r12, int r22, int r32) {
            this.value = r32;
        }

        public static DepthStencilFormat valueOf(String r12) {
            return (DepthStencilFormat) Enum.valueOf(DepthStencilFormat.class, r12);
        }

        public static DepthStencilFormat[] values() {
            return (DepthStencilFormat[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }

        public final void setValue(int r12) {
            this.value = r12;
        }
    }

    public static final class Config implements Comparable<Config> {
        private final BufferFormat bufferFormat;
        private final EGLConfig config;
        private final DepthStencilFormat depthStencilFormat;
        private final int index;
        private final boolean isCaveat;
        private final boolean isNotConformant;
        private final int samples;

        public Config(BufferFormat r22, DepthStencilFormat r32, boolean r42, boolean r52, int r6, EGLConfig r7, int r8) {
            l.g(r22, "bufferFormat");
            l.g(r32, "depthStencilFormat");
            l.g(r7, "config");
            this.bufferFormat = r22;
            this.depthStencilFormat = r32;
            this.isNotConformant = r42;
            this.isCaveat = r52;
            this.index = r6;
            this.config = r7;
            this.samples = r8;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Config r12) {
            return compareTo2(r12);
        }

        public final BufferFormat getBufferFormat() {
            return this.bufferFormat;
        }

        public final EGLConfig getConfig() {
            return this.config;
        }

        public final DepthStencilFormat getDepthStencilFormat() {
            return this.depthStencilFormat;
        }

        public final int getIndex() {
            return this.index;
        }

        public final int getSamples() {
            return this.samples;
        }

        public final boolean isCaveat() {
            return this.isCaveat;
        }

        public final boolean isNotConformant() {
            return this.isNotConformant;
        }

        /* renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(Config r32) {
            l.g(r32, "other");
            int r02 = Integer.compare(this.bufferFormat.getValue(), r32.bufferFormat.getValue());
            if (r02 == 0) goto L5;
            return r02;
        L5:
            int r03 = Integer.compare(this.depthStencilFormat.getValue(), r32.depthStencilFormat.getValue());
            if (r03 == 0) goto L8;
            return r03;
        L8:
            int r04 = Boolean.compare(this.isNotConformant, r32.isNotConformant);
            if (r04 == 0) goto L11;
            return r04;
        L11:
            int r05 = Boolean.compare(this.isCaveat, r32.isCaveat);
            if (r05 == 0) goto L14;
            return r05;
        L14:
            int r33 = Integer.compare(this.index, r32.index);
            if (r33 != 0) goto L19;
            return 0;
        L19:
            return r33;
        }
    }

    static {
        Companion = new Companion(null);
        STENCIL_SIZE = 8;
    }

    public EGLConfigChooser(boolean r22, int r32, String r42) {
        l.g(r42, "mapName");
        this.translucentSurface = r22;
        this.antialiasingSampleCount = r32;
        StringBuilder r23 = new StringBuilder("Mbgl-EGLConfigChooser");
        if (K5.f.t0(r42) == true) goto L5;
        String r33 = "\\".concat(r42);
    L6:
        r23.append(r33);
        this.TAG = r23.toString();
        return;
    L5:
        r33 = "";
        goto L6
    }

    public static final /* synthetic */ int access$getSTENCIL_SIZE$cp() {
        return STENCIL_SIZE;
    }

    public static final /* synthetic */ void access$setSTENCIL_SIZE$cp(int r02) {
        STENCIL_SIZE = r02;
    }

    private final EGLConfig chooseBestMatchConfig(EGLDisplay r21, List<? extends EGLConfig> r22) {
        EGLDisplay r12 = r21;
        ArrayList r23 = new ArrayList();
        Iterator<? extends EGLConfig> r32 = r22.iterator();
        int r52 = 0;
    L4:
        if (r32.hasNext() == false) goto L127;
        EGLConfig r15 = r32.next();
        r52 = r52 + 1;
        Integer r6 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12327);
        if (r6 == null) goto L124;
        int r62 = r6.intValue();
        Integer r9 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12354);
        if (r9 == null) goto L122;
        int r92 = r9.intValue();
        Integer r10 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12320);
        if (r10 == null) goto L120;
        int r102 = r10.intValue();
        Integer r11 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12324);
        if (r11 == null) goto L118;
        int r112 = r11.intValue();
        Integer r122 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12323);
        if (r122 == null) goto L116;
        int r123 = r122.intValue();
        Integer r13 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12322);
        if (r13 == null) goto L114;
        int r132 = r13.intValue();
        Integer r14 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12321);
        if (r14 == null) goto L112;
        int r142 = r14.intValue();
        Integer r42 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12325);
        if (r42 == null) goto L110;
        int r43 = r42.intValue();
        Integer r8 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12326);
        if (r8 == null) goto L108;
        int r82 = r8.intValue();
        Integer r7 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12338);
        if (r7 == null) goto L106;
        int r72 = r7.intValue();
        Iterator<? extends EGLConfig> r17 = r32;
        Integer r33 = chooseBestMatchConfig$getConfigAttr(r12, r15, this, 12337);
        if (r33 == null) goto L104;
        int r34 = r33.intValue();
        ArrayList r18 = r23;
        if (r43 == 24) goto L32;
        if (r43 == 16) goto L32;
        boolean r16 = false;
    L34:
        if (r82 != 8) goto L36;
        boolean r19 = true;
    L37:
        boolean r162 = r16 & r19;
        if (getAntialiasingEnabled() == true) goto L40;
        if (r72 != 0) goto L50;
        boolean r110 = true;
    L51:
        boolean r111 = r162 & r110;
        if (r34 == 0) goto L45;
    L46:
        boolean r73 = false;
    L54:
        if ((r111 & r73) == false) goto L102;
        if (r102 != 16) goto L65;
        if (r112 != 5) goto L65;
        if (r123 != 6) goto L65;
        if (r132 != 5) goto L65;
        if (r142 != 0) goto L65;
        BufferFormat r113 = BufferFormat.Format16Bit;
    L63:
        BufferFormat r103 = r113;
        if (r103 == BufferFormat.Unknown) goto L102;
        if (r43 == 16) goto L89;
    L92:
        DepthStencilFormat r114 = DepthStencilFormat.Format24Depth8Stencil;
    L91:
        DepthStencilFormat r115 = r114;
        if ((r92 & 4) == 4) goto L96;
        boolean r124 = true;
    L98:
        if (r62 == 12344) goto L100;
        boolean r133 = true;
    L101:
        r23 = r18;
        r23.add(new Config(r103, r115, r124, r133, r52, r15, r34));
    L103:
        r12 = r21;
        r32 = r17;
        goto L4
    L100:
        r133 = false;
        goto L101
    L96:
        r124 = false;
        goto L98
    L89:
        if (r82 != 8) goto L92;
        r114 = DepthStencilFormat.Format16Depth8Stencil;
    L65:
        if (r102 != 32) goto L71;
        if (r112 != 8) goto L71;
        if (r123 != 8) goto L71;
        if (r132 != 8) goto L71;
        if (r142 != 0) goto L71;
        r113 = BufferFormat.Format32BitNoAlpha;
    L71:
        if (r102 != 32) goto L78;
        if (r112 != 8) goto L78;
        if (r123 != 8) goto L78;
        if (r132 != 8) goto L78;
        if (r142 != 8) goto L78;
        r113 = BufferFormat.Format32BitAlpha;
    L78:
        if (r102 != 24) goto L84;
        if (r112 != 8) goto L84;
        if (r123 != 8) goto L84;
        if (r132 != 8) goto L84;
        if (r142 != 0) goto L84;
        r113 = BufferFormat.Format24Bit;
    L84:
        r113 = BufferFormat.Unknown;
    L102:
        r23 = r18;
    L45:
        r73 = true;
        goto L54
    L50:
        r110 = false;
        goto L51
    L40:
        if (r72 < 1) goto L42;
        boolean r116 = true;
    L43:
        r111 = r162 & r116;
        if (r34 < this.antialiasingSampleCount) goto L46;
    L42:
        r116 = false;
        goto L43
    L36:
        r19 = false;
    L32:
        r16 = true;
        goto L34
    L104:
        return null;
    L106:
        return null;
    L108:
        return null;
    L110:
        return null;
    L112:
        return null;
    L114:
        return null;
    L116:
        return null;
    L118:
        return null;
    L120:
        return null;
    L122:
        return null;
    L124:
        return null;
    L127:
        if (r23.size() != 0) goto L131;
        MapboxLogger.logE(this.TAG, "No matching configurations after filtering");
        return null;
    L131:
        if (r23.size() <= 1) goto L133;
        Collections.sort(r23);
    L133:
        Object r117 = r23.get(0);
        l.f(r117, "matches[0]");
        Config r118 = (Config) r117;
        if (r118.isCaveat() == false) goto L137;
        MapboxLogger.logW(this.TAG, "Chosen config has a caveat.");
    L137:
        if (r118.isNotConformant() == false) goto L140;
        MapboxLogger.logW(this.TAG, "Chosen config is not conformant.");
    L140:
        if (getAntialiasingEnabled() == false) goto L145;
        if (r118.getSamples() == this.antialiasingSampleCount) goto L145;
        MapboxLogger.logW(this.TAG, "MSAA x" + this.antialiasingSampleCount + " requested, but closest supported x" + r118.getSamples() + " applied");
    L145:
        return r118.getConfig();
    }

    private static final Integer chooseBestMatchConfig$getConfigAttr(EGLDisplay r42, EGLConfig r52, EGLConfigChooser r6, int r7) {
        int[] r22 = new int[1];
        if (EGL14.eglGetConfigAttrib(r42, r52, r7, r22, 0) == true) goto L7;
        MapboxLogger.logE(r6.TAG, String.format(MapboxConstants.getMAPBOX_LOCALE(), "eglGetConfigAttrib(%d) returned error %d", Arrays.copyOf(new Object[]{Integer.valueOf(r7), Integer.valueOf(EGL14.eglGetError())}, 2)));
        return null;
    L7:
        return Integer.valueOf(r22[0]);
    }

    private final boolean getAntialiasingEnabled() {
        if (this.antialiasingSampleCount > 1) goto L7;
        return false;
    L7:
        return true;
    }

    private final int[] getConfigAttributes() {
        boolean r12 = Companion.inEmulator$maps_sdk_release();
        MapboxLogger.logI(this.TAG, "In emulator: " + r12);
        if (this.translucentSurface == false) goto L5;
        int r17 = 8;
    L6:
        int[] r22 = {12327, 12344, 12339, 4, 12320, 16, 12324, 5, 12323, 6, 12322, 5, 12321, r17, 12325, 16, 12326, STENCIL_SIZE, 12352, 4};
        if (getAntialiasingEnabled() == false) goto L9;
        int[] r42 = {12338, 1, 12337, this.antialiasingSampleCount};
    L10:
        int[] r23 = AbstractC1544j.i0(r22, r42);
        if (r12 == false) goto L13;
        int[] r13 = {12354, 4, 12351, 12430};
    L14:
        int[] r14 = AbstractC1544j.i0(r23, r13);
        int r24 = r14.length;
        int[] r15 = Arrays.copyOf(r14, r24 + 1);
        r15[r24] = 12344;
        return r15;
    L13:
        r13 = new int[0];
        goto L14
    L9:
        r42 = new int[0];
        goto L10
    L5:
        r17 = 0;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List, java.util.List<android.opengl.EGLConfig>] */
    /* JADX WARN: Type inference failed for: r4v2 */
    private final List<EGLConfig> getConfigs(EGLDisplay r19) {
        int[] r10 = new int[1];
        int r11 = 100;
        EGLConfig[] r12 = new EGLConfig[100];
        int r13 = this.antialiasingSampleCount;
        int r14 = 0;
        boolean r15 = false;
    L3:
        C1553s r16 = C1553s.f14914a;
        if (r15 == true) goto L17;
        if (EGL14.eglChooseConfig(r19, getConfigAttributes(), 0, r12, 0, r11, r10, 0) == false) goto L13;
        if (r10[0] < 1) goto L13;
        r15 = true;
    L11:
        r11 = 100;
    L13:
        if (this.antialiasingSampleCount <= 1) goto L15;
        MapboxLogger.logW(this.TAG, "Reducing sample count in 2 times for MSAA as EGL_SAMPLES=" + this.antialiasingSampleCount + " is not supported");
        this.antialiasingSampleCount = this.antialiasingSampleCount / 2;
        goto L11
    L15:
        MapboxLogger.logE(this.TAG, "No suitable EGL configs were found, eglChooseConfig returned error " + EGL14.eglGetError() + '.');
        return r16;
    L17:
        int r22 = this.antialiasingSampleCount;
        if (r13 == r22) goto L24;
        String r32 = this.TAG;
        if (r22 != 1) goto L22;
        String r23 = "Found EGL configs only with MSAA disabled.";
    L23:
        MapboxLogger.logW(r32, r23);
        goto L24
    L22:
        r23 = r.t(new StringBuilder("Found EGL configs with MSAA enabled, EGL_SAMPLES="), this.antialiasingSampleCount, '.');
    L24:
        int r24 = r10[0];
        Collection r162 = r16;
        if (r24 < 0) goto L49;
        if (r24 != 0) goto L29;
    L27:
        ?? r42 = r162;
    L39:
        Iterator r17 = r42.iterator();
    L41:
        if (r17.hasNext() == false) goto L47;
        if (r17.next() != null) goto L41;
        throw new IllegalArgumentException("null element found in " + r42 + '.');
    L47:
        return r42;
    L29:
        if (r24 < 100) goto L31;
        r162 = AbstractC1544j.k0(r12);
        goto L27
    L31:
        if (r24 != 1) goto L33;
        r162 = c.W(r12[0]);
        goto L27
    L33:
        r42 = new ArrayList(r24);
        int r52 = 0;
    L34:
        if (r14 >= 100) goto L39;
        r42.add(r12[r14]);
        r52 = r52 + 1;
        if (r52 == r24) goto L39;
        r14 = r14 + 1;
        goto L34
    L49:
        throw new IllegalArgumentException(AbstractC0028w.o("Requested element count ", r24, " is less than zero.").toString());
    }

    private static /* synthetic */ void getTAG$annotations() {
    }

    public final EGLConfig chooseConfig(EGLDisplay r32) {
        l.g(r32, "display");
        EGLConfig r33 = chooseBestMatchConfig(r32, getConfigs(r32));
        if (r33 != null) goto L5;
        MapboxLogger.logE(this.TAG, "No EGL config found, see log above for concrete error.");
    L5:
        return r33;
    }
}
