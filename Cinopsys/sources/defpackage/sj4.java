package defpackage;

import com.google.api.client.googleapis.GoogleUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sj4 extends yv5 {

    @md7("$.xgafv")
    private String $Xgafv;
    public final Class A;
    public be9 B;

    @md7("access_token")
    private String accessToken;

    @md7
    private String alt;

    @md7
    private String callback;

    @md7
    private String fields;

    @md7
    private String key;

    @md7("oauth_token")
    private String oauthToken;

    @md7
    private Boolean prettyPrint;

    @md7
    private String quotaUser;

    @md7("upload_protocol")
    private String uploadProtocol;

    @md7
    private String uploadType;
    public final gi4 v;
    public final String w;
    public final String x;
    public final fb7 y;
    public final fo6 z;

    public sj4(gi4 gi4Var, String str, String str2, fb7 fb7Var, Class cls) {
        fo6 fo6Var = new fo6();
        this.z = fo6Var;
        this.A = cls;
        this.v = gi4Var;
        this.w = str;
        this.x = str2;
        this.y = fb7Var;
        String str3 = gi4Var.d;
        if (str3 != null) {
            fo6Var.v(str3 + " Google-API-Java-Client/" + GoogleUtils.a);
        } else {
            fo6Var.v("Google-API-Java-Client/" + GoogleUtils.a);
        }
        fo6Var.n("X-Goog-Api-Client", x1.b);
    }

    public cw5 d() {
        gi4 gi4Var = this.v;
        return new cw5(nsi.a(gi4Var.b.concat(gi4Var.c), this.x, this));
    }

    public final Object f() {
        wp6 wp6VarG = g();
        int i = wp6VarG.f;
        hp6 hp6Var = wp6VarG.h;
        if (hp6Var.j.equals("HEAD") || i / 100 == 1 || i == 204 || i == 304) {
            wp6VarG.g();
            return null;
        }
        ztk ztkVar = hp6Var.q;
        InputStream inputStreamB = wp6VarG.b();
        Charset charsetC = wp6VarG.c();
        ztkVar.getClass();
        er4 er4Var = lyb.U;
        f66 f66VarH = charsetC == null ? er4Var.h(inputStreamB) : new f66(er4Var, new ec7(new InputStreamReader(inputStreamB, charsetC)));
        HashSet hashSet = (HashSet) ztkVar.t;
        if (!hashSet.isEmpty()) {
            try {
                qgl.r((f66VarH.v(hashSet) == null || f66VarH.v == gc7.v) ? false : true, "wrapper key(s) not found: %s", hashSet);
            } catch (Throwable th) {
                f66VarH.close();
                throw th;
            }
        }
        return f66VarH.l(this.A, true);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:120:0x02f9 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:82:0x0265, B:84:0x0271, B:86:0x027b, B:87:0x0280, B:90:0x0288, B:92:0x028c, B:101:0x02a8, B:103:0x02ae, B:104:0x02b3, B:109:0x02d1, B:111:0x02d9, B:116:0x02e8, B:120:0x02f9, B:124:0x030c, B:128:0x0317, B:127:0x0314, B:108:0x02be), top: B:143:0x0265 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0308  */
    /* JADX WARN: Code duplicated, block: B:123:0x030b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0310  */
    /* JADX WARN: Code duplicated, block: B:127:0x0314 A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:82:0x0265, B:84:0x0271, B:86:0x027b, B:87:0x0280, B:90:0x0288, B:92:0x028c, B:101:0x02a8, B:103:0x02ae, B:104:0x02b3, B:109:0x02d1, B:111:0x02d9, B:116:0x02e8, B:120:0x02f9, B:124:0x030c, B:128:0x0317, B:127:0x0314, B:108:0x02be), top: B:143:0x0265 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v3, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final wp6 g() throws IOException {
        int i;
        ?? r2;
        yn6 yn6Var;
        long j;
        String string;
        long j2;
        long j3;
        boolean z;
        be9 be9Var = this.B;
        byte b = 21;
        fo6 fo6Var = this.z;
        String str = this.w;
        boolean z2 = true;
        fb7 fb7Var = this.y;
        ?? r8 = 0;
        if (be9Var == null) {
            qgl.q(be9Var == null);
            gi4 gi4Var = this.v;
            hp6 hp6VarI0 = gi4Var.a.i0(str, d(), fb7Var);
            new er4(b).k(hp6VarI0);
            hp6VarI0.q = gi4Var.e;
            if (fb7Var == null && (str.equals("POST") || str.equals("PUT") || str.equals("PATCH"))) {
                hp6VarI0.h = new hp4();
            }
            hp6VarI0.b.putAll(fo6Var);
            hp6VarI0.r = new er4((byte) 10);
            hp6VarI0.p = new w1(this, hp6VarI0.p, hp6VarI0);
            return hp6VarI0.a();
        }
        cw5 cw5VarD = d();
        gi4 gi4Var2 = this.v;
        boolean z3 = gi4Var2.a.i0(str, cw5VarD, fb7Var).t;
        be9 be9Var2 = this.B;
        be9Var2.h = fo6Var;
        qgl.q(be9Var2.a == 1);
        oj8 oj8Var = be9Var2.c;
        zr1 zr1Var = be9Var2.b;
        be9Var2.a = 2;
        cw5VarD.put("uploadType", "resumable");
        yn6 hp4Var = be9Var2.d;
        if (hp4Var == null) {
            hp4Var = new hp4();
        }
        hp6 hp6VarI1 = oj8Var.i0(be9Var2.g, cw5VarD, hp4Var);
        be9Var2.h.n("X-Upload-Content-Type", zr1Var.a);
        if (be9Var2.c()) {
            be9Var2.h.n("X-Upload-Content-Length", Long.valueOf(be9Var2.b()));
        }
        hp6VarI1.b.putAll(be9Var2.h);
        wp6 wp6VarA = be9Var2.a(hp6VarI1);
        try {
            be9Var2.a = 3;
            if (dr4.N(wp6VarA.f)) {
                try {
                    cw5 cw5Var = new cw5(wp6VarA.h.c.h());
                    wp6VarA.a();
                    InputStream inputStreamD = zr1Var.d();
                    be9Var2.j = inputStreamD;
                    if (!inputStreamD.markSupported() && be9Var2.c()) {
                        be9Var2.j = new BufferedInputStream(be9Var2.j);
                    }
                    while (true) {
                        int iMin = be9Var2.c() ? (int) Math.min(10485760L, be9Var2.b() - be9Var2.l) : 10485760;
                        if (be9Var2.c()) {
                            be9Var2.j.mark(iMin);
                            long j4 = iMin;
                            p27 p27Var = new p27(zr1Var.a, new kt1(be9Var2.j, j4));
                            p27Var.d = z2;
                            p27Var.c = j4;
                            p27Var.b = r8;
                            be9Var2.k = String.valueOf(be9Var2.b());
                            yn6Var = p27Var;
                        } else {
                            byte[] bArr = be9Var2.p;
                            if (bArr == null) {
                                Byte b2 = be9Var2.m;
                                i = b2 == null ? iMin + 1 : iMin;
                                byte[] bArr2 = new byte[iMin + 1];
                                be9Var2.p = bArr2;
                                if (b2 != null) {
                                    bArr2[r8] = b2.byteValue();
                                }
                                r2 = r8;
                            } else {
                                int i2 = (int) (be9Var2.n - be9Var2.l);
                                System.arraycopy(bArr, be9Var2.o - i2, bArr, r8, i2);
                                Byte b3 = be9Var2.m;
                                if (b3 != null) {
                                    be9Var2.p[i2] = b3.byteValue();
                                }
                                i = iMin - i2;
                                r2 = i2;
                            }
                            InputStream inputStream = be9Var2.j;
                            byte[] bArr3 = be9Var2.p;
                            int i3 = (iMin + 1) - i;
                            inputStream.getClass();
                            bArr3.getClass();
                            if (i < 0) {
                                ds.l("len is negative");
                                return null;
                            }
                            ?? r6 = r8;
                            while (true) {
                                if (r6 >= i) {
                                    int i4 = iMin;
                                    be9Var2.m = Byte.valueOf(be9Var2.p[i4]);
                                    iMin = i4;
                                    break;
                                }
                                int i5 = iMin;
                                int i6 = inputStream.read(bArr3, i3 + r6, i - r6);
                                if (i6 == -1) {
                                    iMin = Math.max(0, (int) r6) + r2;
                                    if (be9Var2.m != null) {
                                        iMin++;
                                        be9Var2.m = null;
                                    }
                                    if (!be9Var2.k.equals("*")) {
                                        break;
                                    }
                                    be9Var2.k = String.valueOf(be9Var2.l + ((long) iMin));
                                    break;
                                }
                                int i7 = r6 + i6;
                                iMin = i5;
                                r6 = i7;
                            }
                            zr1 zr1Var2 = new zr1(zr1Var.a, be9Var2.p, iMin);
                            be9Var2.n = be9Var2.l + ((long) iMin);
                            yn6Var = zr1Var2;
                        }
                        be9Var2.o = iMin;
                        if (iMin == 0) {
                            string = "bytes */" + be9Var2.k;
                            j = 1;
                        } else {
                            StringBuilder sb = new StringBuilder("bytes ");
                            sb.append(be9Var2.l);
                            sb.append("-");
                            j = 1;
                            sb.append((be9Var2.l + ((long) iMin)) - 1);
                            sb.append("/");
                            sb.append(be9Var2.k);
                            string = sb.toString();
                        }
                        hp6 hp6VarI2 = oj8Var.i0("PUT", cw5Var, null);
                        be9Var2.i = hp6VarI2;
                        hp6VarI2.h = yn6Var;
                        hp6VarI2.b.p(string);
                        new zh9(be9Var2, be9Var2.i);
                        boolean zC = be9Var2.c();
                        hp6 hp6Var = be9Var2.i;
                        if (zC) {
                            new er4((byte) 21).k(hp6Var);
                            hp6Var.t = false;
                            wp6VarA = hp6Var.a();
                        } else {
                            wp6VarA = be9Var2.a(hp6Var);
                        }
                        try {
                            fo6 fo6Var2 = wp6VarA.h.c;
                            int i8 = wp6VarA.f;
                            if (dr4.N(i8)) {
                                be9Var2.l = be9Var2.b();
                                if (zr1Var.b) {
                                    be9Var2.j.close();
                                }
                                be9Var2.a = 5;
                                break;
                            }
                            if (i8 != 308) {
                                if (!zr1Var.b) {
                                    break;
                                }
                                be9Var2.j.close();
                                break;
                            }
                            String strH = fo6Var2.h();
                            if (strH != null) {
                                cw5Var = new cw5(strH);
                            }
                            String strJ = fo6Var2.j();
                            long j5 = strJ == null ? 0L : Long.parseLong(strJ.substring(strJ.indexOf(45) + 1)) + j;
                            gi4 gi4Var3 = gi4Var2;
                            long j6 = j5 - be9Var2.l;
                            if (j6 >= 0) {
                                j2 = 0;
                                boolean z4 = j6 <= ((long) be9Var2.o) ? z2 : false;
                                qgl.C(z4);
                                j3 = ((long) be9Var2.o) - j6;
                                if (be9Var2.c()) {
                                    if (j3 > j2) {
                                        be9Var2.j.reset();
                                        if (j6 == be9Var2.j.skip(j6)) {
                                            z = z2;
                                        } else {
                                            z = false;
                                        }
                                        qgl.C(z);
                                    }
                                } else if (j3 == j2) {
                                    be9Var2.p = null;
                                }
                                be9Var2.l = j5;
                                be9Var2.a = 4;
                                wp6VarA.a();
                                gi4Var2 = gi4Var3;
                                z2 = z2;
                                r8 = 0;
                                z3 = z3;
                            } else {
                                j2 = 0;
                            }
                            qgl.C(z4);
                            j3 = ((long) be9Var2.o) - j6;
                            if (be9Var2.c()) {
                                if (j3 > j2) {
                                    be9Var2.j.reset();
                                    if (j6 == be9Var2.j.skip(j6)) {
                                        z = z2;
                                    } else {
                                        z = false;
                                    }
                                    qgl.C(z);
                                }
                            } else if (j3 == j2) {
                                be9Var2.p = null;
                            }
                            be9Var2.l = j5;
                            be9Var2.a = 4;
                            wp6VarA.a();
                            gi4Var2 = gi4Var3;
                            z2 = z2;
                            r8 = 0;
                            z3 = z3;
                        } catch (Throwable th) {
                            wp6VarA.a();
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    wp6VarA.a();
                    throw th2;
                }
            } else {
                z3 = z3;
            }
            wp6VarA.h.q = gi4Var2.e;
            if (!z3 || dr4.N(wp6VarA.f)) {
                return wp6VarA;
            }
            throw h(wp6VarA);
        } catch (Throwable th3) {
            wp6VarA.a();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0047 A[Catch: IOException -> 0x00d8, TRY_LEAVE, TryCatch #2 {IOException -> 0x00d8, blocks: (B:3:0x0015, B:5:0x001b, B:7:0x0022, B:9:0x0036, B:15:0x0047, B:12:0x0042, B:70:0x00d3), top: B:84:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[Catch: all -> 0x00a4, IOException -> 0x00a6, TryCatch #11 {IOException -> 0x00a6, all -> 0x00a4, blocks: (B:18:0x0055, B:20:0x0059, B:22:0x005f, B:24:0x006e, B:25:0x0071, B:29:0x007b, B:37:0x0093, B:38:0x0096, B:28:0x0077), top: B:89:0x0055, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f A[Catch: all -> 0x00a4, IOException -> 0x00a6, TryCatch #11 {IOException -> 0x00a6, all -> 0x00a4, blocks: (B:18:0x0055, B:20:0x0059, B:22:0x005f, B:24:0x006e, B:25:0x0071, B:29:0x007b, B:37:0x0093, B:38:0x0096, B:28:0x0077), top: B:89:0x0055, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x006e A[Catch: all -> 0x00a4, IOException -> 0x00a6, TryCatch #11 {IOException -> 0x00a6, all -> 0x00a4, blocks: (B:18:0x0055, B:20:0x0059, B:22:0x005f, B:24:0x006e, B:25:0x0071, B:29:0x007b, B:37:0x0093, B:38:0x0096, B:28:0x0077), top: B:89:0x0055, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[Catch: all -> 0x00a4, IOException -> 0x00a6, TryCatch #11 {IOException -> 0x00a6, all -> 0x00a4, blocks: (B:18:0x0055, B:20:0x0059, B:22:0x005f, B:24:0x006e, B:25:0x0071, B:29:0x007b, B:37:0x0093, B:38:0x0096, B:28:0x0077), top: B:89:0x0055, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c5 A[Catch: IOException -> 0x00cd, TryCatch #8 {IOException -> 0x00cd, blocks: (B:64:0x00c5, B:66:0x00cc, B:65:0x00c9, B:57:0x00b4, B:59:0x00ba), top: B:88:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9 A[Catch: IOException -> 0x00cd, TryCatch #8 {IOException -> 0x00cd, blocks: (B:64:0x00c5, B:66:0x00cc, B:65:0x00c9, B:57:0x00b4, B:59:0x00ba), top: B:88:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d3 A[Catch: IOException -> 0x00d8, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00d8, blocks: (B:3:0x0015, B:5:0x001b, B:7:0x0022, B:9:0x0036, B:15:0x0047, B:12:0x0042, B:70:0x00d3), top: B:84:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [f46] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final g46 h(wp6 wp6Var) throws Throwable {
        String strH;
        Object obj;
        boolean z;
        Object obj2;
        f66 f66VarH;
        f46 f46Var;
        gc7 gc7VarI;
        gc7 gc7Var;
        f46 f46Var2;
        this.v.getClass();
        er4 er4Var = lyb.U;
        int i = wp6Var.f;
        zp6 zp6Var = new zp6(i, wp6Var.g, wp6Var.h.c);
        ?? r2 = 0;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        try {
            if (dr4.N(i)) {
                strH = wp6Var.h();
            } else {
                String str = wp6Var.c;
                String str2 = "application/json; charset=UTF-8";
                if (str != null) {
                    oo6 oo6Var = new oo6("application/json; charset=UTF-8");
                    oo6 oo6Var2 = new oo6(str);
                    boolean zEqualsIgnoreCase = oo6Var.a.equalsIgnoreCase(oo6Var2.a);
                    obj = oo6Var2;
                    if (zEqualsIgnoreCase) {
                        String str3 = oo6Var.b;
                        String str4 = oo6Var2.b;
                        boolean zEqualsIgnoreCase2 = str3.equalsIgnoreCase(str4);
                        obj = str4;
                        if (zEqualsIgnoreCase2) {
                            z = true;
                            obj2 = str4;
                        }
                    }
                    if (!z) {
                        try {
                            if (wp6Var.b() != null) {
                                try {
                                    f66VarH = er4Var.h(wp6Var.b());
                                    try {
                                        gc7VarI = f66VarH.v;
                                        if (gc7VarI == null) {
                                            gc7VarI = f66VarH.i();
                                        }
                                        if (gc7VarI != null) {
                                            f66VarH.v(Collections.singleton("error"));
                                            gc7Var = f66VarH.v;
                                            if (gc7Var == gc7.x) {
                                                strH = f66VarH.w;
                                            } else if (gc7Var == gc7.u) {
                                                try {
                                                    Object objL = f66VarH.l(f46.class, false);
                                                    f66VarH.close();
                                                    f46Var2 = (f46) objL;
                                                    try {
                                                        r2 = f46Var2;
                                                        strH = f46Var2.g();
                                                    } catch (IOException e) {
                                                        f46Var = f46Var2;
                                                        e = e;
                                                        try {
                                                            e.printStackTrace();
                                                            if (f66VarH == null) {
                                                                wp6Var.g();
                                                            } else if (f46Var == null) {
                                                                f66VarH.close();
                                                            }
                                                            strH = null;
                                                            r2 = f46Var;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            if (f66VarH != null) {
                                                                wp6Var.g();
                                                            } else if (f46Var == null) {
                                                                f66VarH.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        f46Var = f46Var2;
                                                        th = th2;
                                                        if (f66VarH != null) {
                                                            wp6Var.g();
                                                        } else if (f46Var == null) {
                                                            f66VarH.close();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th3) {
                                                    f66VarH.close();
                                                    throw th3;
                                                }
                                            } else {
                                                strH = null;
                                            }
                                        } else {
                                            strH = null;
                                        }
                                        if (r2 == 0) {
                                            try {
                                                f66VarH.close();
                                            } catch (IOException e2) {
                                                e = e2;
                                                e.printStackTrace();
                                            }
                                        }
                                    } catch (IOException e3) {
                                        e = e3;
                                        f46Var = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        f46Var = null;
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    f66VarH = null;
                                    f46Var = null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    f66VarH = null;
                                    f46Var = null;
                                }
                            } else {
                                strH = wp6Var.h();
                            }
                        } catch (IOException e5) {
                            e = e5;
                            strH = null;
                            r2 = obj2;
                        }
                    } else {
                        strH = wp6Var.h();
                    }
                } else {
                    Pattern pattern = oo6.e;
                    obj = str2;
                }
                z = false;
                obj2 = obj;
                if (!z) {
                    strH = wp6Var.h();
                } else if (wp6Var.b() != null) {
                    f66VarH = er4Var.h(wp6Var.b());
                    gc7VarI = f66VarH.v;
                    if (gc7VarI == null) {
                        gc7VarI = f66VarH.i();
                    }
                    if (gc7VarI != null) {
                        f66VarH.v(Collections.singleton("error"));
                        gc7Var = f66VarH.v;
                        if (gc7Var == gc7.x) {
                            strH = f66VarH.w;
                        } else if (gc7Var == gc7.u) {
                            Object objL2 = f66VarH.l(f46.class, false);
                            f66VarH.close();
                            f46Var2 = (f46) objL2;
                            r2 = f46Var2;
                            strH = f46Var2.g();
                        } else {
                            strH = null;
                        }
                    } else {
                        strH = null;
                    }
                    if (r2 == 0) {
                        f66VarH.close();
                    }
                } else {
                    strH = wp6Var.h();
                }
            }
        } catch (IOException e6) {
            e = e6;
            strH = null;
        }
        StringBuilder sbA = aq6.a(wp6Var);
        if (!ick.A0(strH)) {
            sbA.append(rcg.a);
            sbA.append(strH);
            zp6Var.a = strH;
        }
        zp6Var.b = sbA.toString();
        return new g46(zp6Var, r2);
    }

    @Override // 
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void j(String str, Object obj) {
        super.c(str, obj);
    }

    public final void m(String str, Object obj) {
        j(str, obj);
    }

    public final void n(String str) {
        this.fields = str;
    }
}
