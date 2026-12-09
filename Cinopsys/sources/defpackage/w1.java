package defpackage;

import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Typeface;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public final class w1 implements a1g, h27, xq2, xzc, dd0 {
    public static w1 w;
    public final /* synthetic */ byte q;
    public Object t;
    public Object u;
    public Object v;

    public w1(byte b) {
        this.q = b;
        switch (b) {
            case 4:
                this((Object) new long[10], (Object) new long[10], (Object) new long[10], (byte) 4);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                this.t = new LinkedHashMap();
                this.u = new LinkedHashMap();
                this.v = new LinkedHashMap();
                break;
            case 27:
                this.t = new jkk("", 0L, null);
                this.u = new jkk("", 0L, null);
                this.v = new ArrayList();
                break;
            default:
                n2h n2hVar = new n2h();
                n2hVar.a = Float.NaN;
                this.t = n2hVar;
                this.u = new xu3();
                break;
        }
    }

    public static String K(String str, HashMap map) {
        StringBuilder sb = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        String string = sb.toString();
        if (string.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return lra.p(str, "?", string);
        }
        if (!str.endsWith("&")) {
            string = "&".concat(string);
        }
        return str.concat(string);
    }

    public static w1 U(Context context) {
        w1 w1Var = w;
        if (w1Var != null) {
            return w1Var;
        }
        Context applicationContext = context.getApplicationContext();
        w1 w1Var2 = new w1(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        w = w1Var2;
        return w1Var2;
    }

    @Override // defpackage.xq2
    public final Object A(mr2 mr2Var, ja3 ja3Var) {
        return ((xq2) this.t).A(mr2Var, ja3Var);
    }

    @Override // defpackage.xq2
    public final Set B() {
        return ((xq2) this.t).B();
    }

    @Override // defpackage.dd0
    public final void C(ut5 ut5Var, Object obj) {
        ((z2a) this.t).a(7);
        p3a p3aVar = (p3a) this.u;
        p3aVar.b(ut5Var);
        p3aVar.b(obj);
    }

    @Override // defpackage.a1g
    public final ssf D() {
        return (zz4) this.t;
    }

    @Override // defpackage.xq2
    public final boolean E() {
        return ((xq2) this.t).E();
    }

    @Override // defpackage.xzc
    public final void F(ujc ujcVar) {
        ujcVar.getClass();
        vkc vkcVar = (vkc) this.t;
        m64 m64Var = vkcVar.C;
        wjc wjcVar = ujcVar.q;
        Integer numValueOf = Integer.valueOf(wjcVar.a());
        String strB = wjcVar.b();
        xw2 xw2Var = uk4.t;
        Date date = (Date) this.u;
        vkcVar.D.getClass();
        m64Var.e(numValueOf, strB, v7h.L(date, new Date()));
        ((pq6) this.v).F(ujcVar);
    }

    public final uo0 G() {
        String str;
        String str2;
        String str3 = (String) this.t;
        if (str3 != null && (str = (String) this.u) != null && (str2 = (String) this.v) != null) {
            return new uo0(str3, str, str2);
        }
        StringBuilder sb = new StringBuilder();
        if (((String) this.t) == null) {
            sb.append(" arch");
        }
        if (((String) this.u) == null) {
            sb.append(" libraryName");
        }
        if (((String) this.v) == null) {
            sb.append(" buildId");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }

    @Override // defpackage.xq2
    public final boolean H() {
        return ((xq2) this.t).H();
    }

    @Override // defpackage.xq2
    public final rg5 I() {
        return ((xq2) this.t).I();
    }

    @Override // defpackage.xq2
    public final Object J(yth ythVar, String str, boolean z, ii iiVar) {
        return ((xq2) this.t).J(ythVar, str, z, iiVar);
    }

    public final tp6 L() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        ai2.r();
        InputStream inputStream = null;
        String string = null;
        inputStream = null;
        try {
            String strK = K((String) this.t, (HashMap) this.u);
            String strConcat = "GET Request URL: ".concat(strK);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strConcat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(strK).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : ((HashMap) this.v).entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[8192];
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            int i = bufferedReader.read(cArr);
                            if (i == -1) {
                                break;
                            }
                            sb.append(cArr, 0, i);
                        }
                        string = sb.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new tp6(responseCode, string);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final amb M() {
        return (amb) this.v;
    }

    public final wr4 N() {
        return (wr4) this.u;
    }

    @Override // defpackage.xq2
    public final Object O(yth ythVar, String str, boolean z, ojg ojgVar) {
        return ((xq2) this.t).O(ythVar, str, z, ojgVar);
    }

    @Override // defpackage.xq2
    public final Object P(mr2 mr2Var, long j, iyc iycVar, ja3 ja3Var) {
        return ((xq2) this.t).P(mr2Var, j, iycVar, ja3Var);
    }

    @Override // defpackage.xq2
    public final rg5 Q() {
        return ((xq2) this.t).Q();
    }

    public final LinkedHashMap R() {
        return (LinkedHashMap) this.u;
    }

    public final h15 S() {
        return (h15) this.v;
    }

    @Override // defpackage.xq2
    public final Object T(yth ythVar, String str, boolean z, euh euhVar, ja3 ja3Var) {
        return ((xq2) this.t).T(ythVar, str, z, euhVar, ja3Var);
    }

    public final LinkedHashMap V() {
        return (LinkedHashMap) this.v;
    }

    public final LinkedHashMap W() {
        return (LinkedHashMap) this.t;
    }

    @Override // defpackage.xq2
    public final boolean X() {
        return ((xq2) this.t).X();
    }

    @Override // defpackage.xq2
    public final boolean Y() {
        return ((xq2) this.t).Y();
    }

    @Override // defpackage.xq2
    public final Object Z(mr2 mr2Var, long j, ja3 ja3Var) {
        return ((xq2) this.t).Z(mr2Var, j, ja3Var);
    }

    @Override // defpackage.dd0
    public final void a(int i, Object obj) {
        z2a z2aVar = (z2a) this.t;
        z2aVar.a(5);
        z2aVar.a(i);
        ((p3a) this.u).b(obj);
    }

    public final List a0() {
        return (ArrayList) this.t;
    }

    @Override // defpackage.dd0
    public final void b(Object obj) {
        ((z2a) this.t).a(1);
        ((p3a) this.u).b(obj);
    }

    @Override // defpackage.xq2
    public final Object b0(yth ythVar, ja3 ja3Var) {
        return ((xq2) this.t).b0(ythVar, ja3Var);
    }

    @Override // defpackage.a1g
    public final l1g c() {
        return (a05) this.u;
    }

    @Override // defpackage.xq2
    public final int c0() {
        return ((xq2) this.t).c0();
    }

    @Override // defpackage.a1g
    public final void cancel() {
        ((d05) ((b05) this.v).e).cancel();
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        switch (this.q) {
            case 27:
                w1 w1Var = new w1(((jkk) this.t).clone());
                ArrayList arrayList = (ArrayList) this.v;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ArrayList) w1Var.v).add(((jkk) obj).clone());
                }
                return w1Var;
            default:
                return super.clone();
        }
    }

    @Override // defpackage.xq2
    public final Object d(mr2 mr2Var, String str, boolean z, euh euhVar, ja3 ja3Var) {
        return ((xq2) this.t).d(mr2Var, str, z, euhVar, ja3Var);
    }

    @Override // defpackage.xq2
    public final boolean d0() {
        return ((xq2) this.t).d0();
    }

    @Override // defpackage.dd0
    public final void e() {
        ((z2a) this.t).a(8);
    }

    public final ipe e0() {
        return (ipe) this.t;
    }

    @Override // defpackage.xq2
    public final Object f(yth ythVar, String str, boolean z, euh euhVar, ii iiVar) {
        return ((xq2) this.t).f(ythVar, str, z, euhVar, iiVar);
    }

    public final Typeface f0() {
        Object obj = this.v;
        obj.getClass();
        return (Typeface) obj;
    }

    @Override // defpackage.dd0
    public final void g(int i, int i2, int i3) {
        z2a z2aVar = (z2a) this.t;
        z2aVar.a(3);
        z2aVar.a(i);
        z2aVar.a(i2);
        z2aVar.a(i3);
    }

    public final void g0(String str, String str2) {
        ((HashMap) this.v).put(str, str2);
    }

    @Override // defpackage.dd0
    public final void h(int i, int i2) {
        z2a z2aVar = (z2a) this.t;
        z2aVar.a(2);
        z2aVar.a(i);
        z2aVar.a(i2);
    }

    public final void h0(wp6 wp6Var) throws g46 {
        w1 w1Var = (w1) this.t;
        if (w1Var != null) {
            w1Var.h0(wp6Var);
        }
        if (!dr4.N(wp6Var.f) && ((hp6) this.u).t) {
            throw ((sj4) this.v).h(wp6Var);
        }
    }

    @Override // defpackage.xq2
    public final Object i(mr2 mr2Var, String str, boolean z, ii iiVar) {
        return ((xq2) this.t).i(mr2Var, str, z, iiVar);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:39:0x0108  */
    /* JADX WARN: Code duplicated, block: B:41:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0124  */
    /* JADX WARN: Code duplicated, block: B:43:0x012f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0132  */
    /* JADX WARN: Code duplicated, block: B:49:0x015b  */
    /* JADX WARN: Code duplicated, block: B:52:0x016f  */
    /* JADX WARN: Code duplicated, block: B:56:0x017f  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:72:0x0212  */
    /* JADX WARN: Code duplicated, block: B:74:0x0216  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public final Object i0(List list, boolean z, la3 la3Var) {
        jr4 jr4Var;
        List list2;
        boolean z2;
        Map map;
        Map map2;
        Object objM0;
        Map map3;
        Map map4;
        List list3;
        int iQ;
        LinkedHashMap linkedHashMap;
        jc3 jc3Var;
        Map map5;
        Map map6;
        List<src> list4;
        LinkedHashMap linkedHashMap2;
        Integer num;
        Double dValueOf;
        int iQ2;
        LinkedHashMap linkedHashMap3;
        ArrayList arrayList;
        src srcVarK;
        Integer num2;
        Double dValueOf2;
        List list5 = list;
        boolean z3 = z;
        lxc lxcVar = (lxc) this.t;
        wv0 wv0Var = lxcVar.a;
        if (la3Var instanceof jr4) {
            jr4Var = (jr4) la3Var;
            int i = jr4Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                jr4Var.C = i - Integer.MIN_VALUE;
            } else {
                jr4Var = new jr4(this, la3Var);
            }
        } else {
            jr4Var = new jr4(this, la3Var);
        }
        Object objV = jr4Var.A;
        int i2 = jr4Var.C;
        byte b = 7;
        byte b2 = 0;
        byte b3 = 1;
        ja3 ja3Var = null;
        jc3 jc3Var2 = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            if (z3 || list5.isEmpty()) {
                return list5;
            }
            f42 f42VarB = di5.b(new ba0(wv0Var, b), new hwc(ja3Var, lxcVar, b2));
            jr4Var.v = list5;
            jr4Var.z = z3;
            jr4Var.C = 1;
            objV = bf3.v(f42VarB, jr4Var);
            if (objV != jc3Var2) {
            }
            return jc3Var2;
        }
        if (i2 == 1) {
            boolean z4 = jr4Var.z;
            List list6 = jr4Var.v;
            d26.N(objV);
            z3 = z4;
            list5 = list6;
        } else {
            if (i2 == 2) {
                z2 = jr4Var.z;
                map = jr4Var.w;
                list2 = jr4Var.v;
                d26.N(objV);
                map2 = (Map) objV;
                rud rudVar = (rud) this.u;
                jr4Var.v = list2;
                jr4Var.w = map;
                jr4Var.x = map2;
                jr4Var.z = z2;
                jr4Var.C = 3;
                objM0 = leg.M0(jr4Var, new fv9(ja3Var, (byte) 20), rudVar.a, true, false);
                if (objM0 != jc3Var2) {
                    List list7 = list2;
                    map3 = map;
                    map4 = map2;
                    objV = objM0;
                    list3 = list7;
                    Iterable<xzd> iterable = (Iterable) objV;
                    iQ = kk8.Q(rl2.t0(iterable, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iQ);
                    for (xzd xzdVar : iterable) {
                        k3b k3bVar = new k3b(xzdVar.b, new Integer(xzdVar.c));
                        num = xzdVar.k;
                        dValueOf = xzdVar.l;
                        if (dValueOf == null) {
                            if (num != null) {
                                dValueOf = Double.valueOf(num.intValue());
                            } else {
                                dValueOf = null;
                            }
                        }
                        linkedHashMap.put(k3bVar, dValueOf);
                        jc3Var2 = jc3Var2;
                    }
                    jc3Var = jc3Var2;
                    wu4 wu4Var = (wu4) this.v;
                    jr4Var.v = list3;
                    jr4Var.w = map3;
                    jr4Var.x = map4;
                    jr4Var.y = linkedHashMap;
                    jr4Var.z = z2;
                    jr4Var.C = 4;
                    objV = leg.M0(jr4Var, new xc(ja3Var, (byte) 19), wu4Var.a, true, false);
                    if (objV == jc3Var) {
                        return jc3Var;
                    }
                    map5 = map4;
                    map6 = map3;
                    list4 = list3;
                    linkedHashMap2 = linkedHashMap;
                }
                return jc3Var2;
            }
            if (i2 == 3) {
                z2 = jr4Var.z;
                map4 = jr4Var.x;
                map3 = jr4Var.w;
                list3 = jr4Var.v;
                d26.N(objV);
                Iterable<xzd> iterable2 = (Iterable) objV;
                iQ = kk8.Q(rl2.t0(iterable2, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                linkedHashMap = new LinkedHashMap(iQ);
                while (r3.hasNext()) {
                    k3b k3bVar2 = new k3b(xzdVar.b, new Integer(xzdVar.c));
                    num = xzdVar.k;
                    dValueOf = xzdVar.l;
                    if (dValueOf == null) {
                        if (num != null) {
                            dValueOf = Double.valueOf(num.intValue());
                        } else {
                            dValueOf = null;
                        }
                    }
                    linkedHashMap.put(k3bVar2, dValueOf);
                    jc3Var2 = jc3Var2;
                }
                jc3Var = jc3Var2;
                wu4 wu4Var2 = (wu4) this.v;
                jr4Var.v = list3;
                jr4Var.w = map3;
                jr4Var.x = map4;
                jr4Var.y = linkedHashMap;
                jr4Var.z = z2;
                jr4Var.C = 4;
                objV = leg.M0(jr4Var, new xc(ja3Var, (byte) 19), wu4Var2.a, true, false);
                if (objV == jc3Var) {
                    return jc3Var;
                }
                map5 = map4;
                map6 = map3;
                list4 = list3;
                linkedHashMap2 = linkedHashMap;
            } else {
                if (i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                linkedHashMap2 = jr4Var.y;
                map5 = jr4Var.x;
                map6 = jr4Var.w;
                list4 = jr4Var.v;
                d26.N(objV);
            }
        }
        Iterable<cw4> iterable3 = (Iterable) objV;
        iQ2 = kk8.Q(rl2.t0(iterable3, 10));
        if (iQ2 < 16) {
            iQ2 = 16;
        }
        linkedHashMap3 = new LinkedHashMap(iQ2);
        for (cw4 cw4Var : iterable3) {
            iji ijiVar = new iji(cw4Var.a, new Integer(cw4Var.b), new Integer(cw4Var.c));
            num2 = new Integer(cw4Var.d);
            dValueOf2 = cw4Var.e;
            if (dValueOf2 == null) {
                dValueOf2 = Double.valueOf(num2.intValue());
            }
            linkedHashMap3.put(ijiVar, dValueOf2);
        }
        arrayList = new ArrayList(rl2.t0(list4, 10));
        for (src srcVar : list4) {
            if (srcVar instanceof orc) {
                orc orcVar = (orc) srcVar;
                srcVarK = orc.k(orcVar, (Double) map6.get(orcVar.c));
            } else if (srcVar instanceof qrc) {
                qrc qrcVar = (qrc) srcVar;
                srcVarK = qrc.k(qrcVar, (Double) map5.get(qrcVar.c));
            } else if (srcVar instanceof prc) {
                prc prcVar = (prc) srcVar;
                srcVarK = prc.k(prcVar, (Double) linkedHashMap2.get(new k3b(prcVar.c, new Integer(prcVar.d))));
            } else {
                if (srcVar instanceof nrc) {
                    qp3.c();
                    return null;
                }
                nrc nrcVar = (nrc) srcVar;
                srcVarK = nrc.k(nrcVar, (Double) linkedHashMap3.get(new iji(nrcVar.c, new Integer(nrcVar.d), new Integer(nrcVar.e))));
            }
            arrayList.add(srcVarK);
        }
        return arrayList;
        Map map7 = (Map) objV;
        f42 f42VarB2 = di5.b(new ba0(wv0Var, b), new hwc(ja3Var, lxcVar, b3));
        jr4Var.v = list5;
        jr4Var.w = map7;
        jr4Var.z = z3;
        jr4Var.C = 2;
        Object objV2 = bf3.v(f42VarB2, jr4Var);
        if (objV2 != jc3Var2) {
            list2 = list5;
            z2 = z3;
            map = map7;
            objV = objV2;
            map2 = (Map) objV;
            rud rudVar2 = (rud) this.u;
            jr4Var.v = list2;
            jr4Var.w = map;
            jr4Var.x = map2;
            jr4Var.z = z2;
            jr4Var.C = 3;
            objM0 = leg.M0(jr4Var, new fv9(ja3Var, (byte) 20), rudVar2.a, true, false);
            if (objM0 != jc3Var2) {
                List list8 = list2;
                map3 = map;
                map4 = map2;
                objV = objM0;
                list3 = list8;
                Iterable<xzd> iterable4 = (Iterable) objV;
                iQ = kk8.Q(rl2.t0(iterable4, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                linkedHashMap = new LinkedHashMap(iQ);
                while (r3.hasNext()) {
                    k3b k3bVar3 = new k3b(xzdVar.b, new Integer(xzdVar.c));
                    num = xzdVar.k;
                    dValueOf = xzdVar.l;
                    if (dValueOf == null) {
                        if (num != null) {
                            dValueOf = Double.valueOf(num.intValue());
                        } else {
                            dValueOf = null;
                        }
                    }
                    linkedHashMap.put(k3bVar3, dValueOf);
                    jc3Var2 = jc3Var2;
                }
                jc3Var = jc3Var2;
                wu4 wu4Var3 = (wu4) this.v;
                jr4Var.v = list3;
                jr4Var.w = map3;
                jr4Var.x = map4;
                jr4Var.y = linkedHashMap;
                jr4Var.z = z2;
                jr4Var.C = 4;
                objV = leg.M0(jr4Var, new xc(ja3Var, (byte) 19), wu4Var3.a, true, false);
                if (objV == jc3Var) {
                    return jc3Var;
                }
                map5 = map4;
                map6 = map3;
                list4 = list3;
                linkedHashMap2 = linkedHashMap;
                Iterable<cw4> iterable5 = (Iterable) objV;
                iQ2 = kk8.Q(rl2.t0(iterable5, 10));
                if (iQ2 < 16) {
                    iQ2 = 16;
                }
                linkedHashMap3 = new LinkedHashMap(iQ2);
                while (r3.hasNext()) {
                    iji ijiVar2 = new iji(cw4Var.a, new Integer(cw4Var.b), new Integer(cw4Var.c));
                    num2 = new Integer(cw4Var.d);
                    dValueOf2 = cw4Var.e;
                    if (dValueOf2 == null) {
                        dValueOf2 = Double.valueOf(num2.intValue());
                    }
                    linkedHashMap3.put(ijiVar2, dValueOf2);
                }
                arrayList = new ArrayList(rl2.t0(list4, 10));
                while (r4.hasNext()) {
                    if (srcVar instanceof orc) {
                        orc orcVar2 = (orc) srcVar;
                        srcVarK = orc.k(orcVar2, (Double) map6.get(orcVar2.c));
                    } else if (srcVar instanceof qrc) {
                        qrc qrcVar2 = (qrc) srcVar;
                        srcVarK = qrc.k(qrcVar2, (Double) map5.get(qrcVar2.c));
                    } else if (srcVar instanceof prc) {
                        prc prcVar2 = (prc) srcVar;
                        srcVarK = prc.k(prcVar2, (Double) linkedHashMap2.get(new k3b(prcVar2.c, new Integer(prcVar2.d))));
                    } else {
                        if (srcVar instanceof nrc) {
                            qp3.c();
                            return null;
                        }
                        nrc nrcVar2 = (nrc) srcVar;
                        srcVarK = nrc.k(nrcVar2, (Double) linkedHashMap3.get(new iji(nrcVar2.c, new Integer(nrcVar2.d), new Integer(nrcVar2.e))));
                    }
                    arrayList.add(srcVarK);
                }
                return arrayList;
            }
        }
        return jc3Var2;
    }

    @Override // defpackage.h27
    public final Uri j() {
        return (Uri) this.t;
    }

    public final boolean j0() {
        if (((tki) this.t).getValue() != this.v) {
            return true;
        }
        w1 w1Var = (w1) this.u;
        return w1Var != null && w1Var.j0();
    }

    @Override // defpackage.xq2
    public final boolean k() {
        return ((xq2) this.t).k();
    }

    public final void k0() {
        ((z2a) this.t).a(9);
    }

    public final rg5 l0() {
        return qgl.K(di5.b(((l0f) this.u).c, new yq((ja3) null, (Object) this, (byte) 11)), (ac3) this.v);
    }

    @Override // defpackage.xzc
    public final void m(pl3 pl3Var) {
        pl3Var.getClass();
        vkc vkcVar = (vkc) this.t;
        m64 m64Var = vkcVar.C;
        xw2 xw2Var = uk4.t;
        Date date = (Date) this.u;
        vkcVar.D.getClass();
        m64Var.e(null, null, v7h.L(date, new Date()));
        ((pq6) this.v).m(pl3Var);
    }

    public final void m0(t tVar, hta htaVar) {
        Exception exc;
        Exception exc2;
        int i;
        z2a z2aVar = (z2a) this.t;
        int i2 = z2aVar.b;
        p3a p3aVar = (p3a) this.u;
        p3a p3aVar2 = new p3a();
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i3 + 1;
            try {
                try {
                    switch (z2aVar.c(i3)) {
                        case 0:
                            tVar.p();
                            i3 = i5;
                            break;
                        case 1:
                            int i6 = i4 + 1;
                            tVar.b(p3aVar.h(i4));
                            i4 = i6;
                            i3 = i5;
                            break;
                        case 2:
                            int i7 = i3 + 2;
                            i3 += 3;
                            tVar.h(z2aVar.c(i5), z2aVar.c(i7));
                            break;
                        case 3:
                            int i8 = i3 + 2;
                            try {
                                int i9 = i3 + 3;
                                try {
                                    i3 += 4;
                                    tVar.g(z2aVar.c(i5), z2aVar.c(i8), z2aVar.c(i9));
                                } catch (Exception e) {
                                    exc = e;
                                    i3 = i9;
                                    throw new i03(p3aVar, p3aVar2, z2aVar, i3 - 1, exc);
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                i3 = i8;
                            }
                            break;
                        case 4:
                            tVar.c();
                            i3 = i5;
                            break;
                        case 5:
                            i3 += 2;
                            i = i4 + 1;
                            tVar.a(z2aVar.c(i5), p3aVar.h(i4));
                            i4 = i;
                            break;
                        case 6:
                            i3 += 2;
                            try {
                                i = i4 + 1;
                                tVar.v(z2aVar.c(i5), p3aVar.h(i4));
                                i4 = i;
                            } catch (Exception e3) {
                                exc2 = e3;
                                exc = exc2;
                                throw new i03(p3aVar, p3aVar2, z2aVar, i3 - 1, exc);
                            }
                            break;
                        case 7:
                            int i10 = i4 + 1;
                            Object objH = p3aVar.h(i4);
                            objH.getClass();
                            bki.h(2, objH);
                            i4 += 2;
                            tVar.C((ut5) objH, p3aVar.h(i10));
                            i3 = i5;
                            break;
                        case 8:
                            Object obj = tVar.t;
                            if (obj instanceof g03) {
                                g03 g03Var = (g03) obj;
                                if (((h4a) htaVar.f).l(g03Var)) {
                                    g03Var.c();
                                }
                            }
                            p3aVar2.b(obj);
                            tVar.e();
                            i3 = i5;
                            break;
                        default:
                            i3 = i5;
                            break;
                    }
                } catch (Throwable th) {
                    tVar.w();
                    throw th;
                }
            } catch (Exception e4) {
                exc2 = e4;
                i3 = i5;
                exc = exc2;
                throw new i03(p3aVar, p3aVar2, z2aVar, i3 - 1, exc);
            }
        }
        if (i4 != p3aVar.b) {
            g13.a("Applier operation size mismatch");
        }
        p3aVar.e();
        z2aVar.b = 0;
        tVar.w();
    }

    @Override // defpackage.h27
    public final Uri n() {
        return (Uri) this.v;
    }

    public final void n0(Field field, Class cls, Serializable serializable) {
        ue0 ue0Var = (ue0) this.u;
        ye0 ye0Var = (ye0) ue0Var.get(field);
        if (ye0Var == null) {
            ye0Var = new ye0(cls);
            ue0Var.put(field, ye0Var);
        }
        qgl.q(cls == ye0Var.a);
        ye0Var.b.add(serializable);
    }

    @Override // defpackage.xq2
    public final Object o(long j, vu2 vu2Var) {
        return ((xq2) this.t).o(j, vu2Var);
    }

    public final void o0(String str) {
        if (str != null) {
            this.t = str;
        } else {
            vbd.s("Null arch");
        }
    }

    @Override // defpackage.dd0
    public final void p() {
        ((z2a) this.t).a(0);
    }

    public final void p0(String str) {
        if (str != null) {
            this.v = str;
        } else {
            vbd.s("Null buildId");
        }
    }

    @Override // defpackage.xq2
    public final Set q(mr2 mr2Var) {
        mr2Var.getClass();
        return ((xq2) this.t).q(mr2Var);
    }

    public final void q0(String str) {
        if (str != null) {
            this.u = str;
        } else {
            vbd.s("Null libraryName");
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a9, code lost:
    
        if (r0 == r11) goto L27;
     */
    @Override // defpackage.xq2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(defpackage.mr2 r14, java.lang.String r15, int r16, java.lang.String r17, defpackage.la3 r18) {
        /*
            r13 = this;
            r0 = r18
            boolean r1 = r0 instanceof defpackage.iq9
            if (r1 == 0) goto L16
            r1 = r0
            iq9 r1 = (defpackage.iq9) r1
            int r2 = r1.C
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.C = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            iq9 r1 = new iq9
            r1.<init>(r13, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.A
            int r1 = r7.C
            r8 = 3
            r9 = 2
            r2 = 1
            r10 = 0
            jc3 r11 = defpackage.jc3.q
            if (r1 == 0) goto L53
            if (r1 == r2) goto L4d
            if (r1 == r9) goto L3b
            if (r1 != r8) goto L35
            dq2 r13 = r7.v
            defpackage.d26.N(r0)
            goto Lac
        L35:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r13)
            return r10
        L3b:
            int r13 = r7.z
            java.lang.String r14 = r7.y
            java.util.List r1 = r7.x
            bq2 r2 = r7.w
            dq2 r3 = r7.v
            defpackage.d26.N(r0)
            r12 = r14
            r14 = r13
            r13 = r3
            r3 = r12
            goto L97
        L4d:
            int r14 = r7.z
            defpackage.d26.N(r0)
            goto L6d
        L53:
            defpackage.d26.N(r0)
            java.lang.Object r0 = r13.t
            xq2 r0 = (defpackage.xq2) r0
            r5 = r16
            r7.z = r5
            r7.C = r2
            r3 = r14
            r4 = r15
            r6 = r17
            r2 = r0
            java.lang.Object r0 = r2.r(r3, r4, r5, r6, r7)
            if (r0 == r11) goto Lab
            r14 = r16
        L6d:
            dq2 r0 = (defpackage.dq2) r0
            java.lang.Object r1 = r13.v
            r2 = r1
            bq2 r2 = (defpackage.bq2) r2
            java.util.List r1 = r0.a
            java.lang.Object r3 = r13.u
            java.lang.String r3 = (java.lang.String) r3
            r7.v = r0
            r7.w = r2
            r7.x = r1
            r7.y = r3
            r7.z = r14
            r7.C = r9
            java.lang.Object r13 = r13.t
            xq2 r13 = (defpackage.xq2) r13
            rg5 r13 = r13.I()
            java.lang.Object r13 = defpackage.bf3.x(r13, r7)
            if (r13 == r11) goto Lab
            r12 = r0
            r0 = r13
            r13 = r12
        L97:
            java.lang.String r0 = (java.lang.String) r0
            r7.v = r13
            r7.w = r10
            r7.x = r10
            r7.y = r10
            r7.z = r14
            r7.C = r8
            java.io.Serializable r0 = r2.c(r7, r3, r0, r1)
            if (r0 != r11) goto Lac
        Lab:
            return r11
        Lac:
            java.util.List r0 = (java.util.List) r0
            boolean r13 = r13.b
            r0.getClass()
            dq2 r14 = new dq2
            r14.<init>(r0, r13)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w1.r(mr2, java.lang.String, int, java.lang.String, la3):java.lang.Object");
    }

    public final void r0() {
        this.u = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0095, code lost:
    
        if (r13 == r7) goto L27;
     */
    @Override // defpackage.xq2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(long r11, defpackage.la3 r13) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.t
            xq2 r0 = (defpackage.xq2) r0
            boolean r1 = r13 instanceof defpackage.jq9
            if (r1 == 0) goto L17
            r1 = r13
            jq9 r1 = (defpackage.jq9) r1
            int r2 = r1.B
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.B = r2
            goto L1c
        L17:
            jq9 r1 = new jq9
            r1.<init>(r10, r13)
        L1c:
            java.lang.Object r13 = r1.z
            int r2 = r1.B
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            jc3 r7 = defpackage.jc3.q
            if (r2 == 0) goto L4a
            if (r2 == r5) goto L44
            if (r2 == r4) goto L38
            if (r2 != r3) goto L32
            defpackage.d26.N(r13)
            goto L98
        L32:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r6
        L38:
            long r10 = r1.v
            java.lang.String r12 = r1.y
            java.util.List r0 = r1.x
            bq2 r2 = r1.w
            defpackage.d26.N(r13)
            goto L85
        L44:
            long r11 = r1.v
            defpackage.d26.N(r13)
            goto L57
        L4a:
            defpackage.d26.N(r13)
            r1.v = r11
            r1.B = r5
            java.lang.Object r13 = r0.s(r11, r1)
            if (r13 == r7) goto L97
        L57:
            oq2 r13 = (defpackage.oq2) r13
            boolean r2 = r13 instanceof defpackage.nq2
            if (r2 == 0) goto L9e
            java.lang.Object r2 = r10.v
            bq2 r2 = (defpackage.bq2) r2
            nq2 r13 = (defpackage.nq2) r13
            java.lang.Object r13 = r13.a
            java.util.List r13 = (java.util.List) r13
            java.lang.Object r10 = r10.u
            java.lang.String r10 = (java.lang.String) r10
            r1.w = r2
            r1.x = r13
            r1.y = r10
            r1.v = r11
            r1.B = r4
            rg5 r0 = r0.I()
            java.lang.Object r0 = defpackage.bf3.x(r0, r1)
            if (r0 == r7) goto L97
            r8 = r11
            r12 = r10
            r10 = r8
            r8 = r0
            r0 = r13
            r13 = r8
        L85:
            java.lang.String r13 = (java.lang.String) r13
            r1.w = r6
            r1.x = r6
            r1.y = r6
            r1.v = r10
            r1.B = r3
            java.io.Serializable r13 = r2.c(r1, r12, r13, r0)
            if (r13 != r7) goto L98
        L97:
            return r7
        L98:
            nq2 r10 = new nq2
            r10.<init>(r13)
            return r10
        L9e:
            boolean r10 = r13 instanceof defpackage.mq2
            if (r10 == 0) goto La3
            return r13
        La3:
            defpackage.qp3.c()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w1.s(long, la3):java.lang.Object");
    }

    public final void s0() {
        Object obj = this.v;
        byte b = 0;
        Iterator it = new oe0((ue0) this.t, b).iterator();
        while (true) {
            ne0 ne0Var = (ne0) it;
            if (!ne0Var.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) ne0Var.next();
            Object key = entry.getKey();
            ye0 ye0Var = (ye0) entry.getValue();
            ((Map) obj).put(key, qsh.J(ye0Var.b, ye0Var.a));
        }
        Iterator it2 = new oe0((ue0) this.u, b).iterator();
        while (true) {
            ne0 ne0Var2 = (ne0) it2;
            if (!ne0Var2.hasNext()) {
                return;
            }
            Map.Entry entry2 = (Map.Entry) ne0Var2.next();
            Field field = (Field) entry2.getKey();
            ye0 ye0Var2 = (ye0) entry2.getValue();
            pa5.d(field, obj, qsh.J(ye0Var2.b, ye0Var2.a));
        }
    }

    @Override // defpackage.h27
    public final ClipDescription t() {
        return (ClipDescription) this.u;
    }

    public final String toString() {
        String str = "";
        switch (this.q) {
            case 17:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.t);
                sb.append('{');
                w1 w1Var = (w1) ((w1) this.u).v;
                while (w1Var != null) {
                    String str2 = (String) w1Var.u;
                    sb.append(str);
                    String str3 = (String) w1Var.t;
                    if (str3 != null) {
                        sb.append(str3);
                        sb.append('=');
                    }
                    if (str2 == null || !str2.getClass().isArray()) {
                        sb.append((Object) str2);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{str2});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    w1Var = (w1) w1Var.v;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 29:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.t);
                sb2.append('{');
                fjk fjkVar = (fjk) this.u;
                while (true) {
                    fjkVar = (fjk) fjkVar.t;
                    if (fjkVar == null) {
                        sb2.append('}');
                        return sb2.toString();
                    }
                    Object obj = fjkVar.q;
                    sb2.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString2 = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString2, 1, strDeepToString2.length() - 1);
                    }
                    str = ", ";
                }
                break;
            default:
                return super.toString();
        }
    }

    @Override // defpackage.xq2
    public final Object u(long j, ja3 ja3Var, String str) {
        return ((xq2) this.t).u(j, ja3Var, str);
    }

    @Override // defpackage.dd0
    public final void v(int i, Object obj) {
        z2a z2aVar = (z2a) this.t;
        z2aVar.a(6);
        z2aVar.a(i);
        ((p3a) this.u).b(obj);
    }

    @Override // defpackage.xq2
    public final rg5 x() {
        return ((xq2) this.t).x();
    }

    @Override // defpackage.dd0
    public final Object y() {
        return this.v;
    }

    @Override // defpackage.h27
    public final Object z() {
        return null;
    }

    @Override // defpackage.h27
    public final void l() {
    }

    public /* synthetic */ w1(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    public /* synthetic */ w1(boolean z) {
        this.q = (byte) 3;
    }

    public w1(jkk jkkVar) {
        this.q = (byte) 27;
        this.t = jkkVar;
        this.u = jkkVar.clone();
        this.v = new ArrayList();
    }

    public w1(xq2 xq2Var, String str, bq2 bq2Var) {
        this.q = (byte) 14;
        xq2Var.getClass();
        str.getClass();
        bq2Var.getClass();
        this.t = xq2Var;
        this.u = str;
        this.v = bq2Var;
    }

    public w1(Context context) {
        this.q = (byte) 18;
        this.t = new ArrayList();
        Object systemService = context.getSystemService("connectivity");
        systemService.getClass();
        this.u = (ConnectivityManager) systemService;
    }

    public w1(String str, HashMap map) {
        this.q = (byte) 10;
        this.t = str;
        this.u = map;
        this.v = new HashMap();
    }

    public /* synthetic */ w1(byte b, boolean z) {
        this.q = b;
    }

    public w1(Context context, LocationManager locationManager) {
        this.q = (byte) 25;
        this.v = new vji();
        this.t = context;
        this.u = locationManager;
    }

    public w1(Object obj, byte b) {
        this.q = b;
        switch (b) {
            case 22:
                this.t = new z2a();
                this.u = new p3a();
                this.v = obj;
                break;
            default:
                this.t = ue0.b();
                this.u = ue0.b();
                this.v = obj;
                break;
        }
    }

    public w1(w1 w1Var) {
        this.q = (byte) 4;
        this.t = Arrays.copyOf((long[]) w1Var.t, 10);
        this.u = Arrays.copyOf((long[]) w1Var.u, 10);
        this.v = Arrays.copyOf((long[]) w1Var.v, 10);
    }

    public w1(String str, byte b) {
        this.q = b;
        switch (b) {
            case 29:
                fjk fjkVar = new fjk();
                this.u = fjkVar;
                this.v = fjkVar;
                this.t = str;
                break;
            default:
                w1 w1Var = new w1((byte) 16, false);
                this.u = w1Var;
                this.v = w1Var;
                this.t = str;
                break;
        }
    }

    public w1(b05 b05Var) {
        this.q = (byte) 7;
        this.v = b05Var;
        d05 d05Var = (d05) b05Var.e;
        this.t = new zz4(b05Var, d05Var.i().D(), -1L, true);
        this.u = new a05(b05Var, d05Var.i().c(), -1L, true);
    }

    public w1(ComponentName componentName, ComponentName componentName2, ComponentName componentName3, ComponentName componentName4) {
        this.q = (byte) 8;
        this.t = componentName2;
        this.u = componentName3;
        this.v = componentName4;
    }

    public w1(tki tkiVar, w1 w1Var) {
        this.q = (byte) 26;
        this.t = tkiVar;
        this.u = w1Var;
        this.v = tkiVar.getValue();
    }

    public w1(sj4 sj4Var, w1 w1Var, hp6 hp6Var) {
        this.q = (byte) 0;
        this.v = sj4Var;
        this.t = w1Var;
        this.u = hp6Var;
    }
}
