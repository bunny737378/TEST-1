package defpackage;

import android.util.Log;
import java.io.File;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
public final class fpd {
    public static final String e = iv2.i("hts/frbslgigp.ogepscmula/1frlglgc/pod", "tp:/ieaeogn-agolai.o/podv/ieo/eayula");
    public final String a;
    public final lb5 b;
    public final z8a c;
    public volatile g78 d;

    public fpd(String str, lb5 lb5Var, z8a z8aVar) {
        this.a = str;
        this.b = lb5Var;
        this.c = z8aVar;
        xw6 xw6Var = xw6.y;
        this.d = xw6Var == null ? new xw6() : xw6Var;
    }

    public static String b(int i, String str, String str2, String str3) {
        Map.Entry[] entryArr = {new AbstractMap.SimpleEntry("uploadType", "media"), new AbstractMap.SimpleEntry("gmp_app_id", str2), new AbstractMap.SimpleEntry("uuid", str), new AbstractMap.SimpleEntry("trigger_type", i != 7 ? i != 8 ? "none" : "memory-limiter-kill" : "out-of-memory"), new AbstractMap.SimpleEntry("session_id", str3), new AbstractMap.SimpleEntry("key", iv2.a)};
        HashMap map = new HashMap(6);
        for (int i2 = 0; i2 < 6; i2++) {
            Map.Entry entry = entryArr[i2];
            Object key = entry.getKey();
            Objects.requireNonNull(key);
            Object value = entry.getValue();
            Objects.requireNonNull(value);
            if (map.put(key, value) != null) {
                ds.i(bjb.o("duplicate key: ", key));
                return null;
            }
        }
        return String.format("%s?%s", e, Collections.unmodifiableMap(map).entrySet().stream().map(new t17((byte) 4)).collect(Collectors.joining("&")));
    }

    public static z8a c(eg3 eg3Var) {
        return new z8a(new ztk((Object) eg3Var, (byte) 24), (byte) 13);
    }

    public final File a(String str) {
        lb5 lb5Var = this.b;
        for (File fileC = lb5Var.c(""); fileC != null; fileC = fileC.getParentFile()) {
            File file = new File(fileC, "profiling");
            if (file.exists() && file.isDirectory()) {
                return new File(file, str);
            }
        }
        Log.w("FirebaseCrashlytics", "Could not find profiling directory, falling back to relative path", null);
        return lb5Var.c("../../profiling/" + str);
    }
}
