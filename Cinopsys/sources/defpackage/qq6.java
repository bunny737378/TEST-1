package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qq6 implements Comparable {
    public static final qq6 A;
    public static final qq6 u;
    public static final qq6 v;
    public static final qq6 w;
    public static final qq6 x;
    public static final qq6 y;
    public static final qq6 z;
    public final int q;
    public final String t;

    static {
        qq6 qq6Var = new qq6(100, "Continue");
        qq6 qq6Var2 = new qq6(101, "Switching Protocols");
        qq6 qq6Var3 = new qq6(102, "Processing");
        qq6 qq6Var4 = new qq6(200, "OK");
        qq6 qq6Var5 = new qq6(201, "Created");
        qq6 qq6Var6 = new qq6(202, "Accepted");
        qq6 qq6Var7 = new qq6(203, "Non-Authoritative Information");
        qq6 qq6Var8 = new qq6(204, "No Content");
        qq6 qq6Var9 = new qq6(205, "Reset Content");
        qq6 qq6Var10 = new qq6(206, "Partial Content");
        qq6 qq6Var11 = new qq6(207, "Multi-Status");
        qq6 qq6Var12 = new qq6(300, "Multiple Choices");
        qq6 qq6Var13 = new qq6(301, "Moved Permanently");
        u = qq6Var13;
        qq6 qq6Var14 = new qq6(302, "Found");
        v = qq6Var14;
        qq6 qq6Var15 = new qq6(303, "See Other");
        w = qq6Var15;
        qq6 qq6Var16 = new qq6(304, "Not Modified");
        qq6 qq6Var17 = new qq6(305, "Use Proxy");
        qq6 qq6Var18 = new qq6(306, "Switch Proxy");
        qq6 qq6Var19 = new qq6(307, "Temporary Redirect");
        x = qq6Var19;
        qq6 qq6Var20 = new qq6(308, "Permanent Redirect");
        y = qq6Var20;
        qq6 qq6Var21 = new qq6(400, "Bad Request");
        qq6 qq6Var22 = new qq6(401, "Unauthorized");
        z = qq6Var22;
        qq6 qq6Var23 = new qq6(402, "Payment Required");
        qq6 qq6Var24 = new qq6(403, "Forbidden");
        qq6 qq6Var25 = new qq6(404, "Not Found");
        qq6 qq6Var26 = new qq6(405, "Method Not Allowed");
        qq6 qq6Var27 = new qq6(406, "Not Acceptable");
        qq6 qq6Var28 = new qq6(407, "Proxy Authentication Required");
        qq6 qq6Var29 = new qq6(408, "Request Timeout");
        qq6 qq6Var30 = new qq6(409, "Conflict");
        qq6 qq6Var31 = new qq6(410, "Gone");
        qq6 qq6Var32 = new qq6(411, "Length Required");
        qq6 qq6Var33 = new qq6(412, "Precondition Failed");
        qq6 qq6Var34 = new qq6(413, "Payload Too Large");
        qq6 qq6Var35 = new qq6(414, "Request-URI Too Long");
        qq6 qq6Var36 = new qq6(415, "Unsupported Media Type");
        qq6 qq6Var37 = new qq6(416, "Requested Range Not Satisfiable");
        qq6 qq6Var38 = new qq6(417, "Expectation Failed");
        qq6 qq6Var39 = new qq6(422, "Unprocessable Entity");
        qq6 qq6Var40 = new qq6(423, "Locked");
        qq6 qq6Var41 = new qq6(424, "Failed Dependency");
        qq6 qq6Var42 = new qq6(425, "Too Early");
        qq6 qq6Var43 = new qq6(426, "Upgrade Required");
        qq6 qq6Var44 = new qq6(428, "Precondition Required");
        qq6 qq6Var45 = new qq6(429, "Too Many Requests");
        qq6 qq6Var46 = new qq6(431, "Request Header Fields Too Large");
        qq6 qq6Var47 = new qq6(500, "Internal Server Error");
        qq6 qq6Var48 = new qq6(501, "Not Implemented");
        qq6 qq6Var49 = new qq6(502, "Bad Gateway");
        qq6 qq6Var50 = new qq6(503, "Service Unavailable");
        qq6 qq6Var51 = new qq6(504, "Gateway Timeout");
        A = qq6Var51;
        List listO = bn1.O(qq6Var, qq6Var2, qq6Var3, qq6Var4, qq6Var5, qq6Var6, qq6Var7, qq6Var8, qq6Var9, qq6Var10, qq6Var11, qq6Var12, qq6Var13, qq6Var14, qq6Var15, qq6Var16, qq6Var17, qq6Var18, qq6Var19, qq6Var20, qq6Var21, qq6Var22, qq6Var23, qq6Var24, qq6Var25, qq6Var26, qq6Var27, qq6Var28, qq6Var29, qq6Var30, qq6Var31, qq6Var32, qq6Var33, qq6Var44, qq6Var34, qq6Var35, qq6Var36, qq6Var37, qq6Var38, qq6Var39, qq6Var40, qq6Var41, qq6Var42, qq6Var43, qq6Var45, qq6Var46, qq6Var47, qq6Var48, qq6Var49, qq6Var50, qq6Var51, new qq6(505, "HTTP Version Not Supported"), new qq6(506, "Variant Also Negotiates"), new qq6(507, "Insufficient Storage"));
        int iQ = kk8.Q(rl2.t0(listO, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj : listO) {
            linkedHashMap.put(Integer.valueOf(((qq6) obj).q), obj);
        }
    }

    public qq6(int i, String str) {
        str.getClass();
        this.q = i;
        this.t = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        qq6 qq6Var = (qq6) obj;
        qq6Var.getClass();
        return this.q - qq6Var.q;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qq6) && ((qq6) obj).q == this.q;
    }

    public final int hashCode() {
        return Integer.hashCode(this.q);
    }

    public final String toString() {
        return this.q + ' ' + this.t;
    }
}
