package defpackage;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u1 {
    public static final Logger f = Logger.getLogger(u1.class.getName());
    public final oj8 a;
    public final String b;
    public final String c;
    public final String d;
    public final ztk e;

    public u1(bi4 bi4Var) {
        cc ccVar = (cc) bi4Var.c;
        String strQ = (String) bi4Var.e;
        String str = System.getenv("GOOGLE_CLOUD_UNIVERSE_DOMAIN");
        str = str == null ? "googleapis.com" : str;
        String str2 = (String) bi4Var.h;
        boolean zContains = strQ.contains(".mtls.");
        if (zContains && !str.equals("googleapis.com")) {
            ds.r("mTLS is not supported in any universe other than googleapis.com");
            throw null;
        }
        if (!bi4Var.a && str2 != null) {
            strQ = zContains ? bjb.q("https://", str2, ".mtls.", str, "/") : bjb.q("https://", str2, ".", str, "/");
        }
        this.b = strQ.endsWith("/") ? strQ : strQ.concat("/");
        this.c = a((String) bi4Var.f);
        if (ick.A0((String) bi4Var.g)) {
            f.warning("Application name is not set. Call Builder#setApplicationName.");
        }
        this.d = (String) bi4Var.g;
        this.a = new oj8((g9a) bi4Var.b, ccVar, (byte) 13);
        this.e = (ztk) bi4Var.d;
    }

    public static String a(String str) {
        if (str.length() == 1) {
            qgl.p("service path must equal \"/\" if it is of length 1.", "/".equals(str));
            return "";
        }
        if (str.length() <= 0) {
            return str;
        }
        if (!str.endsWith("/")) {
            str = str.concat("/");
        }
        return str.startsWith("/") ? str.substring(1) : str;
    }
}
