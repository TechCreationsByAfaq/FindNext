package okhttp3.internal.io;

/* loaded from: classes.dex */
public interface FileSystem {

    public static final class Companion {

        public static final class SystemFileSystem implements FileSystem {
            public SystemFileSystem() {
            }

            public final String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        static {
            new Companion();
        }

        private Companion() {
        }
    }
}
