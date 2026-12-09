package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class sl6 {
    public static final ga6[] a;
    public static final Map b;

    static {
        ga6 ga6Var = new ga6(ga6.i, "");
        xt1 xt1Var = ga6.f;
        ga6 ga6Var2 = new ga6(xt1Var, "GET");
        ga6 ga6Var3 = new ga6(xt1Var, "POST");
        xt1 xt1Var2 = ga6.g;
        ga6 ga6Var4 = new ga6(xt1Var2, "/");
        ga6 ga6Var5 = new ga6(xt1Var2, "/index.html");
        xt1 xt1Var3 = ga6.h;
        ga6 ga6Var6 = new ga6(xt1Var3, "http");
        ga6 ga6Var7 = new ga6(xt1Var3, "https");
        xt1 xt1Var4 = ga6.e;
        ga6[] ga6VarArr = {ga6Var, ga6Var2, ga6Var3, ga6Var4, ga6Var5, ga6Var6, ga6Var7, new ga6(xt1Var4, "200"), new ga6(xt1Var4, "204"), new ga6(xt1Var4, "206"), new ga6(xt1Var4, "304"), new ga6(xt1Var4, "400"), new ga6(xt1Var4, "404"), new ga6(xt1Var4, "500"), new ga6("accept-charset", ""), new ga6("accept-encoding", "gzip, deflate"), new ga6("accept-language", ""), new ga6("accept-ranges", ""), new ga6("accept", ""), new ga6("access-control-allow-origin", ""), new ga6("age", ""), new ga6("allow", ""), new ga6("authorization", ""), new ga6("cache-control", ""), new ga6("content-disposition", ""), new ga6("content-encoding", ""), new ga6("content-language", ""), new ga6("content-length", ""), new ga6("content-location", ""), new ga6("content-range", ""), new ga6("content-type", ""), new ga6("cookie", ""), new ga6("date", ""), new ga6("etag", ""), new ga6("expect", ""), new ga6("expires", ""), new ga6("from", ""), new ga6("host", ""), new ga6("if-match", ""), new ga6("if-modified-since", ""), new ga6("if-none-match", ""), new ga6("if-range", ""), new ga6("if-unmodified-since", ""), new ga6("last-modified", ""), new ga6("link", ""), new ga6("location", ""), new ga6("max-forwards", ""), new ga6("proxy-authenticate", ""), new ga6("proxy-authorization", ""), new ga6("range", ""), new ga6("referer", ""), new ga6("refresh", ""), new ga6("retry-after", ""), new ga6("server", ""), new ga6("set-cookie", ""), new ga6("strict-transport-security", ""), new ga6("transfer-encoding", ""), new ga6("user-agent", ""), new ga6("vary", ""), new ga6("via", ""), new ga6("www-authenticate", "")};
        a = ga6VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61, 1.0f);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(ga6VarArr[i].a)) {
                linkedHashMap.put(ga6VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        b = mapUnmodifiableMap;
    }

    public static void a(xt1 xt1Var) throws IOException {
        xt1Var.getClass();
        int iD = xt1Var.d();
        for (int i = 0; i < iD; i++) {
            byte bI = xt1Var.i(i);
            if (65 <= bI && bI < 91) {
                w46.k("PROTOCOL_ERROR response malformed: mixed case name: ".concat(xt1Var.s()));
                return;
            }
        }
    }
}
