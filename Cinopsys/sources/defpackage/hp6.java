package defpackage;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class hp6 {
    public static final String v;
    public er4 a;
    public yn6 h;
    public final yq6 i;
    public String j;
    public cw5 k;
    public zh9 n;
    public zh9 o;
    public w1 p;
    public ztk q;
    public er4 r;
    public final fo6 b = new fo6();
    public final fo6 c = new fo6();
    public final byte d = 10;
    public final short e = 16384;
    public final boolean f = true;
    public final boolean g = true;
    public final short l = 20000;
    public final short m = 20000;
    public final boolean s = true;
    public boolean t = true;
    public final bgd u = opa.c;

    static {
        String property = "unknown-version";
        try {
            InputStream resourceAsStream = hp6.class.getResourceAsStream("/com/google/api/client/http/google-http-client.properties");
            if (resourceAsStream != null) {
                try {
                    Properties properties = new Properties();
                    properties.load(resourceAsStream);
                    property = properties.getProperty("google-http-client.version");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            resourceAsStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        } catch (IOException unused) {
        }
        v = lra.p("Google-HTTP-Java-Client/", property, " (gzip)");
    }

    public hp6(yq6 yq6Var) {
        this.i = yq6Var;
        e(null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:104:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:106:0x02af  */
    /* JADX WARN: Code duplicated, block: B:109:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:110:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:112:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:114:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:118:0x0300  */
    /* JADX WARN: Code duplicated, block: B:120:0x0310  */
    /* JADX WARN: Code duplicated, block: B:123:0x032a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0343  */
    /* JADX WARN: Code duplicated, block: B:125:0x0346  */
    /* JADX WARN: Code duplicated, block: B:127:0x034d  */
    /* JADX WARN: Code duplicated, block: B:129:0x035c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0361  */
    /* JADX WARN: Code duplicated, block: B:133:0x036a  */
    /* JADX WARN: Code duplicated, block: B:135:0x037d  */
    /* JADX WARN: Code duplicated, block: B:140:0x038f  */
    /* JADX WARN: Code duplicated, block: B:144:0x03be A[Catch: IOException -> 0x03dc, all -> 0x0477, TryCatch #4 {IOException -> 0x03dc, blocks: (B:142:0x03ae, B:144:0x03be, B:145:0x03c1, B:149:0x03d2, B:151:0x03d8, B:152:0x03db), top: B:219:0x03ae, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x03ff A[Catch: all -> 0x0421, TryCatch #0 {all -> 0x0421, blocks: (B:162:0x03f7, B:164:0x03ff, B:166:0x0403, B:169:0x040b, B:172:0x0418, B:174:0x041b), top: B:213:0x03f7 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0403 A[Catch: all -> 0x0421, TryCatch #0 {all -> 0x0421, blocks: (B:162:0x03f7, B:164:0x03ff, B:166:0x0403, B:169:0x040b, B:172:0x0418, B:174:0x041b), top: B:213:0x03f7 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0408  */
    /* JADX WARN: Code duplicated, block: B:174:0x041b A[Catch: all -> 0x0421, TRY_LEAVE, TryCatch #0 {all -> 0x0421, blocks: (B:162:0x03f7, B:164:0x03ff, B:166:0x0403, B:169:0x040b, B:172:0x0418, B:174:0x041b), top: B:213:0x03f7 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x041f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0426  */
    /* JADX WARN: Code duplicated, block: B:185:0x042e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0431  */
    /* JADX WARN: Code duplicated, block: B:189:0x043c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0440  */
    /* JADX WARN: Code duplicated, block: B:194:0x0447  */
    /* JADX WARN: Code duplicated, block: B:206:0x046b  */
    /* JADX WARN: Code duplicated, block: B:207:0x046c A[LOOP:0: B:16:0x0058->B:207:0x046c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:213:0x03f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x042c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0290 A[EDGE_INSN: B:225:0x0290->B:96:0x0290 BREAK  A[LOOP:1: B:78:0x0225->B:95:0x028c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0146  */
    /* JADX WARN: Code duplicated, block: B:57:0x014a  */
    /* JADX WARN: Code duplicated, block: B:76:0x020f  */
    /* JADX WARN: Code duplicated, block: B:80:0x022e  */
    /* JADX WARN: Code duplicated, block: B:82:0x024f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0257  */
    /* JADX WARN: Code duplicated, block: B:90:0x0270  */
    /* JADX WARN: Code duplicated, block: B:93:0x0283 A[LOOP:2: B:91:0x027d->B:93:0x0283, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x028b  */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x02ec, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:120:0x0310, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:123:0x032a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x012a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final wp6 a() throws IOException {
        StringBuilder sbH;
        StringBuilder sb;
        String strL;
        fo6 fo6Var;
        boolean z;
        fo6 fo6Var2;
        HashSet hashSet;
        Iterator it;
        vv5 vv5Var;
        yn6 yn6Var;
        boolean z2;
        boolean z3;
        xi1 xi1Var;
        tbg tbgVar;
        boolean z4;
        vh3 vh3Var;
        xi1 xi1Var2;
        wp6 wp6Var;
        boolean z5;
        zh9 zh9Var;
        boolean zB;
        boolean z6;
        int i;
        Integer numValueOf;
        w1 w1Var;
        pq0 pq0VarB;
        String headerField;
        String strA;
        tbg mf8Var;
        er4 er4Var;
        String str;
        long length;
        tbg tbgVar2;
        long j;
        xi1 xi1Var3;
        String strConcat;
        String strConcat2;
        String str2;
        Object value;
        pa5 pa5VarA;
        String str3;
        Iterator it2;
        String str4;
        byte b = 1;
        byte b2 = 0;
        qgl.q(this.d >= 0);
        byte b3 = this.d;
        this.j.getClass();
        this.k.getClass();
        bgd bgdVar = this.u;
        String str5 = opa.b;
        bgdVar.getClass();
        vjk vjkVarA = w93.a();
        w93.b.getClass();
        t93 t93Var = (t93) vjkVarA.q;
        ae0 ae0Var = fa3.a;
        xuh.q("context", t93Var);
        ae0Var.getClass();
        vcb vcbVar = t93Var.a;
        Object objB = vcbVar == null ? null : vcbVar.b(ae0Var.hashCode(), 0, ae0Var);
        if (objB == null) {
            objB = null;
        }
        if (((c2g) objB) == null) {
            xi1 xi1Var4 = xi1.b;
        }
        xuh.q("name", str5);
        xi1 xi1Var5 = xi1.b;
        int i2 = b3;
        wp6 wp6Var2 = null;
        while (true) {
            xi1Var5.getClass();
            xuh.q("attributes", c2g.a);
            if (wp6Var2 != null) {
                wp6Var2.g();
            }
            er4 er4Var2 = this.a;
            if (er4Var2 != null) {
                er4Var2.k(this);
            }
            String strH = this.k.h();
            cw5 cw5Var = this.k;
            String str6 = cw5Var.w;
            if (cw5Var.z != null) {
                cw5Var.g(new StringBuilder());
            }
            yq6 yq6Var = this.i;
            String str7 = this.j;
            g9a g9aVar = (g9a) yq6Var;
            g9aVar.getClass();
            qgl.r(Arrays.binarySearch(g9a.c, str7) >= 0 ? b : b2, "HTTP method %s not supported", str7);
            URL url = new URL(strH);
            Proxy proxy = (Proxy) g9aVar.b.q;
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(proxy == null ? url.openConnection() : url.openConnection(proxy)));
            httpURLConnection.setRequestMethod(str7);
            e9a e9aVar = new e9a(httpURLConnection);
            Logger logger = yq6.a;
            byte b4 = (this.f && logger.isLoggable(Level.CONFIG)) ? b : b2;
            try {
                try {
                    try {
                        if (b4 != 0) {
                            sbH = q8k.h("-------------- REQUEST  --------------");
                            String str8 = rcg.a;
                            sbH.append(str8);
                            sbH.append(this.j);
                            sbH.append(' ');
                            sbH.append(strH);
                            sbH.append(str8);
                            if (this.g) {
                                sb = new StringBuilder("curl -v --compressed");
                                if (!this.j.equals("GET")) {
                                    sb.append(" -X ");
                                    sb.append(this.j);
                                }
                            }
                            strL = this.b.l();
                            if (strL == null) {
                                this.b.v(v);
                            } else {
                                this.b.v(strL + " " + v);
                            }
                            fo6Var = this.b;
                            if (fo6Var != null) {
                                z = b;
                            } else {
                                z = b2;
                            }
                            qgl.p("headers should not be null.", z);
                            if (opa.e == null && opa.f != null && xi1Var5 != xi1.b) {
                                wi2 wi2Var = opa.e;
                                er4 er4Var3 = opa.f;
                                wi2Var.getClass();
                                qgl.x("setter", er4Var3);
                                qgl.x("carrier", fo6Var);
                                char[] cArr = new char[32];
                                ug1.b(cArr, b2);
                                ug1.b(cArr, 16);
                                StringBuilder sb2 = new StringBuilder(new String(cArr));
                                sb2.append('/');
                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                byte[] bArr = new byte[8];
                                bArr[7] = b2;
                                bArr[6] = b2;
                                bArr[5] = b2;
                                bArr[4] = b2;
                                bArr[3] = b2;
                                bArr[2] = b2;
                                bArr[b] = b2;
                                bArr[b2] = b2;
                                byteBufferAllocate.put(bArr);
                                long j2 = byteBufferAllocate.getLong(b2);
                                if (j2 == 0) {
                                    str4 = "0";
                                } else if (j2 > 0) {
                                    str4 = Long.toString(j2, 10);
                                } else {
                                    char[] cArr2 = new char[64];
                                    long j3 = (j2 >>> b) / 5;
                                    int i3 = 63;
                                    cArr2[63] = Character.forDigit((int) (j2 - (j3 * 10)), 10);
                                    while (j3 > 0) {
                                        int i4 = i3 - 1;
                                        cArr2[i4] = Character.forDigit((int) (j3 % 10), 10);
                                        j3 /= 10;
                                        i3 = i4;
                                    }
                                    str4 = new String(cArr2, i3, 64 - i3);
                                }
                                sb2.append(str4);
                                sb2.append(";o=0");
                                fo6Var.n("X-Cloud-Trace-Context", sb2.toString());
                            }
                            fo6Var2 = this.b;
                            hashSet = new HashSet();
                            fo6Var2.getClass();
                            it = new wv5(fo6Var2).iterator();
                            while (true) {
                                vv5Var = (vv5) it;
                                if (vv5Var.hasNext()) {
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) vv5Var.next();
                                str2 = (String) entry.getKey();
                                HashSet hashSet2 = hashSet;
                                qgl.r(hashSet.add(str2), "multiple headers of the same name (headers are case insensitive): %s", str2);
                                value = entry.getValue();
                                if (value == null) {
                                    pa5VarA = fo6Var2.u.a(str2);
                                    if (pa5VarA != null) {
                                        str2 = pa5VarA.d;
                                    }
                                    Class<?> cls = value.getClass();
                                    if (!(value instanceof Iterable) || cls.isArray()) {
                                        str3 = str2;
                                        it2 = qsh.v(value).iterator();
                                        while (it2.hasNext()) {
                                            fo6.d(logger, sbH, sb, e9aVar, str3, it2.next(), null);
                                        }
                                    } else {
                                        fo6.d(logger, sbH, sb, e9aVar, str2, value, null);
                                    }
                                }
                                strL = strL;
                                hashSet = hashSet2;
                            }
                            this.b.v(strL);
                            yn6Var = this.h;
                            if (yn6Var != null || yn6Var.c()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (yn6Var != null) {
                                strA = this.h.a();
                                mf8Var = yn6Var;
                                if (b4 != 0) {
                                    Logger logger2 = yq6.a;
                                    Level level = Level.CONFIG;
                                    mf8Var = new mf8(yn6Var, logger2, this.e);
                                }
                                er4Var = this.r;
                                if (er4Var == null) {
                                    length = this.h.getLength();
                                    tbgVar2 = mf8Var;
                                    str = null;
                                } else {
                                    ao6 ao6Var = new ao6(mf8Var, er4Var);
                                    str = "gzip";
                                    length = -1;
                                    tbgVar2 = ao6Var;
                                }
                                if (b4 != 0) {
                                    if (strA != null) {
                                        strConcat2 = "Content-Type: ".concat(strA);
                                        sbH.append(strConcat2);
                                        sbH.append(rcg.a);
                                        if (sb != null) {
                                            sb.append(" -H '" + strConcat2 + "'");
                                        }
                                    }
                                    if (str != null) {
                                        strConcat = "Content-Encoding: ".concat(str);
                                        sbH.append(strConcat);
                                        sbH.append(rcg.a);
                                        if (sb != null) {
                                            sb.append(" -H '" + strConcat + "'");
                                        }
                                    }
                                    z3 = z2;
                                    xi1Var3 = xi1Var5;
                                    j = length;
                                    if (j >= 0) {
                                        xi1Var = xi1Var3;
                                        sbH.append("Content-Length: " + j);
                                        sbH.append(rcg.a);
                                    } else {
                                        xi1Var = xi1Var3;
                                    }
                                } else {
                                    z3 = z2;
                                    xi1Var = xi1Var5;
                                    j = length;
                                }
                                if (sb != null) {
                                    sb.append(" -d '@-'");
                                }
                                e9aVar.c = strA;
                                e9aVar.b = str;
                                e9aVar.a = j;
                                e9aVar.d = tbgVar2;
                                tbgVar = tbgVar2;
                            } else {
                                z3 = z2;
                                xi1Var = xi1Var5;
                                tbgVar = yn6Var;
                            }
                            if (b4 != 0) {
                                logger.config(sbH.toString());
                                if (sb != null) {
                                    sb.append(" -- '");
                                    sb.append(strH.replaceAll("'", "'\"'\"'"));
                                    sb.append("'");
                                    if (tbgVar != null) {
                                        sb.append(" << $$$");
                                    }
                                    logger.config(sb.toString());
                                }
                            }
                            if (z3 || i2 <= 0) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            short s = this.l;
                            short s2 = this.m;
                            HttpURLConnection httpURLConnection2 = (HttpURLConnection) e9aVar.e;
                            httpURLConnection2.setReadTimeout(s2);
                            httpURLConnection2.setConnectTimeout(s);
                            this.u.getClass();
                            xi1Var2 = xi1Var;
                            vh3Var = new vh3(xi1Var2);
                            opa.b(xi1Var2, 1);
                            pq0VarB = e9aVar.b();
                            headerField = ((HttpURLConnection) pq0VarB.u).getHeaderField("Content-Length");
                            if (headerField != null) {
                                Long.parseLong(headerField);
                            }
                            opa.b(xi1Var2, 2);
                            wp6 wp6Var3 = new wp6(this, pq0VarB);
                            vh3Var.close();
                            wp6Var = wp6Var3;
                            e = null;
                            if (wp6Var != null) {
                                try {
                                    if (dr4.N(wp6Var.f)) {
                                        z5 = false;
                                    } else {
                                        zh9Var = this.n;
                                        if (zh9Var != null) {
                                            zB = zh9Var.b(this, wp6Var, z4);
                                        } else {
                                            zB = false;
                                        }
                                        if (!zB && d(wp6Var.f, wp6Var.h.c)) {
                                            zB = true;
                                        }
                                        z6 = z4 & zB;
                                        if (z6) {
                                            wp6Var.g();
                                        }
                                    }
                                    i = i2 - 1;
                                    if (!z6) {
                                        if (wp6Var == null) {
                                            numValueOf = null;
                                        } else {
                                            numValueOf = Integer.valueOf(wp6Var.f);
                                        }
                                        opa.a(numValueOf);
                                        if (wp6Var != null) {
                                            throw e;
                                        }
                                        w1Var = this.p;
                                        if (w1Var != null) {
                                            w1Var.h0(wp6Var);
                                        }
                                        if (this.t || dr4.N(wp6Var.f)) {
                                            return wp6Var;
                                        }
                                        try {
                                            zp6 zp6Var = new zp6(wp6Var);
                                            qgl.q(this.d - i >= 0);
                                            throw new aq6(zp6Var);
                                        } catch (Throwable th) {
                                            wp6Var.a();
                                            throw th;
                                        }
                                    }
                                    wp6Var2 = wp6Var;
                                    b = 1;
                                    xi1Var5 = xi1Var2;
                                    i2 = i;
                                    b2 = 0;
                                } catch (Throwable th2) {
                                    wp6Var.a();
                                    throw th2;
                                }
                            } else {
                                z5 = true;
                            }
                            z6 = z4 & z5;
                            i = i2 - 1;
                            if (!z6) {
                                if (wp6Var == null) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf(wp6Var.f);
                                }
                                opa.a(numValueOf);
                                if (wp6Var != null) {
                                    throw e;
                                }
                                w1Var = this.p;
                                if (w1Var != null) {
                                    w1Var.h0(wp6Var);
                                }
                                if (this.t) {
                                }
                                return wp6Var;
                            }
                            wp6Var2 = wp6Var;
                            b = 1;
                            xi1Var5 = xi1Var2;
                            i2 = i;
                            b2 = 0;
                        } else {
                            sbH = null;
                        }
                        wp6 wp6Var4 = new wp6(this, pq0VarB);
                        vh3Var.close();
                        wp6Var = wp6Var4;
                        e = null;
                    } catch (Throwable th3) {
                        f9a f9aVarC = pq0VarB.c();
                        if (f9aVarC != null) {
                            f9aVarC.close();
                        }
                        throw th3;
                    }
                    pq0VarB = e9aVar.b();
                    headerField = ((HttpURLConnection) pq0VarB.u).getHeaderField("Content-Length");
                    if (headerField != null) {
                        Long.parseLong(headerField);
                    }
                    opa.b(xi1Var2, 2);
                } catch (IOException e) {
                    e = e;
                    zh9 zh9Var2 = this.o;
                    if (zh9Var2 == null || !zh9Var2.a()) {
                        opa.a(null);
                        throw e;
                    }
                    if (b4 != 0) {
                        logger.log(Level.WARNING, "exception thrown while executing request", (Throwable) e);
                    }
                    vh3Var.close();
                    wp6Var = null;
                }
                if (wp6Var != null) {
                    if (dr4.N(wp6Var.f)) {
                        zh9Var = this.n;
                        if (zh9Var != null) {
                            zB = zh9Var.b(this, wp6Var, z4);
                        } else {
                            zB = false;
                        }
                        if (!zB) {
                            zB = true;
                        }
                        z6 = z4 & zB;
                        if (z6) {
                            wp6Var.g();
                        }
                    } else {
                        z5 = false;
                    }
                    i = i2 - 1;
                    if (!z6) {
                        if (wp6Var == null) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(wp6Var.f);
                        }
                        opa.a(numValueOf);
                        if (wp6Var != null) {
                            throw e;
                        }
                        w1Var = this.p;
                        if (w1Var != null) {
                            w1Var.h0(wp6Var);
                        }
                        if (this.t) {
                        }
                        return wp6Var;
                    }
                    wp6Var2 = wp6Var;
                    b = 1;
                    xi1Var5 = xi1Var2;
                    i2 = i;
                    b2 = 0;
                } else {
                    z5 = true;
                }
                z6 = z4 & z5;
                i = i2 - 1;
                if (!z6) {
                    if (wp6Var == null) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(wp6Var.f);
                    }
                    opa.a(numValueOf);
                    if (wp6Var != null) {
                        throw e;
                    }
                    w1Var = this.p;
                    if (w1Var != null) {
                        w1Var.h0(wp6Var);
                    }
                    if (this.t) {
                    }
                    return wp6Var;
                }
                wp6Var2 = wp6Var;
                b = 1;
                xi1Var5 = xi1Var2;
                i2 = i;
                b2 = 0;
            } catch (Throwable th4) {
                vh3Var.close();
                throw th4;
            }
            sb = null;
            strL = this.b.l();
            if (strL == null) {
                this.b.v(v);
            } else {
                this.b.v(strL + " " + v);
            }
            fo6Var = this.b;
            if (fo6Var != null) {
                z = b;
            } else {
                z = b2;
            }
            qgl.p("headers should not be null.", z);
            if (opa.e == null) {
            }
            fo6Var2 = this.b;
            hashSet = new HashSet();
            fo6Var2.getClass();
            it = new wv5(fo6Var2).iterator();
            while (true) {
                vv5Var = (vv5) it;
                if (vv5Var.hasNext()) {
                    break;
                    break;
                }
                Map.Entry entry2 = (Map.Entry) vv5Var.next();
                str2 = (String) entry2.getKey();
                HashSet hashSet3 = hashSet;
                qgl.r(hashSet.add(str2), "multiple headers of the same name (headers are case insensitive): %s", str2);
                value = entry2.getValue();
                if (value == null) {
                    pa5VarA = fo6Var2.u.a(str2);
                    if (pa5VarA != null) {
                        str2 = pa5VarA.d;
                    }
                    Class<?> cls2 = value.getClass();
                    if (value instanceof Iterable) {
                        str3 = str2;
                        it2 = qsh.v(value).iterator();
                        while (it2.hasNext()) {
                            fo6.d(logger, sbH, sb, e9aVar, str3, it2.next(), null);
                        }
                    } else {
                        str3 = str2;
                        it2 = qsh.v(value).iterator();
                        while (it2.hasNext()) {
                            fo6.d(logger, sbH, sb, e9aVar, str3, it2.next(), null);
                        }
                    }
                }
                strL = strL;
                hashSet = hashSet3;
            }
            this.b.v(strL);
            yn6Var = this.h;
            if (yn6Var != null) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (yn6Var != null) {
                strA = this.h.a();
                mf8Var = yn6Var;
                if (b4 != 0) {
                    Logger logger3 = yq6.a;
                    Level level2 = Level.CONFIG;
                    mf8Var = new mf8(yn6Var, logger3, this.e);
                }
                er4Var = this.r;
                if (er4Var == null) {
                    length = this.h.getLength();
                    tbgVar2 = mf8Var;
                    str = null;
                } else {
                    ao6 ao6Var2 = new ao6(mf8Var, er4Var);
                    str = "gzip";
                    length = -1;
                    tbgVar2 = ao6Var2;
                }
                if (b4 != 0) {
                    if (strA != null) {
                        strConcat2 = "Content-Type: ".concat(strA);
                        sbH.append(strConcat2);
                        sbH.append(rcg.a);
                        if (sb != null) {
                            sb.append(" -H '" + strConcat2 + "'");
                        }
                    }
                    if (str != null) {
                        strConcat = "Content-Encoding: ".concat(str);
                        sbH.append(strConcat);
                        sbH.append(rcg.a);
                        if (sb != null) {
                            sb.append(" -H '" + strConcat + "'");
                        }
                    }
                    z3 = z2;
                    xi1Var3 = xi1Var5;
                    j = length;
                    if (j >= 0) {
                        xi1Var = xi1Var3;
                        sbH.append("Content-Length: " + j);
                        sbH.append(rcg.a);
                    } else {
                        xi1Var = xi1Var3;
                    }
                } else {
                    z3 = z2;
                    xi1Var = xi1Var5;
                    j = length;
                }
                if (sb != null) {
                    sb.append(" -d '@-'");
                }
                e9aVar.c = strA;
                e9aVar.b = str;
                e9aVar.a = j;
                e9aVar.d = tbgVar2;
                tbgVar = tbgVar2;
            } else {
                z3 = z2;
                xi1Var = xi1Var5;
                tbgVar = yn6Var;
            }
            if (b4 != 0) {
                logger.config(sbH.toString());
                if (sb != null) {
                    sb.append(" -- '");
                    sb.append(strH.replaceAll("'", "'\"'\"'"));
                    sb.append("'");
                    if (tbgVar != null) {
                        sb.append(" << $$$");
                    }
                    logger.config(sb.toString());
                }
            }
            if (z3) {
                z4 = false;
            } else {
                z4 = false;
            }
            short s3 = this.l;
            short s4 = this.m;
            HttpURLConnection httpURLConnection3 = (HttpURLConnection) e9aVar.e;
            httpURLConnection3.setReadTimeout(s4);
            httpURLConnection3.setConnectTimeout(s3);
            this.u.getClass();
            xi1Var2 = xi1Var;
            vh3Var = new vh3(xi1Var2);
            opa.b(xi1Var2, 1);
        }
    }

    public final String b() {
        return this.j;
    }

    public final cw5 c() {
        return this.k;
    }

    public final boolean d(int i, fo6 fo6Var) {
        String strH = fo6Var.h();
        if (!this.s) {
            return false;
        }
        if (i != 307 && i != 308) {
            switch (i) {
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return false;
            }
        }
        if (strH == null) {
            return false;
        }
        cw5 cw5Var = this.k;
        cw5Var.getClass();
        try {
            try {
                this.k = new cw5(new URL(new URL(cw5Var.h()), strH));
                if (i == 303) {
                    e("GET");
                    this.h = null;
                }
                fo6 fo6Var2 = this.b;
                fo6Var2.o(null);
                fo6Var2.q();
                fo6Var2.s();
                fo6Var2.r();
                fo6Var2.u();
                fo6Var2.t();
                return true;
            } catch (MalformedURLException e) {
                throw new IllegalArgumentException(e);
            }
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final void e(String str) {
        qgl.q(str == null || oo6.f.matcher(str).matches());
        this.j = str;
    }
}
