package org.chromium.net;

import android.content.Context;
import android.util.Log;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.ConnectionMigrationOptions;
import org.chromium.net.DnsOptions;
import org.chromium.net.QuicOptions;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlRequest;

/* loaded from: classes.dex */
public abstract class CronetEngine {
    public static final int ACTIVE_REQUEST_COUNT_UNKNOWN = -1;
    public static final int CONNECTION_METRIC_UNKNOWN = -1;
    public static final int EFFECTIVE_CONNECTION_TYPE_2G = 3;
    public static final int EFFECTIVE_CONNECTION_TYPE_3G = 4;
    public static final int EFFECTIVE_CONNECTION_TYPE_4G = 5;
    public static final int EFFECTIVE_CONNECTION_TYPE_OFFLINE = 1;
    public static final int EFFECTIVE_CONNECTION_TYPE_SLOW_2G = 2;
    public static final int EFFECTIVE_CONNECTION_TYPE_UNKNOWN = 0;
    private static final String TAG = "CronetEngine";
    public static final long UNBIND_NETWORK_HANDLE = -1;

    public static class Builder {
        public static final int HTTP_CACHE_DISABLED = 0;
        public static final int HTTP_CACHE_DISK = 3;
        public static final int HTTP_CACHE_DISK_NO_HTTP = 2;
        public static final int HTTP_CACHE_IN_MEMORY = 1;
        private static final String TAG = "CronetEngine.Builder";
        protected final ICronetEngineBuilder mBuilderDelegate;

        public static abstract class LibraryLoader {
            public LibraryLoader() {
            }

            public abstract void loadLibrary(String r12);
        }

        public Builder(Context r12) {
            this(createBuilderDelegate(r12));
        }

        public static int compareVersions(String r42, String r52) {
            if (r42 == null) goto L21;
            if (r52 == null) goto L21;
            String[] r43 = r42.split("\\.");
            String[] r53 = r52.split("\\.");
            int r02 = 0;
        L6:
            if (r02 >= r43.length) goto L19;
            if (r02 >= r53.length) goto L19;
            int r12 = Integer.parseInt(r43[r02]);     // Catch: NumberFormatException -> L13
            int r22 = Integer.parseInt(r53[r02]);     // Catch: NumberFormatException -> L13
            if (r12 != r22) goto L11;
            r02 = r02 + 1;
            goto L6
        L11:
            return Integer.signum(r12 - r22);
        L13:
            e = move-exception;
            throw new IllegalArgumentException("Unable to convert version segments into integers: " + r43[r02] + " & " + r53[r02], e);
        L19:
            return Integer.signum(r43.length - r53.length);
        L21:
            throw new IllegalArgumentException("The input values cannot be null");
        }

        private static ICronetEngineBuilder createBuilderDelegate(Context r42) {
            CronetProvider r43 = getEnabledCronetProviders(r42, new ArrayList(CronetProvider.getAllProviders(r42))).get(0);
            if (Log.isLoggable(TAG, 3) == false) goto L6;
            Log.d(TAG, String.format("Using '%s' provider for creating CronetEngine.Builder.", new Object[]{r43}));
        L6:
            return r43.createBuilder().mBuilderDelegate;
        }

        public static List<CronetProvider> getEnabledCronetProviders(Context r12, List<CronetProvider> r22) {
            if (r22.isEmpty() == true) goto L17;
            Iterator<CronetProvider> r13 = r22.iterator();
        L6:
            if (r13.hasNext() == false) goto L11;
            if (r13.next().isEnabled() == true) goto L6;
            r13.remove();
            goto L6
        L11:
            if (r22.isEmpty() == true) goto L15;
            Collections.sort(r22, new a());
            return r22;
        L15:
            throw new RuntimeException("All available Cronet providers are disabled. A provider should be enabled before it can be used.");
        L17:
            throw new RuntimeException("Unable to find any Cronet provider. Have you included all necessary jars?");
        }

        private int getImplementationApiLevel() {
            return ((Integer) this.mBuilderDelegate.getClass().getClassLoader().loadClass("org.chromium.net.impl.ImplVersion").getMethod("getApiLevel", new Class[0]).invoke(null, new Object[0])).intValue();
        L4:
            return -1;
        }

        private int getMaximumApiLevel() {
            return ApiVersion.getMaximumAvailableApiLevel();
        }

        public Builder addPublicKeyPins(String r22, Set<byte[]> r32, boolean r42, Date r52) {
            this.mBuilderDelegate.addPublicKeyPins(r22, r32, r42, r52);
            return this;
        }

        public Builder addQuicHint(String r22, int r32, int r42) {
            this.mBuilderDelegate.addQuicHint(r22, r32, r42);
            return this;
        }

