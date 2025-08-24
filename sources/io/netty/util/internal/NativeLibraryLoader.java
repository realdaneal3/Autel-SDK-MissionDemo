package io.netty.util.internal;

import com.autel.base.proguard.p0;
import io.netty.channel.internal.ChannelUtils;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.PosixFilePermission;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Set;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/NativeLibraryLoader.class */
public final class NativeLibraryLoader {
    private static final InternalLogger logger;
    private static final String NATIVE_RESOURCE_HOME = "META-INF/native/";
    private static final File WORKDIR;
    private static final boolean DELETE_NATIVE_LIB_AFTER_LOADING;
    private static final boolean TRY_TO_PATCH_SHADED_ID;
    private static final byte[] UNIQUE_ID_BYTES;
    public static final /* synthetic */ boolean $assertionsDisabled = !NativeLibraryLoader.class.desiredAssertionStatus();

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/NativeLibraryLoader$NoexecVolumeDetector.class */
    public static final class NoexecVolumeDetector {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean canExecuteExecutable(File file) throws IOException {
            if (PlatformDependent.javaVersion() < 7 || file.canExecute()) {
                return true;
            }
            Set<PosixFilePermission> posixFilePermissions = Files.getPosixFilePermissions(file.toPath(), new LinkOption[0]);
            EnumSet enumSetOf = EnumSet.of(PosixFilePermission.OWNER_EXECUTE, PosixFilePermission.GROUP_EXECUTE, PosixFilePermission.OTHERS_EXECUTE);
            if (posixFilePermissions.containsAll(enumSetOf)) {
                return false;
            }
            EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) posixFilePermissions);
            enumSetCopyOf.addAll(enumSetOf);
            Files.setPosixFilePermissions(file.toPath(), enumSetCopyOf);
            return file.canExecute();
        }

        private NoexecVolumeDetector() {
        }
    }

    public static void loadFirstAvailable(ClassLoader classLoader, String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            try {
                load(str, classLoader);
                return;
            } catch (Throwable th) {
                arrayList.add(th);
                logger.debug("Unable to load the library '{}', trying next name...", str, th);
            }
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(p0.a("Failed to load any of the given libraries: ").append(Arrays.toString(strArr)).toString());
        ThrowableUtil.addSuppressedAndClear(illegalArgumentException, arrayList);
        throw illegalArgumentException;
    }

    private static String calculatePackagePrefix() {
        String name = NativeLibraryLoader.class.getName();
        String strReplace = "io!netty!util!internal!NativeLibraryLoader".replace('!', '.');
        if (name.endsWith(strReplace)) {
            return name.substring(0, name.length() - strReplace.length());
        }
        throw new UnsatisfiedLinkError(String.format("Could not find prefix added to %s to get %s. When shading, only adding a package prefix is supported", strReplace, name));
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void load(java.lang.String r9, java.lang.ClassLoader r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 671
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.NativeLibraryLoader.load(java.lang.String, java.lang.ClassLoader):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0053, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void patchShadedLibraryId(byte[] r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.NativeLibraryLoader.patchShadedLibraryId(byte[], java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void loadLibrary(ClassLoader classLoader, String str, boolean z) {
        InternalLogger internalLogger;
        String str2;
        try {
            try {
                try {
                    loadLibraryByHelper(tryToLoadClass(classLoader, NativeLibraryUtil.class), str, z);
                    logger.debug("Successfully loaded the library {}", str);
                } catch (UnsatisfiedLinkError e) {
                    e = e;
                    internalLogger = logger;
                    str2 = "Unable to load the library '{}', trying other loading mechanism.";
                    internalLogger.debug(str2, str, e);
                    NativeLibraryUtil.loadLibrary(str, z);
                    logger.debug("Successfully loaded the library {}", str);
                }
            } catch (Exception e2) {
                e = e2;
                internalLogger = logger;
                str2 = "Unable to load the library '{}', trying other loading mechanism.";
                internalLogger.debug(str2, str, e);
                NativeLibraryUtil.loadLibrary(str, z);
                logger.debug("Successfully loaded the library {}", str);
            }
        } catch (UnsatisfiedLinkError e3) {
            ThrowableUtil.addSuppressed((Throwable) e3, (Throwable) classLoader);
            throw e3;
        }
    }

    private static void loadLibraryByHelper(final Class<?> cls, final String str, final boolean z) {
        Object objDoPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.NativeLibraryLoader.1
            @Override // java.security.PrivilegedAction
            public Object run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                Object objInvoke;
                try {
                    Class cls2 = cls;
                    Class<?>[] clsArr = new Class[2];
                    clsArr[0] = String.class;
                    clsArr[1] = Boolean.TYPE;
                    Method method = cls2.getMethod("loadLibrary", clsArr);
                    method.setAccessible(true);
                    Object[] objArr = new Object[2];
                    objArr[0] = str;
                    objArr[1] = Boolean.valueOf(z);
                    objInvoke = method.invoke(null, objArr);
                    return objInvoke;
                } catch (Exception unused) {
                    return objInvoke;
                }
            }
        });
        if (objDoPrivileged instanceof Throwable) {
            Throwable th = (Throwable) objDoPrivileged;
            if (!$assertionsDisabled && (th instanceof UnsatisfiedLinkError)) {
                throw new AssertionError(th + " should be a wrapper throwable");
            }
            Throwable cause = th.getCause();
            if (cause instanceof UnsatisfiedLinkError) {
                throw ((UnsatisfiedLinkError) cause);
            }
            UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError(th.getMessage());
            unsatisfiedLinkError.initCause(th);
            throw unsatisfiedLinkError;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Class, java.lang.Class<?>] */
    private static Class<?> tryToLoadClass(final ClassLoader classLoader, final Class<?> cls) throws ClassNotFoundException, IOException {
        try {
            return Class.forName(cls.getName(), false, classLoader);
        } catch (ClassNotFoundException e) {
            ?? r0 = classLoader;
            if (r0 == 0) {
                throw e;
            }
            try {
                final byte[] bArrClassToByteArray = classToByteArray(cls);
                r0 = (Class) AccessController.doPrivileged(new PrivilegedAction<Class<?>>() { // from class: io.netty.util.internal.NativeLibraryLoader.2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // java.security.PrivilegedAction
                    public Class<?> run() throws NoSuchMethodException, SecurityException {
                        try {
                            Class[] clsArr = new Class[4];
                            clsArr[0] = String.class;
                            clsArr[1] = byte[].class;
                            Class cls2 = Integer.TYPE;
                            clsArr[2] = cls2;
                            clsArr[3] = cls2;
                            Method declaredMethod = ClassLoader.class.getDeclaredMethod("defineClass", clsArr);
                            declaredMethod.setAccessible(true);
                            ClassLoader classLoader2 = classLoader;
                            Object[] objArr = new Object[4];
                            objArr[0] = cls.getName();
                            objArr[1] = bArrClassToByteArray;
                            objArr[2] = 0;
                            objArr[3] = Integer.valueOf(bArrClassToByteArray.length);
                            return (Class) declaredMethod.invoke(classLoader2, objArr);
                        } catch (Exception e2) {
                            throw new IllegalStateException("Define class failed!", e2);
                        }
                    }
                });
                return r0;
            } catch (ClassNotFoundException e2) {
                ThrowableUtil.addSuppressed(e2, e);
                throw r0;
            } catch (Error e3) {
                ThrowableUtil.addSuppressed(e3, e);
                throw r0;
            } catch (RuntimeException e4) {
                ThrowableUtil.addSuppressed(e4, e);
                throw r0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable] */
    private static byte[] classToByteArray(Class<?> cls) throws IOException, ClassNotFoundException {
        String name = cls.getName();
        String strSubstring = name;
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        URL resource = cls.getResource(strSubstring + ".class");
        if (resource == null) {
            throw new ClassNotFoundException(cls.getName());
        }
        ?? byteArray = resource;
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD);
        try {
            try {
                InputStream inputStreamOpenStream = byteArray.openStream();
                while (true) {
                    int i = inputStreamOpenStream.read(bArr);
                    if (i == -1) {
                        byteArray = byteArrayOutputStream.toByteArray();
                        closeQuietly(inputStreamOpenStream);
                        closeQuietly(byteArrayOutputStream);
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (IOException e) {
                throw new ClassNotFoundException(cls.getName(), e);
            }
        } catch (Throwable unused) {
            closeQuietly(null);
            closeQuietly(byteArrayOutputStream);
            throw byteArray;
        }
    }

    private static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private NativeLibraryLoader() {
    }

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) NativeLibraryLoader.class);
        logger = internalLoggerFactory;
        UNIQUE_ID_BYTES = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".getBytes(CharsetUtil.US_ASCII);
        String str = SystemPropertyUtil.get("io.netty.native.workdir");
        if (str != null) {
            File absoluteFile = file;
            File file = new File(str);
            file.mkdirs();
            try {
                absoluteFile = file.getAbsoluteFile();
            } catch (Exception unused) {
            }
            WORKDIR = absoluteFile;
            logger.debug("-Dio.netty.native.workdir: " + absoluteFile);
        } else {
            File fileTmpdir = PlatformDependent.tmpdir();
            WORKDIR = fileTmpdir;
            internalLoggerFactory.debug("-Dio.netty.native.workdir: " + fileTmpdir + " (io.netty.tmpdir)");
        }
        boolean z = SystemPropertyUtil.getBoolean("io.netty.native.deleteLibAfterLoading", true);
        DELETE_NATIVE_LIB_AFTER_LOADING = z;
        InternalLogger internalLogger = logger;
        internalLogger.debug("-Dio.netty.native.deleteLibAfterLoading: {}", Boolean.valueOf(z));
        boolean z2 = SystemPropertyUtil.getBoolean("io.netty.native.tryPatchShadedId", true);
        TRY_TO_PATCH_SHADED_ID = z2;
        internalLogger.debug("-Dio.netty.native.tryPatchShadedId: {}", Boolean.valueOf(z2));
    }
}
