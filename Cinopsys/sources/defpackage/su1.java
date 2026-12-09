package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class su1 implements a67 {
    public static final su1 b = new su1(0);
    public static final su1 c = new su1(1);
    public static final su1 d = new su1(2);
    public static final su1 e = new su1(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ su1(byte b2) {
        this.a = b2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013b  */
    /* JADX WARN: Code duplicated, block: B:101:0x015c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00da  */
    /* JADX WARN: Code duplicated, block: B:74:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:91:0x011f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0126  */
    public static bad b(obd obdVar, b05 b05Var, dzc dzcVar) throws ProtocolException {
        String strB;
        bad badVar;
        ar6 ar6Var;
        br6 br6VarA;
        bm2 bm2VarA;
        int i;
        ead eadVar;
        obd obdVar2;
        mhd mhdVar = b05Var != null ? b05Var.c().c : null;
        int i2 = obdVar.v;
        bad badVar2 = obdVar.q;
        String str = badVar2.b;
        boolean z = false;
        if (i2 == 307 || i2 == 308) {
            if (dzcVar.a.q.h) {
                strB = obdVar.x.b("Location");
                if (strB == null) {
                    strB = null;
                }
                badVar = obdVar.q;
                if (strB != null) {
                    br6 br6Var = badVar.a;
                    br6Var.getClass();
                    try {
                        ar6Var = new ar6();
                        ar6Var.c(br6Var, strB);
                    } catch (IllegalArgumentException unused) {
                        ar6Var = null;
                    }
                    if (ar6Var != null) {
                        br6VarA = ar6Var.a();
                    } else {
                        br6VarA = null;
                    }
                    if (br6VarA != null && (e77.i(br6VarA.a, badVar.a.a) || dzcVar.a.q.i)) {
                        bm2VarA = badVar.a();
                        if (ayc.V(str)) {
                            i = obdVar.v;
                            if (i == 303) {
                                z = !str.equals("PROPFIND");
                            } else if (i != 307 && i != 308 && !str.equals("PROPFIND") && !str.equals("QUERY")) {
                                z = true;
                            }
                            if (z) {
                                bm2VarA.l("GET", null);
                                ((na6) bm2VarA.v).c("Transfer-Encoding");
                                ((na6) bm2VarA.v).c("Content-Length");
                                ((na6) bm2VarA.v).c("Content-Type");
                            } else {
                                bm2VarA.l(str, badVar.d);
                            }
                        }
                        if (!ohk.a(badVar.a, br6VarA)) {
                            ((na6) bm2VarA.v).c("Authorization");
                        }
                        bm2VarA.t = br6VarA;
                        return new bad(bm2VarA);
                    }
                }
            }
        } else {
            if (i2 == 401) {
                dzcVar.i.getClass();
                return null;
            }
            if (i2 == 421) {
                ead eadVar2 = badVar2.d;
                if ((eadVar2 == null || !eadVar2.d()) && b05Var != null && !e77.i(((e05) b05Var.d).c().i.h.d, ((d05) b05Var.e).j().h().a.h.d)) {
                    vyc vycVarC = b05Var.c();
                    synchronized (vycVarC) {
                        vycVarC.k = true;
                    }
                    return obdVar.q;
                }
            } else if (i2 == 503) {
                obd obdVar3 = obdVar.C;
                if ((obdVar3 == null || obdVar3.v != 503) && e(obdVar, Integer.MAX_VALUE) == 0) {
                    return obdVar.q;
                }
            } else {
                if (i2 == 407) {
                    mhdVar.getClass();
                    if (mhdVar.b.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    dzcVar.p.getClass();
                    return null;
                }
                if (i2 != 408) {
                    switch (i2) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            if (dzcVar.a.q.h) {
                                strB = obdVar.x.b("Location");
                                if (strB == null) {
                                    strB = null;
                                }
                                badVar = obdVar.q;
                                if (strB != null) {
                                    br6 br6Var2 = badVar.a;
                                    br6Var2.getClass();
                                    ar6Var = new ar6();
                                    ar6Var.c(br6Var2, strB);
                                    if (ar6Var != null) {
                                        br6VarA = ar6Var.a();
                                    } else {
                                        br6VarA = null;
                                    }
                                    if (br6VarA != null) {
                                        bm2VarA = badVar.a();
                                        if (ayc.V(str)) {
                                            i = obdVar.v;
                                            if (i == 303) {
                                                z = !str.equals("PROPFIND");
                                            } else if (i != 307) {
                                                z = true;
                                            }
                                            if (z) {
                                                bm2VarA.l("GET", null);
                                                ((na6) bm2VarA.v).c("Transfer-Encoding");
                                                ((na6) bm2VarA.v).c("Content-Length");
                                                ((na6) bm2VarA.v).c("Content-Type");
                                            } else {
                                                bm2VarA.l(str, badVar.d);
                                            }
                                        }
                                        if (!ohk.a(badVar.a, br6VarA)) {
                                            ((na6) bm2VarA.v).c("Authorization");
                                        }
                                        bm2VarA.t = br6VarA;
                                        return new bad(bm2VarA);
                                    }
                                }
                            }
                        default:
                            return null;
                    }
                } else if (dzcVar.r && (((eadVar = badVar2.d) == null || !eadVar.d()) && (((obdVar2 = obdVar.C) == null || obdVar2.v != 408) && e(obdVar, 0) <= 0))) {
                    return obdVar.q;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x028c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0295  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:118:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:123:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:133:0x0315 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x0317  */
    /* JADX WARN: Code duplicated, block: B:135:0x031b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x031d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0322 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0324  */
    /* JADX WARN: Code duplicated, block: B:141:0x034a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0376  */
    /* JADX WARN: Code duplicated, block: B:244:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:246:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:248:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:249:0x05de  */
    /* JADX WARN: Code duplicated, block: B:252:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:32:0x010a  */
    /* JADX WARN: Multi-variable type inference failed */
    private final obd c(dzc dzcVar) {
        obd obdVar;
        int i;
        long j;
        long time;
        Date dateA;
        Date dateA2;
        Date dateA3;
        String str;
        String str2;
        String str3;
        pe8 pe8Var;
        long j2;
        long time2;
        String string;
        int i2;
        int i3;
        long millis;
        long millis2;
        String str4;
        String str5;
        long j3;
        nbd nbdVarG;
        int i4;
        obd obdVar2;
        vx vxVar;
        String strB;
        String str6;
        bc4 bc4VarI;
        bc4 bc4VarI2;
        hu1 hu1Var = dzcVar.j;
        if (hu1Var != null) {
            bad badVar = dzcVar.e;
            badVar.getClass();
            br6 br6Var = badVar.a;
            try {
                fc4 fc4VarL = hu1Var.q.l(ayc.O(br6Var));
                if (fc4VarL != null) {
                    try {
                        fu1 fu1Var = new fu1((l1g) fc4VarL.u.get(0));
                        String str7 = fu1Var.c;
                        pa6 pa6Var = fu1Var.b;
                        br6 br6Var2 = fu1Var.a;
                        pa6 pa6Var2 = fu1Var.g;
                        String strB2 = pa6Var2.b("Content-Type");
                        String strB3 = pa6Var2.b("Content-Length");
                        br6Var2.getClass();
                        pa6Var.getClass();
                        str7.getClass();
                        bm2 bm2Var = new bm2((byte) 12);
                        bm2Var.t = br6Var2;
                        bm2Var.v = i53.m(pa6Var);
                        bm2Var.l(!str7.equals("\u0000") ? str7 : "GET", null);
                        bad badVar2 = new bad(bm2Var);
                        rbd rbdVar = sbd.q;
                        fvg fvgVar = ssh.h;
                        new na6();
                        dgc dgcVar = fu1Var.d;
                        dgcVar.getClass();
                        int i5 = fu1Var.e;
                        String str8 = fu1Var.f;
                        str8.getClass();
                        na6 na6VarM = i53.m(pa6Var2);
                        eu1 eu1Var = new eu1(fc4VarL, strB2, strB3);
                        i76 i76Var = fu1Var.h;
                        long j4 = fu1Var.i;
                        long j5 = fu1Var.j;
                        if (i5 < 0) {
                            w46.h(bjb.C(i5, "code < 0: "));
                            return null;
                        }
                        obdVar = new obd(badVar2, dgcVar, str8, i5, i76Var, i53.k(na6VarM), eu1Var, null, null, null, null, j4, j5, null, fvgVar);
                        if (br6Var2.equals(br6Var) && str7.equals(badVar.b)) {
                            Set setP0 = ayc.p0(obdVar.x);
                            if (!(setP0 instanceof Collection) || !setP0.isEmpty()) {
                                Iterator it = setP0.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String str9 = (String) it.next();
                                        if (!pa6Var.d(str9).equals(badVar.c.d(str9))) {
                                        }
                                    }
                                }
                            }
                        }
                        mhk.b(obdVar.y);
                        obdVar = null;
                    } catch (IOException unused) {
                        mhk.b(fc4VarL);
                    }
                } else {
                    obdVar = null;
                }
            } catch (IOException unused2) {
            }
        } else {
            obdVar = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        bad badVar3 = dzcVar.e;
        badVar3.getClass();
        if (obdVar != null) {
            j = obdVar.D;
            time = obdVar.E;
            pa6 pa6Var3 = obdVar.x;
            int size = pa6Var3.size();
            dateA = null;
            dateA2 = null;
            dateA3 = null;
            str = null;
            str2 = null;
            str3 = null;
            int iP = -1;
            for (int i6 = 0; i6 < size; i6++) {
                String strL = i53.l(pa6Var3, i6);
                String strN = i53.n(pa6Var3, i6);
                if (strL.equalsIgnoreCase("Date")) {
                    dateA3 = oq3.a(strN);
                    str3 = strN;
                } else if (strL.equalsIgnoreCase("Expires")) {
                    dateA = oq3.a(strN);
                } else if (strL.equalsIgnoreCase("Last-Modified")) {
                    dateA2 = oq3.a(strN);
                    str2 = strN;
                } else if (strL.equalsIgnoreCase("ETag")) {
                    str = strN;
                } else if (strL.equalsIgnoreCase("Age")) {
                    iP = mhk.p(-1, strN);
                }
            }
            i = iP;
        } else {
            i = -1;
            j = 0;
            time = 0;
            dateA = null;
            dateA2 = null;
            dateA3 = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (obdVar == null) {
            pe8Var = new pe8(badVar3, (Object) null);
        } else {
            br6 br6Var3 = badVar3.a;
            pa6 pa6Var4 = badVar3.c;
            if (br6Var3.f() && obdVar.w == null) {
                pe8Var = new pe8(badVar3, (Object) null);
            } else {
                Object obj = null;
                if (ick.g0(obdVar, badVar3)) {
                    iu1 iu1VarK0 = badVar3.f;
                    if (iu1VarK0 == null) {
                        int i7 = iu1.n;
                        iu1VarK0 = leg.K0(badVar3.c);
                        badVar3.f = iu1VarK0;
                    }
                    if (!iu1VarK0.a && pa6Var4.b("If-Modified-Since") == null && pa6Var4.b("If-None-Match") == null) {
                        iu1 iu1VarC = obdVar.c();
                        long jMax = dateA3 != null ? Math.max(0L, time - dateA3.getTime()) : 0L;
                        if (i != -1) {
                            jMax = Math.max(jMax, timeUnit.toMillis(i));
                        }
                        long jMax2 = jMax + Math.max(0L, time - j) + Math.max(0L, jCurrentTimeMillis - time);
                        int i8 = obdVar.c().c;
                        if (i8 != -1) {
                            time2 = timeUnit.toMillis(i8);
                        } else {
                            if (dateA != null) {
                                if (dateA3 != null) {
                                    time = dateA3.getTime();
                                }
                                time2 = dateA.getTime() - time;
                                if (time2 <= 0) {
                                    time2 = 0;
                                }
                            } else if (dateA2 == null) {
                                j2 = 0;
                                time2 = j2;
                            } else {
                                ArrayList arrayList = obdVar.q.a.f;
                                if (arrayList == null) {
                                    string = null;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    v7h.s0(arrayList, sb);
                                    string = sb.toString();
                                }
                                if (string == null) {
                                    long time3 = (dateA3 != null ? dateA3.getTime() : j) - dateA2.getTime();
                                    j2 = 0;
                                    if (time3 > 0) {
                                        time2 = time3 / 10;
                                    }
                                } else {
                                    j2 = 0;
                                }
                                time2 = j2;
                            }
                            i2 = iu1VarK0.c;
                            if (i2 != -1) {
                                time2 = Math.min(time2, timeUnit.toMillis(i2));
                            }
                            i3 = iu1VarK0.i;
                            if (i3 != -1) {
                                millis = timeUnit.toMillis(i3);
                            } else {
                                millis = j2;
                            }
                            if (!iu1VarC.g || (i4 = iu1VarK0.h) == -1) {
                                millis2 = j2;
                            } else {
                                millis2 = timeUnit.toMillis(i4);
                            }
                            if (iu1VarC.a) {
                                if (str != null) {
                                    str5 = "If-None-Match";
                                    str4 = str;
                                } else {
                                    if (dateA2 != null) {
                                        str4 = str2;
                                    } else if (dateA3 != null) {
                                        str4 = str3;
                                    } else {
                                        pe8Var = new pe8(badVar3, (Object) null);
                                    }
                                    str5 = "If-Modified-Since";
                                }
                                na6 na6VarM2 = i53.m(pa6Var4);
                                str4.getClass();
                                i53.j(na6VarM2, str5, str4);
                                bm2 bm2VarA = badVar3.a();
                                bm2VarA.v = i53.m(i53.k(na6VarM2));
                                pe8Var = new pe8(new bad(bm2VarA), obdVar);
                            } else {
                                j3 = jMax2 + millis;
                                if (j3 < millis2 + time2) {
                                    nbdVarG = obdVar.g();
                                    if (j3 >= time2) {
                                        na6 na6Var = nbdVarG.f;
                                        na6Var.getClass();
                                        i53.w("Warning");
                                        i53.x("110 HttpURLConnection \"Response is stale\"", "Warning");
                                        i53.j(na6Var, "Warning", "110 HttpURLConnection \"Response is stale\"");
                                    }
                                    if (jMax2 > 86400000 && obdVar.c().c == -1 && dateA == null) {
                                        na6 na6Var2 = nbdVarG.f;
                                        na6Var2.getClass();
                                        i53.w("Warning");
                                        i53.x("113 HttpURLConnection \"Heuristic expiration\"", "Warning");
                                        i53.j(na6Var2, "Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                    }
                                    pe8Var = new pe8((Object) null, nbdVarG.a());
                                } else {
                                    if (str != null) {
                                        str5 = "If-None-Match";
                                        str4 = str;
                                    } else {
                                        if (dateA2 != null) {
                                            str4 = str2;
                                        } else if (dateA3 != null) {
                                            str4 = str3;
                                        } else {
                                            pe8Var = new pe8(badVar3, (Object) null);
                                        }
                                        str5 = "If-Modified-Since";
                                    }
                                    na6 na6VarM3 = i53.m(pa6Var4);
                                    str4.getClass();
                                    i53.j(na6VarM3, str5, str4);
                                    bm2 bm2VarA2 = badVar3.a();
                                    bm2VarA2.v = i53.m(i53.k(na6VarM3));
                                    pe8Var = new pe8(new bad(bm2VarA2), obdVar);
                                }
                            }
                        }
                        j2 = 0;
                        i2 = iu1VarK0.c;
                        if (i2 != -1) {
                            time2 = Math.min(time2, timeUnit.toMillis(i2));
                        }
                        i3 = iu1VarK0.i;
                        if (i3 != -1) {
                            millis = timeUnit.toMillis(i3);
                        } else {
                            millis = j2;
                        }
                        if (iu1VarC.g) {
                            millis2 = j2;
                        } else {
                            millis2 = j2;
                        }
                        if (iu1VarC.a) {
                            j3 = jMax2 + millis;
                            if (j3 < millis2 + time2) {
                                nbdVarG = obdVar.g();
                                if (j3 >= time2) {
                                    na6 na6Var3 = nbdVarG.f;
                                    na6Var3.getClass();
                                    i53.w("Warning");
                                    i53.x("110 HttpURLConnection \"Response is stale\"", "Warning");
                                    i53.j(na6Var3, "Warning", "110 HttpURLConnection \"Response is stale\"");
                                }
                                if (jMax2 > 86400000) {
                                    na6 na6Var4 = nbdVarG.f;
                                    na6Var4.getClass();
                                    i53.w("Warning");
                                    i53.x("113 HttpURLConnection \"Heuristic expiration\"", "Warning");
                                    i53.j(na6Var4, "Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                }
                                pe8Var = new pe8((Object) null, nbdVarG.a());
                            } else {
                                if (str != null) {
                                    str5 = "If-None-Match";
                                    str4 = str;
                                } else {
                                    if (dateA2 != null) {
                                        str4 = str2;
                                    } else if (dateA3 != null) {
                                        str4 = str3;
                                    } else {
                                        pe8Var = new pe8(badVar3, (Object) null);
                                    }
                                    str5 = "If-Modified-Since";
                                }
                                na6 na6VarM4 = i53.m(pa6Var4);
                                str4.getClass();
                                i53.j(na6VarM4, str5, str4);
                                bm2 bm2VarA3 = badVar3.a();
                                bm2VarA3.v = i53.m(i53.k(na6VarM4));
                                pe8Var = new pe8(new bad(bm2VarA3), obdVar);
                            }
                        } else {
                            if (str != null) {
                                str5 = "If-None-Match";
                                str4 = str;
                            } else {
                                if (dateA2 != null) {
                                    str4 = str2;
                                } else if (dateA3 != null) {
                                    str4 = str3;
                                } else {
                                    pe8Var = new pe8(badVar3, (Object) null);
                                }
                                str5 = "If-Modified-Since";
                            }
                            na6 na6VarM5 = i53.m(pa6Var4);
                            str4.getClass();
                            i53.j(na6VarM5, str5, str4);
                            bm2 bm2VarA4 = badVar3.a();
                            bm2VarA4.v = i53.m(i53.k(na6VarM5));
                            pe8Var = new pe8(new bad(bm2VarA4), obdVar);
                        }
                    } else {
                        pe8Var = new pe8(badVar3, (Object) null);
                    }
                } else {
                    pe8Var = new pe8(badVar3, obj);
                }
            }
        }
        if (((bad) pe8Var.q) == null) {
            obdVar2 = null;
        } else {
            iu1 iu1VarK1 = badVar3.f;
            if (iu1VarK1 == null) {
                int i9 = iu1.n;
                iu1VarK1 = leg.K0(badVar3.c);
                badVar3.f = iu1VarK1;
            }
            if (iu1VarK1.j) {
                obdVar2 = null;
                pe8Var = new pe8(obdVar2, obdVar2);
            } else {
                obdVar2 = null;
            }
        }
        bad badVar4 = (bad) pe8Var.q;
        obd obdVar3 = (obd) pe8Var.t;
        if (hu1Var != null) {
            synchronized (hu1Var) {
            }
        }
        if (obdVar != null && obdVar3 == null) {
            mhk.b(obdVar.y);
        }
        if (badVar4 == null) {
            if (obdVar3 != null) {
                nbd nbdVarG2 = obdVar3.g();
                obd obdVarM = d26.M(obdVar3);
                nbd.b("cacheResponse", obdVarM);
                nbdVarG2.j = obdVarM;
                obd obdVarA = nbdVarG2.a();
                dzcVar.a.w.getClass();
                return obdVarA;
            }
            rbd rbdVar2 = sbd.q;
            fvg fvgVar2 = ssh.h;
            ArrayList arrayList2 = new ArrayList(20);
            bad badVar5 = dzcVar.e;
            badVar5.getClass();
            obd obdVar4 = new obd(badVar5, dgc.v, "Unsatisfiable Request (only-if-cached)", 504, null, new pa6((String[]) arrayList2.toArray(new String[0])), rbdVar2, null, null, null, null, -1L, System.currentTimeMillis(), null, fvgVar2);
            dzcVar.a.w.getClass();
            return obdVar4;
        }
        if (obdVar3 != null || hu1Var != null) {
            dzcVar.a.w.getClass();
        }
        try {
            obd obdVarB = dzcVar.b(badVar4);
            if (obdVar3 != null) {
                if (obdVarB.v == 304) {
                    nbd nbdVarG3 = obdVar3.g();
                    pa6 pa6Var5 = obdVar3.x;
                    pa6 pa6Var6 = obdVarB.x;
                    ArrayList arrayList3 = new ArrayList(20);
                    int size2 = pa6Var5.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        String strL2 = i53.l(pa6Var5, i10);
                        String strN2 = i53.n(pa6Var5, i10);
                        if ((!"Warning".equalsIgnoreCase(strL2) || !edg.E0(strN2, "1", false)) && ("Content-Length".equalsIgnoreCase(strL2) || "Content-Encoding".equalsIgnoreCase(strL2) || "Content-Type".equalsIgnoreCase(strL2) || !v7h.b0(strL2) || pa6Var6.b(strL2) == null)) {
                            arrayList3.add(strL2);
                            arrayList3.add(xcg.y1(strN2).toString());
                        }
                    }
                    int size3 = pa6Var6.size();
                    for (int i11 = 0; i11 < size3; i11++) {
                        String strL3 = i53.l(pa6Var6, i11);
                        if (!"Content-Length".equalsIgnoreCase(strL3) && !"Content-Encoding".equalsIgnoreCase(strL3) && !"Content-Type".equalsIgnoreCase(strL3) && v7h.b0(strL3)) {
                            String strN3 = i53.n(pa6Var6, i11);
                            arrayList3.add(strL3);
                            arrayList3.add(xcg.y1(strN3).toString());
                        }
                    }
                    nbdVarG3.f = i53.m(new pa6((String[]) arrayList3.toArray(new String[0])));
                    nbdVarG3.l = obdVarB.D;
                    nbdVarG3.m = obdVarB.E;
                    obd obdVarM2 = d26.M(obdVar3);
                    nbd.b("cacheResponse", obdVarM2);
                    nbdVarG3.j = obdVarM2;
                    obd obdVarM3 = d26.M(obdVarB);
                    nbd.b("networkResponse", obdVarM3);
                    nbdVarG3.i = obdVarM3;
                    obd obdVarA2 = nbdVarG3.a();
                    obdVarB.y.close();
                    hu1Var.getClass();
                    synchronized (hu1Var) {
                    }
                    fu1 fu1Var2 = new fu1(obdVarA2);
                    sbd sbdVar = obdVar3.y;
                    sbdVar.getClass();
                    fc4 fc4Var = ((eu1) sbdVar).t;
                    try {
                        bc4VarI2 = fc4Var.v.i(fc4Var.q, fc4Var.t);
                        if (bc4VarI2 != 0) {
                            try {
                                fu1Var2.c(bc4VarI2);
                                bc4VarI2.c();
                            } catch (IOException unused3) {
                                if (bc4VarI2 != 0) {
                                    try {
                                        bc4VarI2.a();
                                    } catch (IOException unused4) {
                                    }
                                }
                            }
                        }
                    } catch (IOException unused5) {
                        bc4VarI2 = obdVar2;
                    }
                    dzcVar.a.w.getClass();
                    return obdVarA2;
                }
                mhk.b(obdVar3.y);
            }
            nbd nbdVarG4 = obdVarB.g();
            obd obdVarM4 = obdVar3 != null ? d26.M(obdVar3) : obdVar2;
            nbd.b("cacheResponse", obdVarM4);
            nbdVarG4.j = obdVarM4;
            obd obdVarM5 = d26.M(obdVarB);
            nbd.b("networkResponse", obdVarM5);
            nbdVarG4.i = obdVarM5;
            obd obdVarA3 = nbdVarG4.a();
            if (hu1Var != null) {
                if (eo6.a(obdVarA3) && ick.g0(obdVarA3, badVar4)) {
                    nbd nbdVarG5 = obdVarA3.g();
                    nbdVarG5.a = badVar4;
                    obd obdVarA4 = nbdVarG5.a();
                    bad badVar6 = obdVarA4.q;
                    String str10 = badVar6.b;
                    try {
                        if (!ayc.L(str10)) {
                            if (!str10.equals("GET") || ayc.p0(obdVarA4.x).contains("*")) {
                                vxVar = obdVar2;
                            } else {
                                fu1 fu1Var3 = new fu1(obdVarA4);
                                try {
                                    kc4 kc4Var = hu1Var.q;
                                    String strO = ayc.O(badVar6.a);
                                    z1d z1dVar = kc4.L;
                                    bc4VarI = kc4Var.i(strO, -1L);
                                    if (bc4VarI != 0) {
                                        try {
                                            fu1Var3.c(bc4VarI);
                                            vx vxVar2 = new vx();
                                            vxVar2.e = hu1Var;
                                            vxVar2.b = bc4VarI;
                                            ssf ssfVarG = bc4VarI.g(1);
                                            vxVar2.c = ssfVarG;
                                            vxVar2.d = new gu1(hu1Var, vxVar2, ssfVarG);
                                            vxVar = vxVar2;
                                        } catch (IOException unused6) {
                                            if (bc4VarI != 0) {
                                                bc4VarI.a();
                                            }
                                            vxVar = obdVar2;
                                        }
                                    } else {
                                        vxVar = obdVar2;
                                    }
                                } catch (IOException unused7) {
                                    bc4VarI = obdVar2;
                                }
                            }
                            if (vxVar != 0) {
                                qu1 qu1Var = new qu1(obdVarA3.y.Y(), vxVar, bn1.l((gu1) vxVar.d));
                                strB = obdVarA3.x.b("Content-Type");
                                if (strB == null) {
                                    str6 = obdVar2;
                                } else {
                                    str6 = strB;
                                }
                                long jC = obdVarA3.y.c();
                                nbd nbdVarG6 = obdVarA3.g();
                                nbdVarG6.g = new gzc(str6, jC, new qyc(qu1Var));
                                obdVarA3 = nbdVarG6.a();
                            }
                            if (obdVar3 != null) {
                                dzcVar.a.w.getClass();
                            }
                            return obdVarA3;
                        }
                        hu1Var.c(badVar6);
                    } catch (IOException unused8) {
                    }
                    vxVar = obdVar2;
                    if (vxVar != 0) {
                        qu1 qu1Var2 = new qu1(obdVarA3.y.Y(), vxVar, bn1.l((gu1) vxVar.d));
                        strB = obdVarA3.x.b("Content-Type");
                        if (strB == null) {
                            str6 = obdVar2;
                        } else {
                            str6 = strB;
                        }
                        long jC2 = obdVarA3.y.c();
                        nbd nbdVarG7 = obdVarA3.g();
                        nbdVarG7.g = new gzc(str6, jC2, new qyc(qu1Var2));
                        obdVarA3 = nbdVarG7.a();
                    }
                    if (obdVar3 != null) {
                        dzcVar.a.w.getClass();
                    }
                    return obdVarA3;
                }
                if (ayc.L(badVar4.b)) {
                    try {
                        hu1Var.c(badVar4);
                    } catch (IOException unused9) {
                    }
                }
            }
            return obdVarA3;
        } catch (Throwable th) {
            if (obdVar != null) {
                mhk.b(obdVar.y);
            }
            throw th;
        }
    }

    public static boolean d(IOException iOException, uyc uycVar, dzc dzcVar, bad badVar) {
        ead eadVar;
        boolean z = iOException instanceof y43;
        if (!dzcVar.r) {
            return false;
        }
        if ((!z && (((eadVar = badVar.d) != null && eadVar.d()) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException)) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || !z) {
                return false;
            }
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        b05 b05Var = uycVar.K;
        if (b05Var == null || !b05Var.b) {
            return false;
        }
        e05 e05Var = uycVar.A;
        e05Var.getClass();
        hzc hzcVarC = e05Var.c();
        b05 b05Var2 = uycVar.K;
        return hzcVarC.a(b05Var2 != null ? b05Var2.c() : null);
    }

    public static int e(obd obdVar, int i) {
        String strB = obdVar.x.b("Retry-After");
        if (strB == null) {
            strB = null;
        }
        if (strB == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (patternCompile.matcher(strB).matches()) {
            return Integer.valueOf(strB).intValue();
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:266:0x052e  */
    /* JADX WARN: Code duplicated, block: B:300:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:313:0x062f A[Catch: IOException -> 0x0674, TryCatch #6 {IOException -> 0x0674, blocks: (B:271:0x0536, B:273:0x053f, B:274:0x054a, B:275:0x0561, B:285:0x059a, B:287:0x05a8, B:292:0x05b6, B:295:0x05bf, B:303:0x05d4, B:305:0x060d, B:307:0x061e, B:311:0x0629, B:318:0x0642, B:321:0x064f, B:322:0x0673, B:313:0x062f, B:304:0x05f6, B:298:0x05c6, B:299:0x05cd, B:281:0x056f, B:283:0x0579, B:284:0x0582), top: B:346:0x0536 }] */
    /* JADX WARN: Code duplicated, block: B:329:0x067d A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:356:0x04ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v13 */
    /* JADX WARN: Type inference failed for: r22v14 */
    /* JADX WARN: Type inference failed for: r22v16 */
    /* JADX WARN: Type inference failed for: r22v17 */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v29, types: [d05] */
    /* JADX WARN: Type inference failed for: r6v65 */
    /* JADX WARN: Type inference failed for: r6v66 */
    /* JADX WARN: Type inference failed for: r6v67 */
    @Override // defpackage.a67
    public final obd a(dzc dzcVar) throws Throwable {
        nbd nbdVarE;
        boolean z;
        ?? r22;
        IOException iOException;
        ?? r23;
        obd obdVarA;
        obd obdVarA2;
        int i;
        ?? r24;
        obd obdVarA3;
        nbd nbdVar;
        ?? C;
        ?? r6;
        boolean z2;
        d05 hm6Var;
        boolean z3;
        List list;
        boolean z4;
        boolean z5;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        m32 m32Var;
        switch (this.a) {
            case 0:
                obd obdVarB = dzcVar.b(dzcVar.e);
                if (obdVarB.A != null) {
                    return obdVarB;
                }
                nbd nbdVarG = obdVarB.g();
                nbdVarG.c("X-Cinopsys-Cache", "hit");
                return nbdVarG.a();
            case 1:
                b05 b05Var = dzcVar.d;
                b05Var.getClass();
                bad badVar = dzcVar.e;
                ead eadVar = badVar.d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z6 = ayc.V(badVar.b) && eadVar != null;
                boolean zEqualsIgnoreCase = "upgrade".equalsIgnoreCase(badVar.c.b("Connection"));
                try {
                    try {
                        ((uyc) b05Var.c).w.getClass();
                        ((d05) b05Var.e).g(badVar);
                        ((uyc) b05Var.c).w.getClass();
                        if (z6) {
                            try {
                                boolean zEqualsIgnoreCase2 = "100-continue".equalsIgnoreCase(badVar.c.b("Expect"));
                                if (zEqualsIgnoreCase2) {
                                    try {
                                        try {
                                            ((d05) b05Var.e).h();
                                            nbdVarE = b05Var.e(true);
                                            try {
                                                dz4 dz4Var = ((uyc) b05Var.c).w;
                                                dz4Var.getClass();
                                                nbdVar = nbdVarE;
                                                z = false;
                                                C = dz4Var;
                                            } catch (IOException e2) {
                                                e = e2;
                                                z = true;
                                                r22 = 1;
                                                if (e instanceof y43) {
                                                    throw e;
                                                }
                                                throw e;
                                            }
                                        } catch (IOException e3) {
                                            ((uyc) b05Var.c).w.getClass();
                                            b05Var.f(e3);
                                            throw e3;
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                        nbdVarE = null;
                                    }
                                } else {
                                    nbdVar = null;
                                    z = true;
                                    C = zEqualsIgnoreCase2;
                                }
                                try {
                                    if (nbdVar != null) {
                                        r22 = 1;
                                        try {
                                            ((uyc) b05Var.c).g(b05Var, true, false, false, false, null);
                                            if (!(b05Var.c().i != null)) {
                                                ((d05) b05Var.e).j().e();
                                            }
                                        } catch (IOException e5) {
                                            e = e5;
                                            nbdVarE = nbdVar;
                                            if (e instanceof y43) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                        break;
                                    } else {
                                        try {
                                            C = eadVar.c();
                                            if (C != 0) {
                                                try {
                                                    C = (d05) b05Var.e;
                                                    C.h();
                                                    z2 = true;
                                                    eadVar.e(new pyc(b05Var.b(badVar, true)));
                                                } catch (IOException e6) {
                                                    ((uyc) b05Var.c).w.getClass();
                                                    b05Var.f(e6);
                                                    throw e6;
                                                }
                                            } else {
                                                z2 = true;
                                                pyc pycVar = new pyc(b05Var.b(badVar, false));
                                                eadVar.e(pycVar);
                                                pycVar.close();
                                            }
                                            r22 = z2;
                                        } catch (IOException e7) {
                                            e = e7;
                                            r6 = 1;
                                            r22 = r6;
                                            nbdVarE = nbdVar;
                                            if (e instanceof y43) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                    }
                                    nbdVarE = nbdVar;
                                    r22 = r22;
                                } catch (IOException e8) {
                                    e = e8;
                                    r6 = C;
                                }
                            } catch (IOException e9) {
                                e = e9;
                                r22 = 1;
                                nbdVarE = null;
                                z = true;
                                if (e instanceof y43) {
                                    throw e;
                                }
                                throw e;
                            }
                        } else {
                            r22 = 1;
                            ((uyc) b05Var.c).g(b05Var, true, false, false, false, null);
                            nbdVarE = null;
                            z = true;
                        }
                        if (eadVar != null) {
                            try {
                                if (!eadVar.c()) {
                                    try {
                                        ((d05) b05Var.e).b();
                                    } catch (IOException e10) {
                                        ((uyc) b05Var.c).w.getClass();
                                        b05Var.f(e10);
                                        throw e10;
                                    }
                                }
                                iOException = null;
                                r23 = r22;
                            } catch (IOException e11) {
                                e = e11;
                                if ((e instanceof y43) || !b05Var.b) {
                                    throw e;
                                }
                                iOException = e;
                                r23 = r22;
                            }
                        } else {
                            ((d05) b05Var.e).b();
                            iOException = null;
                            r23 = r22;
                        }
                        while (true) {
                            i = obdVarA2.v;
                            if (i == 100 || (102 <= i && i < 200)) {
                                nbd nbdVarE2 = b05Var.e(false);
                                nbdVarE2.getClass();
                                if (z) {
                                    ((uyc) b05Var.c).w.getClass();
                                }
                                nbdVarE2.a = badVar;
                                nbdVarE2.e = b05Var.c().f;
                                nbdVarE2.l = jCurrentTimeMillis;
                                nbdVarE2.m = System.currentTimeMillis();
                                obdVarA2 = nbdVarE2.a();
                                obdVarA = obdVarA2;
                            }
                        }
                    } catch (IOException e12) {
                        ((uyc) b05Var.c).w.getClass();
                        b05Var.f(e12);
                        throw e12;
                    }
                    break;
                } catch (IOException e13) {
                    e = e13;
                }
                if (nbdVarE == null) {
                    try {
                        nbdVarE = b05Var.e(false);
                        nbdVarE.getClass();
                        if (z) {
                            ((uyc) b05Var.c).w.getClass();
                            z = false;
                        }
                    } catch (IOException e14) {
                        if (iOException == null) {
                            throw e14;
                        }
                        gq4.G(iOException, e14);
                        throw iOException;
                    }
                }
                nbdVarE.a = badVar;
                nbdVarE.e = b05Var.c().f;
                nbdVarE.l = jCurrentTimeMillis;
                nbdVarE.m = System.currentTimeMillis();
                obdVarA = nbdVarE.a();
                obdVarA2 = obdVarA;
                ((uyc) b05Var.c).w.getClass();
                if (i != 101) {
                    r24 = 0;
                } else {
                    if (b05Var.c().i != null ? r23 == true ? 1 : 0 : false) {
                        throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
                    }
                    String strB = obdVarA.x.b("Connection");
                    if (strB == null) {
                        strB = null;
                    }
                    if ("upgrade".equalsIgnoreCase(strB)) {
                        r24 = r23;
                    } else {
                        r24 = 0;
                    }
                }
                if (!zEqualsIgnoreCase || r24 == 0) {
                    gzc gzcVarD = b05Var.d(obdVarA);
                    nbd nbdVarG2 = obdVarA.g();
                    nbdVarG2.g = gzcVarD;
                    nbdVarG2.o = new akd((byte) 29);
                    obdVarA3 = nbdVarG2.a();
                } else {
                    nbd nbdVarG3 = obdVarA.g();
                    nbdVarG3.g = new spi(obdVarA.y.g(), obdVarA.y.c());
                    nbdVarG3.h = b05Var.g();
                    obdVarA3 = nbdVarG3.a();
                }
                bad badVar2 = obdVarA3.q;
                badVar2.getClass();
                if ("close".equalsIgnoreCase(badVar2.c.b("Connection"))) {
                    ((d05) b05Var.e).j().e();
                } else {
                    String strB2 = obdVarA3.x.b("Connection");
                    if ("close".equalsIgnoreCase(strB2 == null ? null : strB2)) {
                        ((d05) b05Var.e).j().e();
                    }
                }
                if ((i != 204 && i != 205) || obdVarA3.y.c() <= 0) {
                    return obdVarA3;
                }
                throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + obdVarA3.y.c());
            case 2:
                uyc uycVar = dzcVar.a;
                synchronized (uycVar) {
                    if (!uycVar.I) {
                        throw new IllegalStateException("released");
                    }
                    if (uycVar.F || uycVar.E || uycVar.H || uycVar.G) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                e05 e05Var = uycVar.A;
                e05Var.getClass();
                vyc vycVarA = e05Var.a();
                hna hnaVar = uycVar.q;
                vycVarA.getClass();
                int i2 = dzcVar.g;
                ai2 ai2Var = vycVarA.h;
                pm6 pm6Var = vycVarA.i;
                if (pm6Var != null) {
                    hm6Var = new qm6(hnaVar, vycVarA, dzcVar, pm6Var);
                } else {
                    vycVarA.e.setSoTimeout(i2);
                    kbh kbhVarD = ((qyc) ai2Var.u).q.d();
                    long j = i2;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    kbhVarD.g(j, timeUnit);
                    ((pyc) ai2Var.v).q.d().g(dzcVar.h, timeUnit);
                    hm6Var = new hm6(hnaVar, vycVarA, ai2Var);
                }
                b05 b05Var2 = new b05(uycVar, e05Var, hm6Var);
                uycVar.D = b05Var2;
                uycVar.K = b05Var2;
                synchronized (uycVar) {
                    uycVar.E = true;
                    uycVar.F = true;
                }
                if (!uycVar.J) {
                    return dzc.a(dzcVar, 0, b05Var2, null, 2097149).b(dzcVar.e);
                }
                w46.k("Canceled");
                return null;
            case 3:
                try {
                    return dzcVar.b(dzcVar.e);
                } catch (IllegalArgumentException e15) {
                    throw new IOException(e15.getMessage(), e15);
                }
            case 4:
                akd akdVar = dzcVar.m;
                bad badVar3 = dzcVar.e;
                bm2 bm2VarA = badVar3.a();
                br6 br6Var = badVar3.a;
                pa6 pa6Var = badVar3.c;
                ead eadVar2 = badVar3.d;
                if (eadVar2 != null) {
                    xh9 xh9VarB = eadVar2.b();
                    if (xh9VarB != null) {
                        bm2VarA.k("Content-Type", xh9VarB.a);
                    }
                    long jA = eadVar2.a();
                    if (jA != -1) {
                        bm2VarA.k("Content-Length", String.valueOf(jA));
                        ((na6) bm2VarA.v).c("Transfer-Encoding");
                    } else {
                        bm2VarA.k("Transfer-Encoding", "chunked");
                        ((na6) bm2VarA.v).c("Content-Length");
                    }
                }
                if (pa6Var.b("Host") == null) {
                    bm2VarA.k("Host", ohk.h(br6Var, false));
                }
                if (pa6Var.b("Connection") == null) {
                    bm2VarA.k("Connection", "Keep-Alive");
                }
                if (pa6Var.b("Accept-Encoding") == null && pa6Var.b("Range") == null) {
                    bm2VarA.k("Accept-Encoding", "gzip");
                    z3 = true;
                } else {
                    z3 = false;
                }
                akdVar.getClass();
                br6Var.getClass();
                if (pa6Var.b("User-Agent") == null) {
                    bm2VarA.k("User-Agent", "okhttp/5.5.1");
                }
                bad badVar4 = new bad(bm2VarA);
                obd obdVarB2 = dzcVar.b(badVar4);
                pa6 pa6Var2 = obdVarB2.x;
                br6 br6Var2 = badVar4.a;
                int i3 = eo6.a;
                akdVar.getClass();
                br6Var2.getClass();
                if (akdVar != akd.B) {
                    Pattern pattern = oa3.k;
                    hz1.p0(br6Var2, pa6Var2).isEmpty();
                }
                nbd nbdVarG4 = obdVarB2.g();
                nbdVarG4.a = badVar4;
                if (z3) {
                    String strB3 = pa6Var2.b("Content-Encoding");
                    if (strB3 == null) {
                        strB3 = null;
                    }
                    if ("gzip".equalsIgnoreCase(strB3) && eo6.a(obdVarB2)) {
                        k66 k66Var = new k66(obdVarB2.y.Y());
                        na6 na6VarM = i53.m(pa6Var2);
                        na6VarM.c("Content-Encoding");
                        na6VarM.c("Content-Length");
                        nbdVarG4.f = i53.m(i53.k(na6VarM));
                        String strB4 = pa6Var2.b("Content-Type");
                        nbdVarG4.g = new gzc(strB4 == null ? null : strB4, -1L, new qyc(k66Var));
                    }
                }
                return nbdVarG4.a();
            case 5:
                return c(dzcVar);
            case 6:
                bad badVar5 = dzcVar.e;
                String str = badVar5.a.d;
                if (!edg.w0(str, "simkl.in", false) && !edg.w0(str, "wsrv.nl", false)) {
                    return dzcVar.b(badVar5);
                }
                bm2 bm2VarA2 = badVar5.a();
                bm2VarA2.k("User-Agent", "Cinopsys/2.2.114");
                return dzcVar.b(new bad(bm2VarA2));
            case 7:
                bad badVar6 = dzcVar.e;
                obd obdVarB3 = dzcVar.b(badVar6);
                String str2 = badVar6.a.d;
                if (!e77.i(str2, "wsrv.nl") && !e77.i(str2, "simkl.in") && !edg.w0(str2, ".simkl.in", false)) {
                    return obdVarB3;
                }
                nbd nbdVarG5 = obdVarB3.g();
                nbdVarG5.c("Cache-Control", "public, max-age=31536000, immutable");
                return nbdVarG5.a();
            default:
                bad badVar7 = dzcVar.e;
                uyc uycVar2 = dzcVar.a;
                List listG1 = mp4.q;
                obd obdVar = null;
                int i4 = 0;
                bad badVarB = badVar7;
                while (true) {
                    boolean z7 = true;
                    while (true) {
                        badVarB.getClass();
                        if (uycVar2.D != null) {
                            ds.r("Check failed.");
                            return null;
                        }
                        synchronized (uycVar2) {
                            if (uycVar2.F) {
                                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                            }
                            if (uycVar2.E || uycVar2.H || uycVar2.G) {
                                throw new IllegalStateException("Check failed.");
                            }
                        }
                        if (z7) {
                            hna hnaVar2 = uycVar2.q;
                            List list2 = listG1;
                            oyg oygVar = hnaVar2.C;
                            kn4 kn4Var = (kn4) dzcVar.l.t;
                            int i5 = dzcVar.g;
                            int i6 = dzcVar.h;
                            int i7 = dzcVar.f;
                            boolean z8 = dzcVar.r;
                            boolean z9 = hnaVar2.f;
                            br6 br6Var3 = badVarB.a;
                            br6Var3.getClass();
                            if (br6Var3.f()) {
                                SSLSocketFactory sSLSocketFactory2 = dzcVar.t;
                                HostnameVerifier hostnameVerifier2 = dzcVar.o;
                                m32Var = dzcVar.k;
                                sSLSocketFactory = sSLSocketFactory2;
                                hostnameVerifier = hostnameVerifier2;
                            } else {
                                sSLSocketFactory = null;
                                hostnameVerifier = null;
                                m32Var = null;
                            }
                            String str3 = br6Var3.d;
                            int i8 = br6Var3.e;
                            zd4 zd4Var = dzcVar.n;
                            SocketFactory socketFactory = dzcVar.s;
                            ya6 ya6Var = dzcVar.p;
                            hna hnaVar3 = dzcVar.a.q;
                            list = list2;
                            bad badVar8 = badVarB;
                            hzc hzcVar = new hzc(oygVar, kn4Var, i5, i6, i7, i5, z8, z9, new si(str3, i8, zd4Var, socketFactory, sSLSocketFactory, hostnameVerifier, m32Var, ya6Var, hnaVar3.s, hnaVar3.r, dzcVar.q), uycVar2.q.B, uycVar2, badVar8);
                            badVarB = badVar8;
                            hna hnaVar4 = uycVar2.q;
                            uycVar2.A = hnaVar4.f ? new q35(hzcVar, hnaVar4.C) : new z8a(hzcVar, (byte) 6);
                        } else {
                            list = listG1;
                        }
                        try {
                            if (uycVar2.J) {
                                throw new IOException("Canceled");
                            }
                            try {
                            } catch (IOException e16) {
                                boolean zD = d(e16, uycVar2, dzcVar, badVarB);
                                uycVar2.w.getClass();
                                if (!zD) {
                                    byte[] bArr = mhk.a;
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        gq4.G(e16, (Exception) it.next());
                                    }
                                    throw e16;
                                }
                                listG1 = ql2.g1(list, e16);
                                uycVar2.e(true);
                                z7 = false;
                            }
                            break;
                        } catch (Throwable th) {
                            th = th;
                            z4 = true;
                        }
                        uycVar2.e(z4);
                        throw th;
                    }
                    nbd nbdVarG6 = dzcVar.b(badVarB).g();
                    nbdVarG6.a = badVarB;
                    nbdVarG6.k = obdVar != null ? d26.M(obdVar) : null;
                    obd obdVarA4 = nbdVarG6.a();
                    b05 b05Var3 = uycVar2.D;
                    badVarB = b(obdVarA4, b05Var3, dzcVar);
                    try {
                        if (badVarB == null) {
                            if (b05Var3 != null && b05Var3.a) {
                                if (uycVar2.C) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                uycVar2.C = true;
                                uycVar2.x.i();
                            }
                            uycVar2.w.getClass();
                            z5 = false;
                        } else {
                            ead eadVar3 = badVarB.d;
                            if (eadVar3 == null || !eadVar3.d()) {
                                mhk.b(obdVarA4.y);
                                int i9 = i4 + 1;
                                dz4 dz4Var2 = uycVar2.w;
                                if (i9 > 20) {
                                    dz4Var2.getClass();
                                    throw new ProtocolException("Too many follow-up requests: " + i9);
                                }
                                dz4Var2.getClass();
                                uycVar2.e(true);
                                obdVar = obdVarA4;
                                listG1 = list;
                                i4 = i9;
                            } else {
                                uycVar2.w.getClass();
                                z5 = false;
                            }
                        }
                        uycVar2.e(z5);
                        return obdVarA4;
                    } catch (Throwable th2) {
                        th = th2;
                        z4 = false;
                    }
                }
                break;
        }
    }
}