        public CronetEngine build() {
            int r02 = getImplementationApiLevel();
            if (r02 == (-1)) goto L8;
            if (r02 >= getMaximumApiLevel()) goto L8;
            Log.w(TAG, "The implementation version is lower than the API version. Calls to methods added in API " + (r02 + 1) + " and newer will likely have no effect.");
        L8:
            return this.mBuilderDelegate.build();
        }

        public Builder enableBrotli(boolean r22) {
            this.mBuilderDelegate.enableBrotli(r22);
            return this;
        }

        public Builder enableHttp2(boolean r22) {
            this.mBuilderDelegate.enableHttp2(r22);
            return this;
        }

        public Builder enableHttpCache(int r22, long r32) {
            this.mBuilderDelegate.enableHttpCache(r22, r32);
            return this;
        }

        public Builder enableNetworkQualityEstimator(boolean r22) {
            this.mBuilderDelegate.enableNetworkQualityEstimator(r22);
            return this;
        }

        public Builder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean r22) {
            this.mBuilderDelegate.enablePublicKeyPinningBypassForLocalTrustAnchors(r22);
            return this;
        }

        public Builder enableQuic(boolean r22) {
            this.mBuilderDelegate.enableQuic(r22);
            return this;
        }

        @Deprecated
        public Builder enableSdch(boolean r12) {
            return this;
        }

        public String getDefaultUserAgent() {
            return this.mBuilderDelegate.getDefaultUserAgent();
        }

        public Builder setConnectionMigrationOptions(ConnectionMigrationOptions r22) {
            this.mBuilderDelegate.setConnectionMigrationOptions(r22);
            return this;
        }

        public Builder setDnsOptions(DnsOptions r22) {
            this.mBuilderDelegate.setDnsOptions(r22);
            return this;
        }

        public Builder setLibraryLoader(LibraryLoader r22) {
            this.mBuilderDelegate.setLibraryLoader(r22);
            return this;
        }

        public Builder setQuicOptions(QuicOptions r22) {
            this.mBuilderDelegate.setQuicOptions(r22);
            return this;
        }

        public Builder setStoragePath(String r22) {
            this.mBuilderDelegate.setStoragePath(r22);
            return this;
        }

        public Builder setThreadPriority(int r22) {
            this.mBuilderDelegate.setThreadPriority(r22);
            return this;
        }

        public Builder setUserAgent(String r22) {
            this.mBuilderDelegate.setUserAgent(r22);
            return this;
        }

        public Builder(ICronetEngineBuilder r22) {
            if ((r22 instanceof c) == false) goto L5;
            this.mBuilderDelegate = r22;
            return;
        L5:
            this.mBuilderDelegate = new c(r22);
        }

        public Builder setConnectionMigrationOptions(ConnectionMigrationOptions.Builder r12) {
            return setConnectionMigrationOptions(r12.build());
        }

        public Builder setDnsOptions(DnsOptions.Builder r12) {
            return setDnsOptions(r12.build());
        }

        public Builder setQuicOptions(QuicOptions.Builder r12) {
            return setQuicOptions(r12.build());
        }
    }

    public CronetEngine() {
    }

    public void addRequestFinishedListener(RequestFinishedInfo.Listener r12) {
    }

    public void addRttListener(NetworkQualityRttListener r12) {
    }

    public void addThroughputListener(NetworkQualityThroughputListener r12) {
    }

    public void bindToNetwork(long r12) {
    }

    public void configureNetworkQualityEstimatorForTesting(boolean r12, boolean r22, boolean r32) {
    }

    public abstract URLStreamHandlerFactory createURLStreamHandlerFactory();

    public int getActiveRequestCount() {
        return -1;
    }

    public int getDownstreamThroughputKbps() {
        return -1;
    }

    public int getEffectiveConnectionType() {
        return 0;
    }

    public abstract byte[] getGlobalMetricsDeltas();

    public int getHttpRttMs() {
        return -1;
    }

    public int getTransportRttMs() {
        return -1;
    }

    public abstract String getVersionString();

    public BidirectionalStream.Builder newBidirectionalStreamBuilder(String r12, BidirectionalStream.Callback r22, Executor r32) {
        throw new UnsupportedOperationException("Not implemented.");
    }

    public abstract UrlRequest.Builder newUrlRequestBuilder(String r12, UrlRequest.Callback r22, Executor r32);

    public abstract URLConnection openConnection(URL r12);

    public void removeRequestFinishedListener(RequestFinishedInfo.Listener r12) {
    }

    public void removeRttListener(NetworkQualityRttListener r12) {
    }

    public void removeThroughputListener(NetworkQualityThroughputListener r12) {
    }

    public abstract void shutdown();

    public void startNetLogToDisk(String r12, boolean r22, int r32) {
    }

    public abstract void startNetLogToFile(String r12, boolean r22);

    public abstract void stopNetLog();
}
