package defpackage;

import android.os.Process;
import android.util.Log;
import android.view.Menu;
import android.view.Window;
import android.widget.RemoteViews;
import j$.time.Month;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qqh {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;

    public static final tzk A(ij2 ij2Var, byte[] bArr) {
        int i = ij2Var.b - ij2Var.c;
        if (i > 0) {
            ds.r("Did not write as much data as expected.");
            return null;
        }
        if (i >= 0) {
            return new tzk(bArr);
        }
        ds.r("Wrote more data than expected.");
        return null;
    }

    public static /* synthetic */ boolean B(Unsafe unsafe, awk awkVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(awkVar, j, obj, obj2)) {
            if (unsafe.getObject(awkVar, j) != obj && unsafe.getObject(awkVar, j) != obj) {
                return false;
            }
        }
        return true;
    }

    public static String C(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length << 4));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(E(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(E(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String D(String str) {
        return str == null ? "" : str;
    }

    public static String E(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e2) {
            String strP = lra.p(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strP), (Throwable) e2);
            return bjb.q("<", strP, " threw ", e2.getClass().getName(), ">");
        }
    }

    public static final String a(k4k k4kVar) {
        String str;
        if (k4kVar != null && (str = k4kVar.a) != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                return "https://api.wetrakr.com/uploads/avatars/".concat(str);
            }
        }
        return null;
    }

    public static sra b() {
        q qVar = q.q;
        boolean z = qVar.b() && (dbg.P((CharSequence) qVar.a(), "md5") || dbg.P((CharSequence) qVar.a(), "sha-1"));
        if (!z) {
            return qVar;
        }
        StringBuilder sb = new StringBuilder();
        if (!z) {
            return new eqb(sb.toString());
        }
        if (dbg.P((CharSequence) qVar.a(), "md5")) {
            sb.append("md5=");
        } else {
            sb.append("sha1=");
        }
        int i = id1.c;
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e3 A[PHI: r6
      0x00e3: PHI (r6v32 int) = (r6v5 int), (r6v21 int), (r6v21 int), (r6v24 int), (r6v31 int), (r6v39 int), (r6v40 int) binds: [B:87:0x014e, B:60:0x00d8, B:62:0x00de, B:49:0x00b6, B:36:0x0082, B:27:0x0059, B:26:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e6 A[PHI: r6
      0x00e6: PHI (r6v35 int) = (r6v4 int), (r6v21 int), (r6v21 int), (r6v23 int), (r6v31 int), (r6v31 int), (r6v36 int), (r6v41 int) binds: [B:88:0x0153, B:56:0x00ce, B:58:0x00d4, B:50:0x00bb, B:34:0x007c, B:36:0x0082, B:28:0x0061, B:21:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    public static final String c(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = i;
        if (i6 < 0 || i2 > bArr.length || i6 > i2) {
            StringBuilder sb = new StringBuilder("size=");
            lra.B(sb, bArr.length, " beginIndex=", i6, " endIndex=");
            vbd.j(i2, sb);
            return null;
        }
        char[] cArr = new char[i2 - i6];
        int i7 = 0;
        while (i6 < i2) {
            byte b2 = bArr[i6];
            if (b2 >= 0) {
                int i8 = i7 + 1;
                cArr[i7] = (char) b2;
                i6++;
                while (i6 < i2) {
                    byte b3 = bArr[i6];
                    if (b3 < 0) {
                        break;
                    }
                    i6++;
                    cArr[i8] = (char) b3;
                    i8++;
                }
                i7 = i8;
            } else {
                if ((b2 >> 5) == -2) {
                    int i9 = i6 + 1;
                    if (i2 <= i9) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                    } else {
                        byte b4 = bArr[i9];
                        if ((b4 & 192) == 128) {
                            int i10 = (b4 ^ 3968) ^ (b2 << 6);
                            if (i10 < 128) {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                            } else {
                                cArr[i7] = (char) i10;
                                i3 = i7 + 1;
                            }
                            i5 = 2;
                            i6 += i5;
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                        }
                    }
                    i5 = 1;
                    i6 += i5;
                } else if ((b2 >> 4) == -2) {
                    int i11 = i6 + 2;
                    if (i2 <= i11) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                        int i12 = i6 + 1;
                        if (i2 <= i12 || (bArr[i12] & 192) != 128) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                    } else {
                        byte b5 = bArr[i6 + 1];
                        if ((b5 & 192) == 128) {
                            byte b6 = bArr[i11];
                            if ((b6 & 192) == 128) {
                                int i13 = ((b6 ^ (-123008)) ^ (b5 << 6)) ^ (b2 << 12);
                                if (i13 < 2048) {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                } else if (55296 > i13 || i13 >= 57344) {
                                    cArr[i7] = (char) i13;
                                    i3 = i7 + 1;
                                } else {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                }
                                i5 = 3;
                            } else {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                i5 = 2;
                            }
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                            i5 = 1;
                        }
                    }
                    i6 += i5;
                } else if ((b2 >> 3) == -2) {
                    int i14 = i6 + 3;
                    if (i2 <= i14) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                        int i15 = i6 + 1;
                        if (i2 <= i15 || (bArr[i15] & 192) != 128) {
                            i5 = 1;
                        } else {
                            int i16 = i6 + 2;
                            if (i2 <= i16 || (bArr[i16] & 192) != 128) {
                                i5 = 2;
                            } else {
                                i5 = 3;
                            }
                        }
                    } else {
                        byte b7 = bArr[i6 + 1];
                        if ((b7 & 192) == 128) {
                            byte b8 = bArr[i6 + 2];
                            if ((b8 & 192) == 128) {
                                byte b9 = bArr[i14];
                                if ((b9 & 192) == 128) {
                                    int i17 = (((b9 ^ 3678080) ^ (b8 << 6)) ^ (b7 << 12)) ^ (b2 << 18);
                                    if (i17 > 1114111) {
                                        i3 = i7 + 1;
                                        cArr[i7] = 65533;
                                    } else if ((55296 > i17 || i17 >= 57344) && i17 >= 65536) {
                                        if (i17 != 65533) {
                                            cArr[i7] = (char) ((i17 >>> 10) + 55232);
                                            i4 = i7 + 2;
                                            cArr[i7 + 1] = (char) ((i17 & 1023) + 56320);
                                        } else {
                                            cArr[i7] = 65533;
                                            i4 = i7 + 1;
                                        }
                                        i3 = i4;
                                    } else {
                                        i3 = i7 + 1;
                                        cArr[i7] = 65533;
                                    }
                                    i5 = 4;
                                } else {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                    i5 = 3;
                                }
                            } else {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                i5 = 2;
                            }
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                            i5 = 1;
                        }
                    }
                    i6 += i5;
                } else {
                    i3 = i7 + 1;
                    cArr[i7] = 65533;
                    i6++;
                }
                i7 = i3;
            }
        }
        return edg.r0(cArr, 0, i7);
    }

    public static final void d(hi2 hi2Var, String str, File file) throws Throwable {
        ztk ztkVarA;
        hi2Var.getClass();
        str.getClass();
        se8 se8Var = se8.VERBOSE;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Downloading paywall font from ".concat(str));
        }
        try {
            ztkVarA = hi2Var.a(5000, 5000, str);
            try {
                if (((HttpURLConnection) ztkVarA.t).getResponseCode() != 200) {
                    throw new IOException("HTTP " + ((HttpURLConnection) ztkVarA.t).getResponseCode() + " when downloading paywall font from " + str);
                }
                InputStream inputStreamZ = ztkVarA.z();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        tl8.j(inputStreamZ, fileOutputStream);
                        fileOutputStream.close();
                        inputStreamZ.close();
                        ztkVarA.u();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            nal.g(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        nal.g(inputStreamZ, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                if (ztkVarA != null) {
                    ztkVarA.u();
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            ztkVarA = null;
        }
    }

    public static final jw6 e() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.TouchApp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(9.0f, 11.24f);
        q6bVar.n(7.5f);
        q6bVar.d(9.0f, 6.12f, 10.12f, 5.0f, 11.5f, 5.0f);
        q6bVar.l(14.0f, 6.12f, 14.0f, 7.5f);
        q6bVar.o(3.74f);
        q6bVar.e(1.21f, -0.81f, 2.0f, -2.18f, 2.0f, -3.74f);
        q6bVar.d(16.0f, 5.01f, 13.99f, 3.0f, 11.5f, 3.0f);
        q6bVar.l(7.0f, 5.01f, 7.0f, 7.5f);
        q6bVar.d(7.0f, 9.06f, 7.79f, 10.43f, 9.0f, 11.24f);
        q6bVar.c();
        q6bVar.j(18.84f, 15.87f);
        q6bVar.i(-4.54f, -2.26f);
        q6bVar.e(-0.17f, -0.07f, -0.35f, -0.11f, -0.54f, -0.11f);
        q6bVar.f(13.0f);
        q6bVar.o(-6.0f);
        q6bVar.d(13.0f, 6.67f, 12.33f, 6.0f, 11.5f, 6.0f);
        q6bVar.l(10.0f, 6.67f, 10.0f, 7.5f);
        q6bVar.o(10.74f);
        q6bVar.e(-3.6f, -0.76f, -3.54f, -0.75f, -3.67f, -0.75f);
        q6bVar.e(-0.31f, 0.0f, -0.59f, 0.13f, -0.79f, 0.33f);
        q6bVar.i(-0.79f, 0.8f);
        q6bVar.i(4.94f, 4.94f);
        q6bVar.d(9.96f, 23.83f, 10.34f, 24.0f, 10.75f, 24.0f);
        q6bVar.g(6.79f);
        q6bVar.e(0.75f, 0.0f, 1.33f, -0.55f, 1.44f, -1.28f);
        q6bVar.i(0.75f, -5.27f);
        q6bVar.e(0.01f, -0.07f, 0.02f, -0.14f, 0.02f, -0.2f);
        q6bVar.d(19.75f, 16.63f, 19.37f, 16.09f, 18.84f, 15.87f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 f() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Tv", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(21.0f, 3.0f, 3.0f, 3.0f);
        q6bVarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarE.o(12.0f);
        q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarE.g(5.0f);
        q6bVarE.o(2.0f);
        q6bVarE.g(8.0f);
        q6bVarE.o(-2.0f);
        q6bVarE.g(5.0f);
        q6bVarE.e(1.1f, 0.0f, 1.99f, -0.9f, 1.99f, -2.0f);
        q6bVarE.h(23.0f, 5.0f);
        q6bVarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        lra.y(q6bVarE, 21.0f, 17.0f, 3.0f, 17.0f);
        tb2.C(q6bVarE, 3.0f, 5.0f, 18.0f, 12.0f);
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final euh g(ddj ddjVar) {
        String str;
        naj najVar = ddjVar.v;
        euh euhVar = null;
        if (najVar != null) {
            String str2 = najVar.a;
            if ((!e77.i(str2, "gif") && !e77.i(str2, "image")) || (str = najVar.b) == null || xcg.X0(str)) {
                najVar = null;
            }
            if (najVar != null) {
                String strConcat = najVar.b;
                strConcat.getClass();
                if (edg.E0(strConcat, "/", false)) {
                    strConcat = "https://api.wetrakr.com".concat(strConcat);
                }
                euhVar = new euh(najVar.d, najVar.e, strConcat);
            }
        }
        return euhVar;
    }

    public static final int h(RemoteViews remoteViews, xgi xgiVar, int i, int i2, Integer num) {
        int iIntValue;
        if (i == -1) {
            ds.i("viewStubId must not be View.NO_ID");
            return 0;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int iIncrementAndGet = xgiVar.g.incrementAndGet();
            if (iIncrementAndGet >= hv5.j) {
                ds.r("There are too many views");
                return 0;
            }
            iIntValue = iIncrementAndGet + hv5.i;
        }
        if (iIntValue != -1) {
            remoteViews.getClass();
            remoteViews.setInt(i, "setInflatedId", iIntValue);
        }
        if (i2 != 0) {
            remoteViews.getClass();
            remoteViews.setInt(i, "setLayoutResource", i2);
        }
        remoteViews.setViewVisibility(i, 0);
        return iIntValue;
    }

    public static boolean i(byte b2) {
        return b2 > -65;
    }

    public static final boolean j(pli pliVar) {
        pliVar.getClass();
        String str = pliVar.q;
        return str.equals("https") || str.equals("wss");
    }

    public static final boolean k(ddj ddjVar) {
        afj afjVar;
        ndj ndjVar;
        ddjVar.getClass();
        kdj kdjVar = ddjVar.l;
        if (kdjVar == null || (afjVar = kdjVar.b) == null || (ndjVar = afjVar.a) == null) {
            return false;
        }
        return e77.i(ndjVar.a, Boolean.TRUE);
    }

    public static mx6 l(ArrayList arrayList, dgk dgkVar, dgk dgkVar2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dgk dgkVarL = nsh.l(((wu3) obj).a);
            Object arrayList2 = linkedHashMap.get(dgkVarL);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(dgkVarL, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        mgk mgkVar = new mgk(dgkVar, dgkVar2);
        ArrayList arrayList3 = new ArrayList(rl2.t0(mgkVar, 10));
        Iterator it = mgkVar.iterator();
        while (true) {
            ja8 ja8Var = (ja8) it;
            if (!ja8Var.t.t) {
                return ayc.h0(arrayList3);
            }
            dgk dgkVar3 = (dgk) ja8Var.next();
            int year = dgkVar3.q.getYear();
            Month month = dgkVar3.q.getMonth();
            month.getClass();
            Integer numValueOf = Integer.valueOf(gk7.x(ez1.Y(month)));
            List list = (List) linkedHashMap.get(dgkVar3);
            if (list == null) {
                list = mp4.q;
            }
            arrayList3.add(x(year, numValueOf, list));
        }
    }

    public static void m(Window.Callback callback, List list, Menu menu, int i) {
        callback.onProvideKeyboardShortcuts(list, menu, i);
    }

    public static final x1j n(x1j x1jVar) {
        return x1j.a(x1jVar, "local_r_".concat(xcg.f1(x1jVar.b, "local_u_")), 0L, 16252925);
    }

    public static final s25 o(lxh lxhVar) {
        Double d2;
        Integer num;
        Integer num2;
        String str;
        Double d3;
        Integer num3;
        Double d4;
        Integer num4;
        Integer num5;
        String str2;
        Double d5;
        Integer num6;
        lxhVar.getClass();
        vci vciVar = lxhVar.g;
        vci vciVar2 = lxhVar.f;
        e8i e8iVar = lxhVar.e;
        i1i i1iVar = lxhVar.d;
        vci vciVar3 = lxhVar.c;
        vci vciVar4 = lxhVar.b;
        if (vciVar4 == null && vciVar3 == null && i1iVar == null && e8iVar == null && vciVar2 == null && vciVar == null) {
            return null;
        }
        if (vciVar3 != null) {
            Double d6 = vciVar3.a;
            num = vciVar3.b;
            d2 = d6;
        } else {
            d2 = null;
            num = null;
        }
        Integer num7 = i1iVar != null ? i1iVar.a : null;
        if (e8iVar != null) {
            num2 = e8iVar.a;
            str = e8iVar.b;
        } else {
            num2 = null;
            str = null;
        }
        if (vciVar4 != null) {
            Double d7 = vciVar4.a;
            num3 = vciVar4.b;
            d3 = d7;
        } else {
            d3 = null;
            num3 = null;
        }
        if (vciVar != null) {
            d4 = vciVar.a;
            num4 = vciVar.b;
        } else {
            d4 = null;
            num4 = null;
        }
        if (e8iVar != null) {
            num5 = e8iVar.c;
            str2 = e8iVar.d;
        } else {
            num5 = null;
            str2 = null;
        }
        if (vciVar2 != null) {
            Double d8 = vciVar2.a;
            num6 = vciVar2.b;
            d5 = d8;
        } else {
            d5 = null;
            num6 = null;
        }
        return new s25(d2, num7, num2, d3, d4, null, num5, null, null, d5, num, num3, num4, num6, str, str2, 416);
    }

    public static final sk5 p(yjj yjjVar, boolean z) {
        sui suiVarS;
        yjjVar.getClass();
        Long l = yjjVar.a;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        w4k w4kVar = z ? yjjVar.d : yjjVar.c;
        if (w4kVar == null || (suiVarS = s(w4kVar)) == null) {
            return null;
        }
        String str = yjjVar.e;
        if (str == null) {
            str = "";
        }
        return new sk5(jLongValue, str, suiVarS);
    }

    public static final kf9 q(lxh lxhVar) {
        lxhVar.getClass();
        j7i j7iVar = lxhVar.a;
        if (j7iVar == null) {
            j7iVar = new j7i();
        }
        double d2 = j7iVar.a;
        int i = j7iVar.b;
        Map map = j7iVar.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Integer numH0 = edg.H0((String) entry.getKey());
            linkedHashMap.put(Integer.valueOf(numH0 != null ? numH0.intValue() : 0), entry.getValue());
        }
        return new kf9(d2, i, ayc.l0(linkedHashMap), o(lxhVar));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    public static final sui r(h4k h4kVar) {
        String strValueOf;
        String str;
        String str2;
        h4kVar.getClass();
        Long l = h4kVar.a;
        if (l == null || (strValueOf = String.valueOf(l.longValue())) == null) {
            return null;
        }
        String str3 = h4kVar.c;
        if (str3 == null) {
            str = strValueOf;
        } else {
            if (xcg.X0(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                str = str3;
            } else {
                str = strValueOf;
            }
        }
        String str4 = h4kVar.b;
        if (str4 == null) {
            str2 = str;
        } else {
            if (xcg.X0(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                str2 = str4;
            } else {
                str2 = str;
            }
        }
        String str5 = h4kVar.d;
        return new sui(str, str2, (str5 == null || xcg.X0(str5)) ? null : str5, strValueOf, false, e77.i(h4kVar.e, "vip"), null, null, null, null, false, 32720);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public static final sui s(w4k w4kVar) {
        String strValueOf;
        String str;
        String str2;
        String str3;
        String str4;
        n4k n4kVar = w4kVar.b;
        Long l = w4kVar.a;
        if (l == null || (strValueOf = String.valueOf(l.longValue())) == null) {
            return null;
        }
        if (n4kVar == null || (str4 = n4kVar.a) == null) {
            str = strValueOf;
        } else {
            if (xcg.X0(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                str = str4;
            } else {
                str = strValueOf;
            }
        }
        if (n4kVar == null || (str3 = n4kVar.b) == null) {
            str2 = str;
        } else {
            String str5 = xcg.X0(str3) ? null : str3;
            if (str5 != null) {
                str2 = str5;
            } else {
                str2 = str;
            }
        }
        return new sui(str, str2, a(w4kVar.c), strValueOf, false, e77.i(w4kVar.d, "vip"), null, null, null, null, false, 32720);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d A[PHI: r14
      0x004d: PHI (r14v1 java.lang.Integer) = (r14v0 java.lang.Integer), (r14v5 java.lang.Integer) binds: [B:16:0x003f, B:22:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    public static final yth t(ddj ddjVar, Long l) {
        long jLongValue;
        int iIntValue;
        gdj gdjVar;
        oei oeiVar;
        String str;
        uei ueiVar;
        String str2;
        String str3;
        gdj gdjVar2;
        ddjVar.getClass();
        kdj kdjVar = ddjVar.l;
        Long l2 = ddjVar.a;
        if (l2 == null) {
            return null;
        }
        long jLongValue2 = l2.longValue();
        String str4 = ddjVar.c;
        String str5 = str4 == null ? "" : str4;
        Boolean bool = ddjVar.e;
        Boolean bool2 = Boolean.TRUE;
        boolean zI = e77.i(bool, bool2);
        boolean zI2 = e77.i(ddjVar.f, bool2);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            Long l3 = ddjVar.h;
            jLongValue = l3 != null ? l3.longValue() : 0L;
        }
        String str6 = ddjVar.n;
        String str7 = ddjVar.o;
        Integer num = ddjVar.j;
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            num = (kdjVar == null || (gdjVar2 = kdjVar.a) == null) ? null : gdjVar2.b;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        }
        Integer num2 = ddjVar.i;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            Integer num3 = (kdjVar == null || (gdjVar = kdjVar.a) == null) ? null : gdjVar.a;
            if (num3 != null) {
                iIntValue2 = num3.intValue();
            }
        }
        Double d2 = ddjVar.k;
        Integer numValueOf = d2 != null ? Integer.valueOf(ul8.Q(d2.doubleValue())) : null;
        String str8 = ddjVar.d;
        Integer num4 = numValueOf;
        w4k w4kVar = ddjVar.m;
        if (w4kVar != null) {
            n4k n4kVar = w4kVar.b;
            Long l4 = w4kVar.a;
            String strValueOf = l4 != null ? String.valueOf(l4.longValue()) : null;
            if (n4kVar != null && (str3 = n4kVar.a) != null) {
                if (xcg.X0(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    str = str3;
                } else if (strValueOf == null) {
                    str = "";
                } else {
                    str = strValueOf;
                }
            } else if (strValueOf == null) {
                str = "";
            } else {
                str = strValueOf;
            }
            String str9 = (n4kVar == null || (str2 = n4kVar.b) == null || xcg.X0(str2)) ? null : str2;
            boolean zI3 = e77.i(w4kVar.d, "vip");
            rei reiVar = new rei(strValueOf);
            String strA = a(w4kVar.c);
            if (strA != null) {
                Map mapSingletonMap = Collections.singletonMap("full", strA);
                mapSingletonMap.getClass();
                ueiVar = new uei(mapSingletonMap);
            } else {
                ueiVar = null;
            }
            oeiVar = new oei(str, str9, zI3, reiVar, ueiVar, 130662);
        } else {
            oeiVar = null;
        }
        euh euhVarG = g(ddjVar);
        boolean zI4 = e77.i(ddjVar.g, bool2);
        String str10 = ddjVar.x;
        return new yth(jLongValue2, str5, zI, zI2, jLongValue, str6, str7, iIntValue, iIntValue2, num4, str8, oeiVar, euhVarG, zI4, (str10 == null || xcg.X0(str10)) ? null : str10, 2048);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012c  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3 A[PHI: r4
      0x00a3: PHI (r4v11 java.lang.Integer) = (r4v10 java.lang.Integer), (r4v15 java.lang.Integer) binds: [B:44:0x0094, B:50:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    public static final qti v(ddj ddjVar) {
        qdj qdjVar;
        int iIntValue;
        gdj gdjVar;
        String str;
        String str2;
        String strConcat;
        Long l;
        String str3;
        Integer num;
        vkj vkjVar;
        String str4;
        gdj gdjVar2;
        ddjVar.getClass();
        kdj kdjVar = ddjVar.l;
        qdj qdjVar2 = ddjVar.t;
        qdj qdjVar3 = ddjVar.u;
        qdj qdjVar4 = ddjVar.q;
        qdj qdjVar5 = ddjVar.r;
        qdj qdjVar6 = ddjVar.s;
        Long l2 = ddjVar.a;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            String str5 = ddjVar.b;
            if (str5 == null) {
                return null;
            }
            qdj qdjVar7 = ddjVar.p;
            qdj qdjVar8 = qdjVar7 == null ? qdjVar4 : qdjVar7;
            if (qdjVar5 == null || (qdjVar = qdjVar5.i) == null) {
                qdjVar = qdjVar6 != null ? qdjVar6.i : null;
            }
            if (qdjVar7 != null) {
                qdjVar4 = qdjVar7;
            } else if (qdjVar4 == null) {
                if (qdjVar5 != null) {
                    qdjVar4 = qdjVar5;
                } else if (qdjVar6 == null) {
                    qdjVar4 = qdjVar3 == null ? qdjVar2 : qdjVar3;
                } else {
                    qdjVar4 = qdjVar6;
                }
            }
            Long l3 = qdjVar4 != null ? qdjVar4.a : null;
            if (l3 != null) {
                long jLongValue2 = l3.longValue();
                Long l4 = ddjVar.h;
                long jLongValue3 = l4 != null ? l4.longValue() : 0L;
                String str6 = ddjVar.c;
                if (str6 == null) {
                    str6 = "";
                }
                Boolean bool = ddjVar.e;
                String str7 = str6;
                Boolean bool2 = Boolean.TRUE;
                boolean zI = e77.i(bool, bool2);
                boolean zI2 = e77.i(ddjVar.f, bool2);
                Double d2 = ddjVar.k;
                Integer numValueOf = d2 != null ? Integer.valueOf(ul8.Q(d2.doubleValue())) : null;
                Integer num2 = ddjVar.i;
                int iIntValue2 = 0;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    num2 = (kdjVar == null || (gdjVar2 = kdjVar.a) == null) ? null : gdjVar2.a;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                }
                Integer num3 = ddjVar.j;
                if (num3 != null) {
                    iIntValue2 = num3.intValue();
                } else {
                    Integer num4 = (kdjVar == null || (gdjVar = kdjVar.a) == null) ? null : gdjVar.b;
                    if (num4 != null) {
                        iIntValue2 = num4.intValue();
                    }
                }
                String str8 = ddjVar.n;
                String str9 = str8 != null ? str8 : "";
                if (qdjVar8 == null || (str = qdjVar8.c) == null) {
                    str = qdjVar3 != null ? qdjVar3.d : null;
                    if (str == null) {
                        str = qdjVar2 != null ? qdjVar2.d : null;
                        if (str == null) {
                            str = qdjVar != null ? qdjVar.c : null;
                        }
                    }
                }
                Integer numG0 = (qdjVar8 == null || (str4 = qdjVar8.f) == null) ? null : edg.G0(10, xcg.x1(4, str4));
                if (qdjVar8 == null || (str2 = qdjVar8.e) == null) {
                    str2 = qdjVar5 != null ? qdjVar5.e : null;
                    if (str2 == null) {
                        str2 = qdjVar != null ? qdjVar.e : null;
                    }
                }
                if (str2 == null) {
                    strConcat = null;
                } else {
                    if (xcg.X0(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        strConcat = "https://image.tmdb.org/t/p/w500".concat(str2);
                    } else {
                        strConcat = null;
                    }
                }
                if (qdjVar8 == null) {
                    qdjVar8 = qdjVar;
                }
                Integer num5 = (qdjVar8 == null || (vkjVar = qdjVar8.b) == null) ? null : vkjVar.a;
                if (qdjVar != null) {
                    l = qdjVar.a;
                    str3 = qdjVar.c;
                } else {
                    l = null;
                    str3 = null;
                }
                if (qdjVar5 != null && (num = qdjVar5.g) != null) {
                    num = num;
                } else if (qdjVar6 != null) {
                    Integer num6 = qdjVar6.h;
                    num = num6;
                } else {
                    num = null;
                }
                return new qti(jLongValue, jLongValue3, str7, zI, zI2, numValueOf, iIntValue, iIntValue2, str9, str5, jLongValue2, str, numG0, strConcat, num5, l, str3, num, qdjVar6 != null ? qdjVar6.g : null, qdjVar6 != null ? qdjVar6.c : null, null, null, ddjVar.d, g(ddjVar));
            }
        }
        return null;
    }

    public static final rti w(ddj ddjVar) {
        String str;
        Integer num;
        Integer num2;
        ddjVar.getClass();
        qti qtiVarV = v(ddjVar);
        if (qtiVarV == null) {
            return null;
        }
        if (xcg.X0(qtiVarV.i)) {
            qtiVarV = null;
        }
        if (qtiVarV == null) {
            return null;
        }
        long j = qtiVarV.a;
        long j2 = qtiVarV.b;
        String str2 = qtiVarV.c;
        boolean z = qtiVarV.d;
        boolean z2 = qtiVarV.e;
        Integer num3 = qtiVarV.f;
        int i = qtiVarV.g;
        int i2 = qtiVarV.h;
        String str3 = qtiVarV.w;
        String str4 = qtiVarV.i;
        String str5 = ddjVar.o;
        String str6 = str5 == null ? str4 : str5;
        String str7 = qtiVarV.j;
        long j3 = qtiVarV.k;
        String str8 = qtiVarV.l;
        Integer num4 = qtiVarV.m;
        Long l = qtiVarV.p;
        String str9 = qtiVarV.q;
        Integer num5 = qtiVarV.r;
        Integer num6 = qtiVarV.s;
        String str10 = qtiVarV.t;
        String str11 = qtiVarV.n;
        Integer num7 = qtiVarV.o;
        euh euhVar = qtiVarV.x;
        if (euhVar != null) {
            String str12 = euhVar.a;
            Integer num8 = euhVar.b;
            num2 = euhVar.c;
            num = num8;
            str = str12;
        } else {
            str = null;
            num = null;
            num2 = null;
        }
        return new rti(j, j2, str2, z, z2, num3, i, i2, str3, str4, str6, str7, j3, str8, num4, num7, l, str9, num5, num6, str10, null, null, str11, str, num, num2, 6291456);
    }

    public static gcb x(int i, Integer num, List list) {
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((wu3) it.next()).b;
        }
        Iterator it2 = list.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            i3 += ((wu3) it2.next()).c;
        }
        Iterator it3 = list.iterator();
        int i4 = 0;
        while (it3.hasNext()) {
            i4 += ((wu3) it3.next()).d;
        }
        Iterator it4 = list.iterator();
        int i5 = 0;
        while (it4.hasNext()) {
            i5 += ((wu3) it4.next()).e;
        }
        return new gcb(i, num, i2, i3, i4, i5);
    }

    public static int y(int i) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            if (i4 == i) {
                return i3;
            }
        }
        return 1;
    }

    public static Object z(rqh... rqhVarArr) {
        int length = rqhVarArr.length;
        Class[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        if (rqhVarArr.length <= 0) {
            return Process.class.getDeclaredMethod("isIsolated", clsArr).invoke(null, objArr);
        }
        rqh rqhVar = rqhVarArr[0];
        throw null;
    }
}
