package io.netty.resolver;

import com.autel.base.proguard.p0;
import io.netty.util.NetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: expose-release.aar:classes.jar:io/netty/resolver/HostsFileParser.class */
public final class HostsFileParser {
    private static final String WINDOWS_DEFAULT_SYSTEM_ROOT = "C:\\Windows";
    private static final String WINDOWS_HOSTS_FILE_RELATIVE_PATH = "\\system32\\drivers\\etc\\hosts";
    private static final String X_PLATFORMS_HOSTS_FILE_PATH = "/etc/hosts";
    private static final Pattern WHITESPACES = Pattern.compile("[ \t]+");
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) HostsFileParser.class);

    private static File locateHostsFile() {
        File file;
        if (PlatformDependent.isWindows()) {
            file = file;
            File file2 = new File(System.getenv("SystemRoot") + WINDOWS_HOSTS_FILE_RELATIVE_PATH);
            if (!file2.exists()) {
                file = file;
                File file3 = new File("C:\\Windows\\system32\\drivers\\etc\\hosts");
            }
        } else {
            file = file;
            File file4 = new File(X_PLATFORMS_HOSTS_FILE_PATH);
        }
        return file;
    }

    public static HostsFileEntries parseSilently() {
        return parseSilently(Charset.defaultCharset());
    }

    public static HostsFileEntries parseSilently(Charset... charsetArr) {
        File fileLocateHostsFile = locateHostsFile();
        try {
            return parse(fileLocateHostsFile, charsetArr);
        } catch (IOException e) {
            if (logger.isWarnEnabled()) {
                logger.warn(p0.a("Failed to load and parse hosts file at ").append(fileLocateHostsFile.getPath()).toString(), (Throwable) e);
            }
            return HostsFileEntries.EMPTY;
        }
    }

    public static HostsFileEntries parse() {
        return parse(locateHostsFile());
    }

    public static HostsFileEntries parse(File file) {
        return parse(file, Charset.defaultCharset());
    }

    public static HostsFileEntries parse(File file, Charset... charsetArr) throws IOException {
        ObjectUtil.checkNotNull(file, "file");
        ObjectUtil.checkNotNull(charsetArr, "charsets");
        if (file.exists() && file.isFile()) {
            for (Charset charset : charsetArr) {
                HostsFileEntries hostsFileEntries = parse(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)));
                if (hostsFileEntries != HostsFileEntries.EMPTY) {
                    return hostsFileEntries;
                }
            }
        }
        return HostsFileEntries.EMPTY;
    }

    public static HostsFileEntries parse(Reader reader) throws IOException {
        ObjectUtil.checkNotNull(reader, "reader");
        BufferedReader bufferedReader = new BufferedReader(reader);
        try {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            while (true) {
                String line = bufferedReader.readLine();
                String strSubstring = line;
                if (line == null) {
                    break;
                }
                int iIndexOf = strSubstring.indexOf(35);
                if (iIndexOf != -1) {
                    strSubstring = strSubstring.substring(0, iIndexOf);
                }
                String strTrim = strSubstring.trim();
                if (!strTrim.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : WHITESPACES.split(strTrim)) {
                        if (!str.isEmpty()) {
                            arrayList.add(str);
                        }
                    }
                    if (arrayList.size() >= 2) {
                        byte[] bArrCreateByteArrayFromIpAddressString = NetUtil.createByteArrayFromIpAddressString((String) arrayList.get(0));
                        if (bArrCreateByteArrayFromIpAddressString != null) {
                            for (int i = 1; i < arrayList.size(); i++) {
                                String str2 = (String) arrayList.get(i);
                                String lowerCase = str2.toLowerCase(Locale.ENGLISH);
                                InetAddress byAddress = InetAddress.getByAddress(str2, bArrCreateByteArrayFromIpAddressString);
                                if (byAddress instanceof Inet4Address) {
                                    Inet4Address inet4Address = (Inet4Address) map.put(lowerCase, (Inet4Address) byAddress);
                                    if (inet4Address != null) {
                                        map.put(lowerCase, inet4Address);
                                    }
                                } else {
                                    Inet6Address inet6Address = (Inet6Address) map2.put(lowerCase, (Inet6Address) byAddress);
                                    if (inet6Address != null) {
                                        map2.put(lowerCase, inet6Address);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return (map.isEmpty() && map2.isEmpty()) ? HostsFileEntries.EMPTY : new HostsFileEntries(map, map2);
        } finally {
            try {
                bufferedReader.close();
            } catch (IOException e) {
                logger.warn("Failed to close a reader", (Throwable) e);
            }
        }
    }

    private HostsFileParser() {
    }
}
