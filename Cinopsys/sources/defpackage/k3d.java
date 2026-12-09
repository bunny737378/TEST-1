package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class k3d {
    public final fsc a;
    public final wx3 b;
    public final ai2 c;
    public final hi2 d;
    public final hc3 e;
    public final Object f;
    public final HashMap g;
    public final HashSet h;
    public final PriorityQueue i;
    public long j;
    public final rp1 k;

    public k3d(fsc fscVar, wx3 wx3Var, ai2 ai2Var, hi2 hi2Var) {
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3.u));
        this.a = fscVar;
        this.b = wx3Var;
        this.c = ai2Var;
        this.d = hi2Var;
        this.e = da3VarA;
        this.f = new Object();
        this.g = new HashMap();
        this.h = new HashSet();
        this.i = new PriorityQueue(11, new j3d(new uoa((byte) 11), (byte) 0));
        ja3 ja3Var = null;
        this.k = rn3.d(Integer.MAX_VALUE, 6, null);
        for (int i = 0; i < 4; i++) {
            i53.A(this.e, null, null, new x40(this, ja3Var, (byte) 14), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0162  */
    /* JADX WARN: Code duplicated, block: B:65:0x0175  */
    /* JADX WARN: Code duplicated, block: B:67:0x0188  */
    /* JADX WARN: Code duplicated, block: B:68:0x018b  */
    public final boolean a(String str) throws Throwable {
        String str2;
        ztk ztkVar;
        ztk ztkVarA;
        e3d e3dVarE;
        int i;
        se8 se8Var;
        String str3;
        if (this.a.d(str)) {
            return true;
        }
        j4d j4dVar = j4d.BLOB;
        wx3 wx3Var = this.b;
        k4d k4dVarB = wx3Var.b(j4dVar);
        Boolean bool = null;
        while (k4dVarB != null && bool == null) {
            String strB0 = edg.B0(k4dVarB.b.a, "{blob_ref}", str, false);
            try {
                String host = new URL(strB0).getHost();
                str2 = (host == null || xcg.X0(host)) ? null : host;
            } catch (MalformedURLException e) {
                se8 se8Var2 = se8.VERBOSE;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    String strL = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
                    StringBuilder sbU = lra.u("Could not resolve host for remote config blob URL ", strB0, ": ");
                    sbU.append(e.getMessage());
                    Log.v(strL, sbU.toString());
                }
            }
            ai2 ai2Var = this.c;
            Boolean bool2 = bool;
            int iP = (int) ai2Var.P(str2, false, false, false);
            w66 w66Var = w66.OTHER_RESULT;
            try {
                ztkVarA = this.d.a(iP, iP, strB0);
                try {
                    try {
                        int iB = ztkVarA.B();
                        if (iB == 200) {
                            InputStream inputStreamZ = ztkVarA.z();
                            try {
                                byte[] bArrJ = tl8.J(inputStreamZ);
                                inputStreamZ.close();
                                w66Var = w66.SUCCESS_ON_MAIN_BACKEND;
                                e3dVarE = e(str, strB0, bArrJ);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    nal.g(inputStreamZ, th);
                                    throw th2;
                                }
                            }
                        } else if (iB != 404) {
                            Log.e("[Purchases] - ERROR", "HTTP " + iB + " downloading remote config blob '" + str + "' from " + strB0 + '.');
                            e3dVarE = e3d.SOURCE_UNHEALTHY;
                        } else {
                            Log.e("[Purchases] - ERROR", "Remote config blob '" + str + "' not found at " + strB0 + " (404).");
                            e3dVarE = e3d.BLOB_UNAVAILABLE;
                        }
                        ai2Var.b0(str2, w66Var);
                    } catch (Throwable th3) {
                        th = th3;
                        ztkVar = ztkVarA;
                        ai2Var.b0(str2, w66Var);
                        if (ztkVar != null) {
                            ztkVar.u();
                        }
                        throw th;
                    }
                } catch (SocketTimeoutException e2) {
                    e = e2;
                    Log.e("[Purchases] - ERROR", "Timed out downloading remote config blob '" + str + "' from " + strB0 + '.', e);
                    w66 w66Var2 = w66.MAIN_SOURCE_TIMED_OUT;
                    e3dVarE = e3d.SOURCE_UNHEALTHY;
                    ai2Var.b0(str2, w66Var2);
                    if (ztkVarA != null) {
                    }
                    i = h3d.a[e3dVarE.ordinal()];
                    if (i == 1) {
                        bool = Boolean.TRUE;
                    } else if (i == 2) {
                        bool = Boolean.FALSE;
                    } else {
                        if (i != 3) {
                            qp3.c();
                            return false;
                        }
                        wx3Var.e(k4dVarB);
                        k4dVarB = wx3Var.b(j4d.BLOB);
                        se8Var = se8.VERBOSE;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            String strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            StringBuilder sbU2 = lra.u("Remote config blob source unhealthy for '", str, "'; ");
                            if (k4dVarB != null) {
                                str3 = "falling over to the next source.";
                            } else {
                                str3 = "no sources left.";
                            }
                            sbU2.append(str3);
                            Log.v(strL2, sbU2.toString());
                        }
                        bool = bool2;
                    }
                } catch (IOException e3) {
                    e = e3;
                    Log.e("[Purchases] - ERROR", "Failed to download remote config blob '" + str + "' from " + strB0 + '.', e);
                    e3dVarE = e3d.SOURCE_UNHEALTHY;
                    ai2Var.b0(str2, w66Var);
                    if (ztkVarA != null) {
                    }
                    i = h3d.a[e3dVarE.ordinal()];
                    if (i == 1) {
                        bool = Boolean.TRUE;
                    } else if (i == 2) {
                        bool = Boolean.FALSE;
                    } else {
                        if (i != 3) {
                            qp3.c();
                            return false;
                        }
                        wx3Var.e(k4dVarB);
                        k4dVarB = wx3Var.b(j4d.BLOB);
                        se8Var = se8.VERBOSE;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            String strL3 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            StringBuilder sbU3 = lra.u("Remote config blob source unhealthy for '", str, "'; ");
                            if (k4dVarB != null) {
                                str3 = "falling over to the next source.";
                            } else {
                                str3 = "no sources left.";
                            }
                            sbU3.append(str3);
                            Log.v(strL3, sbU3.toString());
                        }
                        bool = bool2;
                    }
                }
            } catch (SocketTimeoutException e4) {
                e = e4;
                ztkVarA = null;
            } catch (IOException e5) {
                e = e5;
                ztkVarA = null;
            } catch (Throwable th4) {
                th = th4;
                ztkVar = null;
            }
            ztkVarA.u();
            i = h3d.a[e3dVarE.ordinal()];
            if (i == 1) {
                bool = Boolean.TRUE;
            } else if (i == 2) {
                bool = Boolean.FALSE;
            } else {
                if (i != 3) {
                    qp3.c();
                    return false;
                }
                wx3Var.e(k4dVarB);
                k4dVarB = wx3Var.b(j4d.BLOB);
                se8Var = se8.VERBOSE;
                if (m23.a.compareTo(se8Var) <= 0) {
                    String strL4 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    StringBuilder sbU4 = lra.u("Remote config blob source unhealthy for '", str, "'; ");
                    if (k4dVarB != null) {
                        str3 = "falling over to the next source.";
                    } else {
                        str3 = "no sources left.";
                    }
                    sbU4.append(str3);
                    Log.v(strL4, sbU4.toString());
                }
                bool = bool2;
            }
        }
        Boolean bool3 = bool;
        if (bool3 != null) {
            return bool3.booleanValue();
        }
        return false;
    }

    public final sv2 b(String str, g3d g3dVar) {
        sv2 sv2VarA;
        synchronized (this.f) {
            sv2VarA = e77.a();
            f3d f3dVar = (f3d) this.g.get(str);
            if (f3dVar != null) {
                f3dVar.a().add(sv2VarA);
                if (g3dVar.compareTo(f3dVar.b()) > 0 && !this.h.contains(str)) {
                    this.i.remove(f3dVar);
                    f3dVar.e(g3dVar);
                    long j = this.j;
                    this.j = 1 + j;
                    f3dVar.f(j);
                    this.i.offer(f3dVar);
                }
            } else {
                long j2 = this.j;
                this.j = 1 + j2;
                f3d f3dVar2 = new f3d(str, g3dVar, j2);
                f3dVar2.a().add(sv2VarA);
                this.g.put(str, f3dVar2);
                this.i.offer(f3dVar2);
                this.k.j(woi.a);
            }
        }
        return sv2VarA;
    }

    public final Object c(String str, la3 la3Var) {
        z1d z1dVar = m4d.a;
        str.getClass();
        if (m4d.a.e(str)) {
            if (this.a.d(str)) {
                return Boolean.TRUE;
            }
            this.b.g(j4d.BLOB);
            return b(str, g3d.HIGH).C(la3Var);
        }
        Log.e("[Purchases] - ERROR", "Refusing to download remote config blob with malformed ref '" + str + "'.");
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0048 A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #2 {, blocks: (B:20:0x003e, B:22:0x0048), top: B:54:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5 A[LOOP:0: B:41:0x00af->B:43:0x00b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0038 -> B:18:0x003b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:33:0x0080
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void d(defpackage.la3 r9) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k3d.d(la3):void");
    }

    public final e3d e(String str, String str2, byte[] bArr) {
        z1d z1dVar = m4d.a;
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        bArrDigest.getClass();
        String strEncodeToString = Base64.encodeToString(Arrays.copyOf(bArrDigest, 24), 11);
        strEncodeToString.getClass();
        if (!strEncodeToString.equals(str)) {
            Log.e("[Purchases] - ERROR", bjb.q("Remote config blob '", str, "' from ", str2, " failed content-address verification."));
            return e3d.BLOB_UNAVAILABLE;
        }
        if (!this.a.u(str, bArr)) {
            return e3d.BLOB_UNAVAILABLE;
        }
        se8 se8Var = se8.VERBOSE;
        if (m23.a.compareTo(se8Var) <= 0) {
            String strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
            StringBuilder sbU = lra.u("Downloaded and stored remote config blob '", str, "' (");
            sbU.append(bArr.length);
            sbU.append(" bytes) from ");
            sbU.append(str2);
            sbU.append('.');
            Log.v(strL, sbU.toString());
        }
        return e3d.SUCCESS;
    }
}
