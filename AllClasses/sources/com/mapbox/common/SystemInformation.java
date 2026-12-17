package com.mapbox.common;

import S0.r;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public class SystemInformation implements Serializable {
    private final String applicationBuildNumber;
    private final String applicationCachePath;
    private final String applicationDataPath;
    private final String applicationName;
    private final String applicationPackage;
    private final String applicationVersion;
    private final String architecture;
    private final String device;
    private final String deviceInfo;
    private final boolean isPhysicalDevice;
    private final Platform platform;
    private final String platformName;
    private final String platformVersion;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public SystemInformation(Platform r12, String r22, String r32, String r42, String r52, String r6, String r7, String r8, String r9, String r10, String r11, boolean r122, String r13) {
        this.platform = r12;
        this.platformName = r22;
        this.platformVersion = r32;
        this.applicationName = r42;
        this.applicationPackage = r52;
        this.applicationVersion = r6;
        this.applicationBuildNumber = r7;
        this.device = r8;
        this.architecture = r9;
        this.deviceInfo = r10;
        this.applicationDataPath = r11;
        this.isPhysicalDevice = r122;
        this.applicationCachePath = r13;
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L50:
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L50;
        SystemInformation r53 = (SystemInformation) r52;
        if (Objects.equals(this.platform, r53.platform) == true) goto L14;
        return false;
    L14:
        if (Objects.equals(this.platformName, r53.platformName) == true) goto L17;
        return false;
    L17:
        if (Objects.equals(this.platformVersion, r53.platformVersion) == true) goto L20;
        return false;
    L20:
        if (Objects.equals(this.applicationName, r53.applicationName) == true) goto L23;
        return false;
    L23:
        if (Objects.equals(this.applicationPackage, r53.applicationPackage) == true) goto L26;
        return false;
    L26:
        if (Objects.equals(this.applicationVersion, r53.applicationVersion) == true) goto L29;
        return false;
    L29:
        if (Objects.equals(this.applicationBuildNumber, r53.applicationBuildNumber) == true) goto L32;
        return false;
    L32:
        if (Objects.equals(this.device, r53.device) == true) goto L35;
        return false;
    L35:
        if (Objects.equals(this.architecture, r53.architecture) == true) goto L38;
        return false;
    L38:
        if (Objects.equals(this.deviceInfo, r53.deviceInfo) == true) goto L41;
        return false;
    L41:
        if (Objects.equals(this.applicationDataPath, r53.applicationDataPath) == true) goto L44;
        return false;
    L44:
        if (this.isPhysicalDevice == r53.isPhysicalDevice) goto L47;
        return false;
    L47:
        if (Objects.equals(this.applicationCachePath, r53.applicationCachePath) == true) goto L49;
        return false;
    L49:
        return true;
    }

    public String getApplicationBuildNumber() {
        return this.applicationBuildNumber;
    }

    public String getApplicationCachePath() {
        return this.applicationCachePath;
    }

    public String getApplicationDataPath() {
        return this.applicationDataPath;
    }

    public String getApplicationName() {
        return this.applicationName;
    }

    public String getApplicationPackage() {
        return this.applicationPackage;
    }

    public String getApplicationVersion() {
        return this.applicationVersion;
    }

    public String getArchitecture() {
        return this.architecture;
    }

    public String getDevice() {
        return this.device;
    }

    public String getDeviceInfo() {
        return this.deviceInfo;
    }

    public boolean getIsPhysicalDevice() {
        return this.isPhysicalDevice;
    }

    public Platform getPlatform() {
        return this.platform;
    }

    public String getPlatformName() {
        return this.platformName;
    }

    public String getPlatformVersion() {
        return this.platformVersion;
    }

    public native String getPrettyDeviceName();

    public int hashCode() {
        return Objects.hash(new Object[]{this.platform, this.platformName, this.platformVersion, this.applicationName, this.applicationPackage, this.applicationVersion, this.applicationBuildNumber, this.device, this.architecture, this.deviceInfo, this.applicationDataPath, Boolean.valueOf(this.isPhysicalDevice), this.applicationCachePath});
    }

    public native long runningTime();

    public String toString() {
        StringBuilder r02 = new StringBuilder("[platform: ");
        r02.append(RecordUtils.fieldToString(this.platform));
        r02.append(", platformName: ");
        r.z(this.platformName, r02, ", platformVersion: ");
        r.z(this.platformVersion, r02, ", applicationName: ");
        r.z(this.applicationName, r02, ", applicationPackage: ");
        r.z(this.applicationPackage, r02, ", applicationVersion: ");
        r.z(this.applicationVersion, r02, ", applicationBuildNumber: ");
        r.z(this.applicationBuildNumber, r02, ", device: ");
        r.z(this.device, r02, ", architecture: ");
        r.z(this.architecture, r02, ", deviceInfo: ");
        r.z(this.deviceInfo, r02, ", applicationDataPath: ");
        r.z(this.applicationDataPath, r02, ", isPhysicalDevice: ");
        r02.append(RecordUtils.fieldToString(Boolean.valueOf(this.isPhysicalDevice)));
        r02.append(", applicationCachePath: ");
        return r.s(this.applicationCachePath, r02, "]");
    }

    public native long totalMemory();
}
