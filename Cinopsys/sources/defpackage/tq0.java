package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class tq0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public tq0(Context context) {
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        da3 da3VarA = bv3.a(i53.G(ufgVarQ, gx3.u));
        hi2 hi2Var = new hi2((byte) 6);
        this.a = context;
        this.b = da3VarA;
        this.c = hi2Var;
        this.d = new AtomicBoolean(false);
        this.e = e77.H(ip7.q, new bf0(this, (byte) 13));
        this.f = new LinkedHashMap();
        this.g = new Object();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
    }

    public static String d(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField("X-RevenueCat-Request-Time");
        if (headerField == null || edg.I0(10, headerField) == null) {
            return null;
        }
        return headerField;
    }

    public static final boolean i(t tVar, int i, List list) {
        return ((String) tVar.u) != null && i >= 0 && i < list.size();
    }

    public static final v66 k(List list, int i, tq0 tq0Var, t tVar, Map map, List list2, Map map2, boolean z, boolean z2, String str) {
        String strL;
        String str2;
        URL url = (URL) list.get(i);
        qe8 qe8Var = qe8.DEBUG;
        ah0 ah0Var = new ah0(qe8Var, tVar, url, (byte) 12);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str2 = (String) ah0Var.b();
                    Log.d(strL, str2);
                }
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 2:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str2 = (String) ah0Var.b();
                    Log.d(strL, str2);
                }
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 6:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str2 = (String) ah0Var.b();
                    Log.d(strL, str2);
                }
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str2 = (String) ah0Var.b();
                    Log.d(strL, str2);
                }
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 12:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            case 14:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                return tq0Var.h(url, tVar, map, list2, map2, z, list, i + 1, z2, str);
            default:
                qp3.c();
                return null;
        }
    }

    public final void a(File file, String str) {
        synchronized (this.g) {
            Set<ye4> set = (Set) ((LinkedHashMap) this.f).get(str);
            if (set == null) {
                set = tp4.q;
            }
            for (ye4 ye4Var : set) {
                String strB = ye4Var.b();
                if (((LinkedHashMap) this.h).get(ye4Var) != null) {
                    se8 se8Var = se8.VERBOSE;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.v("[Purchases] - " + se8Var.name(), "Font already cached for " + strB + ". Skipping download.");
                    }
                } else {
                    af4 af4Var = (af4) ((LinkedHashMap) this.i).get(strB);
                    if (af4Var != null) {
                        ((LinkedHashMap) this.i).put(strB, new af4(af4Var.a(), ql2.g1(af4Var.b(), new ze4(ye4Var.e(), ye4Var.c(), file))));
                        ((LinkedHashMap) this.h).put(ye4Var, strB);
                    } else {
                        af4 af4Var2 = new af4(strB, bn1.N(new ze4(ye4Var.e(), ye4Var.c(), file)));
                        ((LinkedHashMap) this.h).put(ye4Var, strB);
                        ((LinkedHashMap) this.i).put(strB, af4Var2);
                    }
                }
            }
        }
    }

    public final HttpURLConnection b(p66 p66Var, long j) throws IOException {
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(p66Var.a.openConnection());
        uRLConnection.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        httpURLConnection.setConnectTimeout((int) j);
        httpURLConnection.setUseCaches(false);
        ((k90) ((ai2) this.h).t).getClass();
        httpURLConnection.setReadTimeout(30000);
        for (Map.Entry entry : p66Var.b.entrySet()) {
            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        JSONObject jSONObject = p66Var.c;
        if (jSONObject != null) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.getClass();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream));
            String string = jSONObject.toString();
            string.getClass();
            bufferedWriter.write(string);
            bufferedWriter.flush();
        }
        return httpURLConnection;
    }

    public final LinkedHashMap c(LinkedHashMap linkedHashMap, URL url, boolean z, String str, boolean z2, String str2, t tVar) {
        jl4 jl4Var;
        Map mapS;
        Date date;
        String string;
        k90 k90Var = (k90) this.a;
        kag kagVar = k90Var.c;
        k3b k3bVar = new k3b("Content-Type", "application/json");
        k3b k3bVar2 = new k3b("Accept", tVar.d() ? "application/x-rc-format" : null);
        k3b k3bVar3 = new k3b("Accept-RC-Element-Encoding", tVar.d() ? "gzip" : null);
        kagVar.getClass();
        k3b k3bVar4 = new k3b("X-Platform", nag.a[kagVar.ordinal()] == 1 ? "amazon" : "android");
        ejb ejbVar = k90Var.b;
        k3b k3bVar5 = new k3b("X-Platform-Flavor", ejbVar.a);
        k3b k3bVar6 = new k3b("X-Platform-Flavor-Version", ejbVar.b);
        k3b k3bVar7 = new k3b("X-Platform-Version", String.valueOf(Build.VERSION.SDK_INT));
        k3b k3bVar8 = new k3b("X-Platform-Device", Build.MODEL);
        k3b k3bVar9 = new k3b("X-Platform-Brand", Build.BRAND);
        k3b k3bVar10 = new k3b("X-Version", "11.3.0");
        String strReplace = ((xw2) this.g).q().replace('-', '_');
        strReplace.getClass();
        k3b k3bVar11 = new k3b("X-Preferred-Locales", strReplace);
        k3b k3bVar12 = new k3b("X-Client-Locale", k90Var.h);
        k3b k3bVar13 = new k3b("X-Client-Version", k90Var.i);
        k3b k3bVar14 = new k3b("X-Client-Bundle-ID", k90Var.j);
        k3b k3bVar15 = new k3b("X-Observer-Mode-Enabled", k90Var.k ? "false" : "true");
        k3b k3bVar16 = new k3b("X-Nonce", str);
        k3b k3bVar17 = new k3b("X-Post-Params-Hash", str2);
        jn3 jn3Var = k90Var.f;
        k3b k3bVar18 = new k3b("X-Custom-Entitlements-Computation", jn3Var.t ? "true" : null);
        k3b k3bVar19 = new k3b("X-UI-Preview-Mode", jn3Var.u ? "true" : null);
        k3b k3bVar20 = new k3b("X-Is-Sandbox", kagVar == kag.TEST_STORE ? "true" : null);
        k3b k3bVar21 = new k3b("X-Storefront", ((u54) this.e).q());
        k3b k3bVar22 = new k3b("X-Is-Debug-Build", String.valueOf(k90Var.d));
        kf7.t.getClass();
        LinkedHashMap linkedHashMapW = jk8.W(jk8.S(k3bVar, k3bVar2, k3bVar3, k3bVar4, k3bVar5, k3bVar6, k3bVar7, k3bVar8, k3bVar9, k3bVar10, k3bVar11, k3bVar12, k3bVar13, k3bVar14, k3bVar15, k3bVar16, k3bVar17, k3bVar18, k3bVar19, k3bVar20, k3bVar21, k3bVar22, new k3b("X-Kotlin-Version", "2.4.21"), new k3b("X-Is-Backgrounded", String.valueOf(k90Var.g.get())), new k3b("X-Billing-Client-Sdk-Version", "9.1.0")), linkedHashMap);
        if (tVar.d()) {
            mapS = np4.q;
        } else {
            pe8 pe8Var = (pe8) this.b;
            String string2 = url.toString();
            string2.getClass();
            il4 il4VarL = (z || (string = ((SharedPreferences) ((zj7) pe8Var.q).getValue()).getString(string2, null)) == null) ? null : e9e.l(string);
            if (il4VarL != null) {
                jl4 jl4Var2 = il4VarL.a;
                int i = kl4.a[il4VarL.d.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3 && i != 4) {
                            qp3.c();
                            return null;
                        }
                    } else if (!z2) {
                    }
                    jl4Var = null;
                }
                jl4Var = jl4Var2;
            } else {
                jl4Var = null;
            }
            String str3 = jl4Var != null ? jl4Var.a : null;
            if (str3 == null) {
                str3 = "";
            }
            mapS = jk8.S(new k3b("X-RevenueCat-ETag", str3), new k3b("X-RC-Last-Refresh-Time", (jl4Var == null || (date = jl4Var.b) == null) ? null : String.valueOf(date.getTime())));
        }
        return zsk.F(jk8.W(linkedHashMapW, mapS));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(pr0 pr0Var, int i) {
        pr0 pr0Var2;
        ai2 ai2Var;
        ijd ijdVar;
        long jMax;
        lhi lhiVar;
        ai2 ai2Var2;
        ijd ijdVar2;
        ArrayList arrayList;
        ko0 ko0Var;
        String str;
        ko0 ko0Var2;
        ko0 ko0Var3;
        String str2;
        j32 j32VarB;
        String str3;
        Integer numValueOf;
        tq0 tq0Var;
        String str4;
        int i2;
        final pr0 pr0Var3 = pr0Var;
        byte[] bArr = pr0Var3.b;
        ai2 ai2Var3 = (ai2) this.d;
        ijd ijdVar3 = (ijd) this.f;
        lhi lhiVarA = ((kl9) this.b).a(pr0Var3.a);
        while (true) {
            final byte b = 0;
            final byte b2 = 1;
            if (!((Boolean) ijdVar3.p(new bvg(this) { // from class: jsi
                public final /* synthetic */ tq0 t;

                {
                    this.t = this;
                }

                @Override // defpackage.bvg
                public final Object f() {
                    byte b3 = b;
                    pr0 pr0Var4 = pr0Var3;
                    tq0 tq0Var2 = this.t;
                    switch (b3) {
                        case 0:
                            ijd ijdVar4 = (ijd) tq0Var2.c;
                            ijdVar4.getClass();
                            Boolean bool = (Boolean) ijdVar4.i(new ejd(ijdVar4, pr0Var4, (byte) 0));
                            bool.booleanValue();
                            return bool;
                        default:
                            ijd ijdVar5 = (ijd) tq0Var2.c;
                            ijdVar5.getClass();
                            return (Iterable) ijdVar5.i(new ejd(ijdVar5, pr0Var4, (byte) 1));
                    }
                }
            })).booleanValue()) {
                pr0Var2 = pr0Var3;
                ai2Var = ai2Var3;
                ijdVar = ijdVar3;
                jMax = 0;
                break;
            }
            Iterable iterable = (Iterable) ijdVar3.p(new bvg(this) { // from class: jsi
                public final /* synthetic */ tq0 t;

                {
                    this.t = this;
                }

                @Override // defpackage.bvg
                public final Object f() {
                    byte b3 = b2;
                    pr0 pr0Var4 = pr0Var3;
                    tq0 tq0Var2 = this.t;
                    switch (b3) {
                        case 0:
                            ijd ijdVar4 = (ijd) tq0Var2.c;
                            ijdVar4.getClass();
                            Boolean bool = (Boolean) ijdVar4.i(new ejd(ijdVar4, pr0Var4, (byte) 0));
                            bool.booleanValue();
                            return bool;
                        default:
                            ijd ijdVar5 = (ijd) tq0Var2.c;
                            ijdVar5.getClass();
                            return (Iterable) ijdVar5.i(new ejd(ijdVar5, pr0Var4, (byte) 1));
                    }
                }
            });
            ArrayList arrayList2 = new ArrayList();
            if (!iterable.iterator().hasNext()) {
                return;
            }
            String str5 = "Uploader";
            if (lhiVarA == null) {
                bki.q(pr0Var3, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                ko0Var3 = new ko0(3, -1L, null);
                bArr = bArr;
                ai2Var2 = ai2Var3;
                ijdVar2 = ijdVar3;
                lhiVar = lhiVarA;
                arrayList = arrayList2;
            } else {
                ArrayList arrayList3 = new ArrayList();
                iq0 iq0Var = ((yq0) iterable.iterator().next()).c;
                String str6 = iq0Var.h;
                String str7 = iq0Var.l;
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    yq0 yq0Var = (yq0) it.next();
                    iq0 iq0Var2 = yq0Var.c;
                    String str8 = iq0Var2.h;
                    Iterator it2 = it;
                    String str9 = iq0Var2.l;
                    if (Objects.equals(str6, str8) && Objects.equals(str7, str9)) {
                        arrayList3.add(iq0Var2);
                        arrayList2.add(yq0Var);
                    }
                    it = it2;
                }
                String str10 = "proto";
                if (bArr != null) {
                    ijd ijdVar4 = (ijd) this.i;
                    Objects.requireNonNull(ijdVar4);
                    yh2 yh2Var = (yh2) ijdVar3.p(new bh(ijdVar4, (byte) 10));
                    hq0 hq0Var = new hq0();
                    hq0Var.i = new HashMap();
                    hq0Var.g = Long.valueOf(((evg) this.g).c());
                    hq0Var.h = Long.valueOf(((evg) this.h).c());
                    hq0Var.a = "GDT_CLIENT_METRICS";
                    hq0Var.b = str6;
                    bq4 bq4Var = new bq4("proto");
                    yh2Var.getClass();
                    pq6 pq6Var = sfc.a;
                    pq6Var.getClass();
                    lhiVar = lhiVarA;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        pq6Var.r(yh2Var, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    hq0Var.f = new xp4(bq4Var, byteArrayOutputStream.toByteArray());
                    arrayList3.add(((k32) lhiVar).a(hq0Var.b()));
                } else {
                    lhiVar = lhiVarA;
                }
                k32 k32Var = (k32) lhiVar;
                HashMap map = new HashMap();
                int i3 = 0;
                for (int size = arrayList3.size(); i3 < size; size = size) {
                    Object obj = arrayList3.get(i3);
                    i3++;
                    iq0 iq0Var3 = (iq0) obj;
                    String str11 = iq0Var3.a;
                    if (map.containsKey(str11)) {
                        ((List) map.get(str11)).add(iq0Var3);
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(iq0Var3);
                        map.put(str11, arrayList4);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = map.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    Iterator it4 = it3;
                    iq0 iq0Var4 = (iq0) ((List) entry.getValue()).get(0);
                    llc llcVar = llc.q;
                    long jC = k32Var.f.c();
                    long jC2 = k32Var.e.c();
                    mo0 mo0Var = new mo0(new jo0(Integer.valueOf(iq0Var4.b("sdk-version")), iq0Var4.a("model"), iq0Var4.a("hardware"), iq0Var4.a("device"), iq0Var4.a("product"), iq0Var4.a("os-uild"), iq0Var4.a("manufacturer"), iq0Var4.a("fingerprint"), iq0Var4.a("locale"), iq0Var4.a("country"), iq0Var4.a("mcc_mnc"), iq0Var4.a("application_build")));
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str3 = null;
                    } catch (NumberFormatException unused2) {
                        str3 = (String) entry.getKey();
                        numValueOf = null;
                    }
                    ArrayList arrayList6 = new ArrayList();
                    Iterator it5 = ((List) entry.getValue()).iterator();
                    while (it5.hasNext()) {
                        it5 = it5;
                        iq0 iq0Var5 = (iq0) it5.next();
                        mo0Var = mo0Var;
                        xp4 xp4Var = iq0Var5.c;
                        bq4 bq4Var2 = xp4Var.a;
                        byte[] bArr2 = xp4Var.b;
                        ai2Var3 = ai2Var3;
                        if (bq4Var2.equals(new bq4(str10))) {
                            tq0Var = new tq0();
                            tq0Var.f = bArr2;
                            str4 = str10;
                        } else {
                            str4 = str10;
                            if (bq4Var2.equals(new bq4("json"))) {
                                String str12 = new String(bArr2, Charset.forName("UTF-8"));
                                tq0Var = new tq0();
                                tq0Var.g = str12;
                            } else {
                                bki.g0(bq4Var2, "CctTransportBackend", "Received event of unsupported encoding %s. Skipping...");
                                str10 = str4;
                            }
                        }
                        ArrayList arrayList7 = iq0Var5.k;
                        byte[] bArr3 = iq0Var5.j;
                        String str13 = str7;
                        ArrayList arrayList8 = arrayList2;
                        tq0Var.a = Long.valueOf(iq0Var5.d);
                        tq0Var.b = Long.valueOf(iq0Var5.e);
                        String str14 = (String) iq0Var5.f.get("tz-offset");
                        tq0Var.c = Long.valueOf(str14 == null ? 0L : Long.valueOf(str14).longValue());
                        tq0Var.h = new xq0((l9a) l9a.q.get(iq0Var5.b("net-type")), (k9a) k9a.q.get(iq0Var5.b("mobile-subtype")));
                        Integer num = iq0Var5.b;
                        if (num != null) {
                            tq0Var.d = num;
                        }
                        Integer num2 = iq0Var5.g;
                        if (num2 != null) {
                            j27 j27Var = new j27((byte) 4, false);
                            vjk vjkVar = new vjk((char) (null == true ? 1 : 0));
                            ztk ztkVar = new ztk((byte) 9, (boolean) (null == true ? 1 : 0));
                            ztkVar.F(num2);
                            vjkVar.B(ztkVar.p());
                            j27Var.O(vjkVar.o());
                            yv2 yv2Var = yv2.q;
                            j27Var.P();
                            tq0Var.e = j27Var.k();
                        }
                        byte[] bArr4 = iq0Var5.i;
                        if (bArr4 != null || bArr3 != null || arrayList7 != null) {
                            j27 j27Var2 = new j27((byte) 5, false);
                            if (bArr4 != null) {
                                j27Var2.I(bArr4);
                            }
                            ArrayList arrayList9 = new ArrayList();
                            if (arrayList7 != null) {
                                ArrayList arrayList10 = new ArrayList(arrayList7.size());
                                int size2 = arrayList7.size();
                                int i4 = 0;
                                while (i4 < size2) {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    arrayList10.add(Base64.encodeToString((byte[]) obj2, 2));
                                }
                                i2 = 2;
                                arrayList9.addAll(arrayList10);
                            } else {
                                i2 = 2;
                            }
                            if (bArr3 != null) {
                                arrayList9.add(Base64.encodeToString(bArr3, i2));
                            }
                            if (!arrayList9.isEmpty()) {
                                j27Var2.J(arrayList9);
                            }
                            tq0Var.i = j27Var2.o();
                        }
                        String strConcat = ((Long) tq0Var.a) == null ? " eventTimeMs" : "";
                        if (((Long) tq0Var.b) == null) {
                            strConcat = strConcat.concat(" eventUptimeMs");
                        }
                        if (((Long) tq0Var.c) == null) {
                            strConcat = strConcat.concat(" timezoneOffsetSeconds");
                        }
                        if (!strConcat.isEmpty()) {
                            ds.r("Missing required properties:".concat(strConcat));
                            return;
                        }
                        arrayList6.add(new uq0(((Long) tq0Var.a).longValue(), (Integer) tq0Var.d, (no0) tq0Var.e, ((Long) tq0Var.b).longValue(), (byte[]) tq0Var.f, (String) tq0Var.g, ((Long) tq0Var.c).longValue(), (xq0) tq0Var.h, (kq0) tq0Var.i));
                        str10 = str4;
                        str7 = str13;
                        arrayList2 = arrayList8;
                        ijdVar3 = ijdVar3;
                        str5 = str5;
                    }
                    arrayList5.add(new vq0(jC, jC2, mo0Var, numValueOf, str3, arrayList6));
                    it3 = it4;
                    str10 = str10;
                }
                ai2Var2 = ai2Var3;
                ijdVar2 = ijdVar3;
                String str15 = str5;
                String str16 = str7;
                arrayList = arrayList2;
                lo0 lo0Var = new lo0(arrayList5);
                URL urlB = k32Var.d;
                if (bArr != 0) {
                    try {
                        bu1 bu1VarA = bu1.a(bArr);
                        str = bu1VarA.b;
                        if (str == null) {
                            str = null;
                        }
                        String str17 = bu1VarA.a;
                        if (str17 != null) {
                            urlB = k32.b(str17);
                        }
                    } catch (IllegalArgumentException unused3) {
                        ko0Var = new ko0(3, -1L, null);
                    }
                } else {
                    str = null;
                }
                Iterator it6 = arrayList3.iterator();
                if (!it6.hasNext()) {
                    str2 = null;
                    break;
                }
                str2 = ((iq0) it6.next()).h;
                int size3 = arrayList3.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayList3.get(i5);
                    i5++;
                    String str18 = ((iq0) obj3).h;
                    if (!Objects.equals(str2, str18)) {
                        bki.g0(str18, "CctTransportBackend", "Invalid pseudonymous id event found: %s");
                        str2 = null;
                        break;
                    }
                }
                try {
                    gy0 gy0Var = new gy0(urlB, lo0Var, str, str2);
                    bh bhVar = new bh(k32Var, (byte) 1);
                    int i6 = 5;
                    do {
                        j32VarB = bhVar.b(gy0Var);
                        URL url = j32VarB.b;
                        if (url != null) {
                            bki.q(url, "CctTransportBackend", "Following redirect to: %s");
                            gy0Var = new gy0(url, (lo0) gy0Var.u, (String) gy0Var.w, (String) gy0Var.v);
                        } else {
                            gy0Var = null;
                        }
                        if (gy0Var == null) {
                            break;
                        } else {
                            i6--;
                        }
                    } while (i6 >= 1);
                    int i7 = j32VarB.a;
                    if (i7 == 200) {
                        ko0Var2 = new ko0(1, j32VarB.c, j32VarB.d);
                    } else {
                        ko0Var = (i7 >= 500 || i7 == 404) ? new ko0(2, -1L, null) : i7 == 400 ? new ko0(4, -1L, null) : new ko0(3, -1L, null);
                        ko0Var2 = ko0Var;
                    }
                } catch (IOException e) {
                    bki.u("CctTransportBackend", "Could not make request to the backend", e);
                    ko0Var = new ko0(2, -1L, null);
                }
                if (str16 != null && ko0Var2.c != null) {
                    try {
                        Class<?> cls = Class.forName(str16);
                        if (ugc.class.isAssignableFrom(cls) && cls.getConstructor(Context.class).newInstance((Context) this.a) != null) {
                            throw new ClassCastException();
                        }
                    } catch (Exception e2) {
                        bki.u(str15, "Could not update pseudonymous id via ".concat(str16), e2);
                    }
                }
                ko0Var3 = ko0Var2;
            }
            byte b3 = 6;
            int i8 = ko0Var3.a;
            if (i8 == 2) {
                ijdVar2.p(new ne5(this, arrayList, pr0Var, b3));
                ai2Var2.e0(pr0Var, i + 1, true);
                return;
            }
            pr0Var2 = pr0Var;
            ai2Var = ai2Var2;
            ArrayList arrayList11 = arrayList;
            ijdVar = ijdVar2;
            ijdVar.p(new ww2(this, arrayList11, b3));
            if (i8 == 1) {
                jMax = Math.max(0L, ko0Var3.b);
                if (bArr == null) {
                    break;
                }
                ijdVar.p(new bh(this, (byte) 11));
                break;
            }
            if (i8 == 4) {
                HashMap map2 = new HashMap();
                int size4 = arrayList11.size();
                int i9 = 0;
                while (i9 < size4) {
                    Object obj4 = arrayList11.get(i9);
                    i9++;
                    String str19 = ((yq0) obj4).c.a;
                    if (map2.containsKey(str19)) {
                        map2.put(str19, Integer.valueOf(((Integer) map2.get(str19)).intValue() + 1));
                    } else {
                        map2.put(str19, 1);
                    }
                }
                ijdVar.p(new ww2(this, map2, (byte) 7));
            }
            pr0Var3 = pr0Var2;
            ijdVar3 = ijdVar;
            ai2Var3 = ai2Var;
            bArr = bArr;
            lhiVarA = lhiVar;
        }
        ijdVar.p(new v23(this, pr0Var2, jMax));
        ijd ijdVar5 = (ijd) this.c;
        ijdVar5.getClass();
        if (((Boolean) ijdVar5.i(new ejd(ijdVar5, pr0Var2, (byte) 0))).booleanValue()) {
            ai2Var.e0(pr0Var2, i, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:294:0x0720  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: TypeSearchVarInfo not found in map for var: r25v0 java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeSearchState.getVarInfo(TypeSearchState.java:34)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.lambda$resolveIndependentVariables$1(TypeSearch.java:173)
    	at java.base/java.util.stream.MatchOps$1MatchSink.accept(MatchOps.java:90)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.tryAdvance(ArrayList.java:1685)
    	at java.base/java.util.stream.ReferencePipeline$7$1.accept(ReferencePipeline.java:280)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.tryAdvance(ArrayList.java:1685)
    	at java.base/java.util.stream.ReferencePipeline.forEachWithCancel(ReferencePipeline.java:129)
    	at java.base/java.util.stream.AbstractPipeline.copyIntoWithCancel(AbstractPipeline.java:527)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:513)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
    	at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:230)
    	at java.base/java.util.stream.MatchOps$MatchOp.evaluateSequential(MatchOps.java:196)
    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.base/java.util.stream.ReferencePipeline.allMatch(ReferencePipeline.java:637)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.resolveIndependentVariables(TypeSearch.java:173)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:63)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Type inference failed for: r0v51, types: [v66] */
    /* JADX WARN: Type inference failed for: r15v10, types: [v66] */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r38v0, types: [oa0] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v81 */
    /* JADX WARN: Type inference failed for: r4v82, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r4v83 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final v66 f(URL url, boolean z, t tVar, Map map, List list, LinkedHashMap linkedHashMap, boolean z2, sz4 sz4Var, oa0 oa0Var) throws Exception {
        boolean z3;
        v66 v66Var;
        String string;
        String strM;
        String strL;
        String str;
        InputStream errorStream;
        byte[] bArrJ;
        String str2;
        String str3;
        int i;
        o2f o2fVarA;
        String lowerCase;
        String str4;
        ?? v66Var2;
        ?? v66Var3;
        String strL2;
        String str5;
        il4 il4VarL;
        String strK;
        o2f k2fVar;
        k90 k90Var = (k90) this.a;
        y9e y9eVar = (y9e) this.d;
        JSONObject jSONObjectI = map != null ? jy1.i(map) : null;
        String strF = tVar.f(z);
        boolean zW = y9eVar.w(tVar);
        if (!zW) {
            z3 = false;
        } else if ((tVar instanceof jq4) || tVar.equals(lq4.x) || tVar.equals(lq4.y) || tVar.equals(lq4.z) || tVar.equals(lq4.A) || (tVar instanceof mq4)) {
            z3 = true;
        } else {
            if (!(tVar instanceof iq4) && !(tVar instanceof kq4) && !(tVar instanceof oq4) && !tVar.equals(pq4.x) && !tVar.equals(pq4.y) && !tVar.equals(lq4.w) && !tVar.equals(pq4.w) && !(tVar instanceof qq4) && !(tVar instanceof hq4) && !(tVar instanceof nq4) && !tVar.equals(pq4.z) && !tVar.equals(pq4.B) && !tVar.equals(pq4.A)) {
                qp3.c();
                return null;
            }
            z3 = false;
        }
        try {
            try {
                URL url2 = new URL(url, strF);
                if (z3) {
                    byte[] bArr = new byte[12];
                    new SecureRandom().nextBytes(bArr);
                    byte[] bArrEncode = Base64.encode(bArr, 0);
                    bArrEncode.getClass();
                    string = xcg.y1(new String(bArrEncode, g52.a)).toString();
                } else {
                    string = null;
                }
                if (list == null) {
                    strM = null;
                } else if ((zW ? list : null) != null) {
                    strM = y9eVar.m(tVar, list);
                } else {
                    strM = null;
                }
                String str6 = string;
                String str7 = strM;
                HttpURLConnection httpURLConnectionB = b(new p66(url2, c(linkedHashMap, url2, z2, str6, zW, strM, tVar), jSONObjectI), ((ai2) this.h).P(url.getHost(), z || (tVar instanceof nq4), (((String) tVar.u) != null) && !k90Var.n.isEmpty(), k90Var.l));
                try {
                    errorStream = httpURLConnectionB.getInputStream();
                } catch (Exception e) {
                    if (!(e instanceof IllegalArgumentException) && !(e instanceof IOException)) {
                        throw e;
                    }
                    qe8 qe8Var = qe8.WARNING;
                    o66 o66Var = new o66(qe8Var, e, (byte) 0);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8 se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str = (String) o66Var.b();
                                Log.d(strL, str);
                            }
                            try {
                                errorStream = httpURLConnectionB.getErrorStream();
                            } catch (NullPointerException e2) {
                                throw new wja(e2.getMessage(), e2);
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) o66Var.b());
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 3:
                            se8 se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 4:
                            se8 se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 5:
                            se8 se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str = (String) o66Var.b();
                                Log.d(strL, str);
                            }
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) o66Var.b());
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 7:
                            se8 se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 8:
                            se8 se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str = (String) o66Var.b();
                                Log.d(strL, str);
                            }
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 9:
                            se8 se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str = (String) o66Var.b();
                                Log.d(strL, str);
                            }
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 10:
                            se8 se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 11:
                            se8 se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) o66Var.b());
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) o66Var.b());
                            errorStream = httpURLConnectionB.getErrorStream();
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                }
                InputStream inputStream = errorStream;
                try {
                    se8 se8Var11 = se8.DEBUG;
                    se8 se8Var12 = m23.a;
                    if (se8Var12.compareTo(se8Var11) <= 0) {
                        Log.d("[Purchases] - " + se8Var11.name(), String.format("API request started: %s %s%s", Arrays.copyOf(new Object[]{httpURLConnectionB.getRequestMethod(), url.getHost(), strF}, 3)));
                    }
                    int responseCode = httpURLConnectionB.getResponseCode();
                    if (inputStream != null) {
                        bArrJ = tl8.J(inputStream);
                        inputStream.close();
                    } else {
                        bArrJ = null;
                    }
                    httpURLConnectionB.disconnect();
                    if (responseCode == -1) {
                        w46.k("HTTP Response has no valid status code");
                        return null;
                    }
                    if (se8Var12.compareTo(se8Var11) <= 0) {
                        Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), String.format("API request completed with status: %s %s%s %s", Arrays.copyOf(new Object[]{httpURLConnectionB.getRequestMethod(), url.getHost(), strF, Integer.valueOf(responseCode)}, 4)));
                    }
                    sz4Var.j(Integer.valueOf(responseCode));
                    if (bArrJ == null) {
                        if (responseCode != 204 || !tVar.d()) {
                            w46.k("HTTP Response payload is null");
                            return null;
                        }
                        bArrJ = new byte[0];
                    }
                    u66 t66Var = (!tVar.d() || 200 > responseCode || responseCode >= 400) ? new t66(new String(bArrJ, g52.a)) : new s66(bArrJ);
                    if (t66Var instanceof t66) {
                        str2 = ((t66) t66Var).a;
                    } else {
                        if (!(t66Var instanceof s66)) {
                            qp3.c();
                            return null;
                        }
                        str2 = "";
                    }
                    String str8 = (String) linkedHashMap.get("Authorization");
                    if (!zW || 200 > responseCode || responseCode >= 400) {
                        str3 = str2;
                        i = 4;
                        o2fVarA = m2f.a;
                    } else if (!tVar.d()) {
                        str3 = str2;
                        i = 4;
                        y9e y9eVar2 = (y9e) this.d;
                        String headerField = httpURLConnectionB.getHeaderField("X-Signature");
                        byte[] bytes = str3.getBytes(g52.a);
                        bytes.getClass();
                        String strD = d(httpURLConnectionB);
                        String headerField2 = httpURLConnectionB.getHeaderField("X-RevenueCat-ETag");
                        strF.getClass();
                        o2fVarA = y9eVar2.A(strF, headerField, str6, strD, headerField2, str7, str8, new i36(bytes, (byte) 1));
                    } else if (responseCode == 204 && bArrJ.length == 0) {
                        y9e y9eVar3 = (y9e) this.d;
                        String headerField3 = httpURLConnectionB.getHeaderField("X-Signature");
                        String strD2 = d(httpURLConnectionB);
                        String headerField4 = httpURLConnectionB.getHeaderField("X-RevenueCat-ETag");
                        strF.getClass();
                        o2fVarA = y9eVar3.A(strF, headerField3, str6, strD2, headerField4, null, str8, new i36(new byte[0], (byte) 1));
                        str3 = str2;
                        i = 4;
                    } else {
                        String headerField5 = httpURLConnectionB.getHeaderField("X-Signature");
                        String strD3 = d(httpURLConnectionB);
                        String headerField6 = httpURLConnectionB.getHeaderField("X-RevenueCat-ETag");
                        strF.getClass();
                        str3 = str2;
                        i = 4;
                        o2fVarA = y9eVar.A(strF, headerField5, str6, strD3, headerField6, null, str8, new ghe((Object) bArrJ, (Object) strF, (byte) 10));
                    }
                    boolean z4 = o2fVarA instanceof k2f;
                    if (z4) {
                        String strD4 = d(httpURLConnectionB);
                        oa0Var.p(o2fVarA, strD4 != null ? new Date(Long.parseLong(strD4)) : null);
                    }
                    String headerField7 = httpURLConnectionB.getHeaderField("x-revenuecat-fortress");
                    if (headerField7 != null) {
                        lowerCase = headerField7.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } else {
                        lowerCase = str4;
                    }
                    boolean zI = e77.i(lowerCase, "true");
                    if (tVar.d()) {
                        r66 r66Var = r66.BACKEND;
                        String strD5 = d(httpURLConnectionB);
                        return new v66(responseCode, t66Var, r66Var, (Date) (strD5 != null ? new Date(Long.parseLong(strD5)) : str4), o2fVarA, zI, z);
                    }
                    pe8 pe8Var = (pe8) this.b;
                    String headerField8 = httpURLConnectionB.getHeaderField("X-RevenueCat-ETag");
                    String string2 = url2.toString();
                    string2.getClass();
                    String strD6 = d(httpURLConnectionB);
                    ?? date = strD6 != null ? new Date(Long.parseLong(strD6)) : str4;
                    int i2 = i;
                    v66 v66Var4 = new v66(responseCode, str3, r66.BACKEND, (Date) date, o2fVarA, zI, z);
                    ?? r3 = date;
                    if (headerField8 == null) {
                        str4 = v66Var4;
                        v66Var2 = str4;
                    } else if (responseCode == 304) {
                        String string3 = ((SharedPreferences) ((zj7) pe8Var.q).getValue()).getString(string2, str4);
                        if (string3 == null || (il4VarL = e9e.l(string3)) == null || (strK = ((b13) pe8Var.t).k(string2, il4VarL.g)) == null) {
                            v66Var3 = str4;
                        } else {
                            int i3 = il4VarL.b;
                            r66 r66Var2 = r66.CACHE;
                            Date date2 = il4VarL.c;
                            int i4 = ll4.a[il4VarL.d.ordinal()];
                            if (i4 == 1) {
                                k2fVar = m2f.a;
                            } else if (i4 == 2) {
                                k2fVar = n2f.a;
                            } else {
                                if (i4 != 3 && i4 != i2) {
                                    qp3.c();
                                    return str4;
                                }
                                k2fVar = new k2f(l2f.UNKNOWN);
                            }
                            v66Var3 = new v66(i3, strK, r66Var2, date2, k2fVar, il4VarL.e, il4VarL.f);
                        }
                        if (v66Var3 != 0) {
                            ?? r17 = r3 == 0 ? v66Var3.d : r3;
                            int i5 = v66Var3.a;
                            u66 u66Var = v66Var3.b;
                            r66 r66Var3 = v66Var3.c;
                            boolean z5 = v66Var3.f;
                            boolean z6 = v66Var3.g;
                            u66Var.getClass();
                            r66Var3.getClass();
                            v66Var2 = new v66(i5, u66Var, r66Var3, (Date) r17, o2fVarA, z5, z6);
                        } else {
                            v66Var2 = str4;
                        }
                        if (v66Var2 == 0) {
                            if (z2) {
                                qe8 qe8Var2 = qe8.WARNING;
                                zh zhVar = new zh(qe8Var2, v66Var4, (byte) 13);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        if (se8Var12.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            str5 = (String) zhVar.b();
                                            Log.d(strL2, str5);
                                            v66Var2 = v66Var4;
                                        }
                                        str4 = v66Var4;
                                        v66Var2 = str4;
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) zhVar.b());
                                        v66Var2 = v66Var4;
                                        break;
                                    case 3:
                                        se8 se8Var13 = se8.WARN;
                                        if (se8Var12.compareTo(se8Var13) <= 0) {
                                            Log.w(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                                            v66Var2 = v66Var4;
                                        }
                                        str4 = v66Var4;
                                        v66Var2 = str4;
                                        break;
                                    case 4:
                                        se8 se8Var14 = se8.INFO;
                                        if (se8Var12.compareTo(se8Var14) <= 0) {
                                            Log.i(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                                            v66Var2 = v66Var4;
                                        }
                                        str4 = v66Var4;
                                        v66Var2 = str4;
                                        break;
                                    case 5:
                                        if (se8Var12.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            str5 = (String) zhVar.b();
                                            Log.d(strL2, str5);
                                            v66Var2 = v66Var4;
                                        }
                                        str4 = v66Var4;
                                        v66Var2 = str4;
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) zhVar.b());
                                        v66Var2 = v66Var4;
                                        break;
                                    case 7:
                                        se8 se8Var15 = se8.INFO;
                                        if (se8Var12.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                                            v66Var2 = v66Var4;
                                        }
                                        str4 = v66Var4;
                                        v66Var2 = str4;
                                        break;
                                    case 8:
                                        if (se8Var12.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            str5 = (String) zhVar.b();
                                            Log.d(strL2, str5);
                                            v66Var2 = v66Var4;
                                        }
                                        str4 = v66Var4;
                                        v66Var2 = str4;
                                        break;
                                    case 9:
                                        if (se8Var12.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            str5 = (String) zhVar.b();
                                            Log.d(strL2, str5);
                                            v66Var2 = v66Var4;
                                        }
                                        str4 = v66Var4;
                                        v66Var2 = str4;
                                        break;
                                    case 10:
                                        se8 se8Var16 = se8.WARN;
                                        if (se8Var12.compareTo(se8Var16) <= 0) {
                                            Log.w(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                                            v66Var2 = v66Var4;
                                        }
                                        str4 = v66Var4;
                                        v66Var2 = str4;
                                        break;
                                    case 11:
                                        se8 se8Var17 = se8.WARN;
                                        if (se8Var12.compareTo(se8Var17) <= 0) {
                                            Log.w(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                                            v66Var2 = v66Var4;
                                        }
                                        str4 = v66Var4;
                                        v66Var2 = str4;
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) zhVar.b());
                                        v66Var2 = v66Var4;
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8 se8Var18 = se8.WARN;
                                        if (se8Var12.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) zhVar.b());
                                            v66Var2 = v66Var4;
                                        }
                                        str4 = v66Var4;
                                        v66Var2 = str4;
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) zhVar.b());
                                        v66Var2 = v66Var4;
                                        break;
                                    default:
                                        qp3.c();
                                        return str4;
                                }
                            } else {
                                v66Var2 = str4;
                            }
                        }
                    } else {
                        if (responseCode == 304 || responseCode >= 500 || z4) {
                            str4 = v66Var4;
                        } else {
                            synchronized (pe8Var) {
                                Long lN = ((b13) pe8Var.t).n(string2, v66Var4.h);
                                if (lN != null) {
                                    str4 = v66Var4;
                                    ((SharedPreferences) ((zj7) pe8Var.q).getValue()).edit().putString(string2, new il4(new jl4(headerField8, new Date()), responseCode, r3, o2fVarA.a(), zI, z, lN.longValue()).a()).apply();
                                } else {
                                    str4 = v66Var4;
                                }
                            }
                        }
                        v66Var2 = str4;
                    }
                    return v66Var2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        httpURLConnectionB.disconnect();
                        throw th2;
                    }
                }
            } catch (MalformedURLException e3) {
                e = e3;
                v66Var = null;
                w46.n(e);
                return v66Var;
            }
        } catch (MalformedURLException e4) {
            e = e4;
            v66Var = null;
        }
    }

    public final Serializable g(String str, String str2, String str3, String str4, File file) throws Throwable {
        File file2 = new File(file, str3 + '.' + str4);
        File fileCreateTempFile = File.createTempFile("rc_paywall_font_download_", ".".concat(str4), file);
        try {
            hi2 hi2Var = (hi2) this.c;
            fileCreateTempFile.getClass();
            qqh.d(hi2Var, str, fileCreateTempFile);
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(yb5.k0(fileCreateTempFile));
            bArrDigest.getClass();
            String strW0 = leg.W0(bArrDigest);
            if (strW0.equalsIgnoreCase(str2)) {
                if (!fileCreateTempFile.renameTo(file2)) {
                    yb5.i0(fileCreateTempFile, file2);
                    fileCreateTempFile.delete();
                }
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.d("[Purchases] - " + se8Var.name(), "Font downloaded successfully from ".concat(str));
                }
                return file2;
            }
            fileCreateTempFile.delete();
            Log.e("[Purchases] - ERROR", "Downloaded font file is corrupt for " + str + ". expected=" + str2 + ", actual=" + strW0);
            return new acd(new IOException("Downloaded font file is corrupt for ".concat(str)));
        } catch (IOException e) {
            if (fileCreateTempFile.exists()) {
                fileCreateTempFile.delete();
            }
            StringBuilder sbU = lra.u("Error downloading font from ", str, ": ");
            sbU.append(e.getMessage());
            Log.e("[Purchases] - ERROR", sbU.toString());
            return new acd(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:119:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:125:0x020d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0210  */
    /* JADX WARN: Code duplicated, block: B:128:0x0214  */
    /* JADX WARN: Code duplicated, block: B:130:0x0219  */
    /* JADX WARN: Code duplicated, block: B:131:0x021c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0220  */
    /* JADX WARN: Code duplicated, block: B:135:0x0226  */
    /* JADX WARN: Code duplicated, block: B:138:0x0236 A[Catch: RuntimeException -> 0x03c7, TryCatch #5 {RuntimeException -> 0x03c7, blocks: (B:136:0x022a, B:138:0x0236, B:141:0x023d), top: B:426:0x022a }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0239  */
    /* JADX WARN: Code duplicated, block: B:146:0x0259 A[PHI: r5 r12
      0x0259: PHI (r5v22 int) = (r5v19 int), (r5v19 int), (r5v23 int), (r5v23 int) binds: [B:278:0x0686, B:281:0x06a0, B:229:0x04e6, B:145:0x0256] A[DONT_GENERATE, DONT_INLINE]
      0x0259: PHI (r12v7 ??) = (r12v5 ??), (r12v5 ??), (r12v14 ?? I:??[boolean, int, float, short, byte, char]), (r12v3 ??) binds: [B:278:0x0686, B:281:0x06a0, B:229:0x04e6, B:145:0x0256] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:187:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:192:0x0424 A[Catch: all -> 0x0676, TryCatch #6 {, blocks: (B:190:0x041a, B:192:0x0424, B:196:0x0445, B:199:0x044c, B:201:0x0454, B:203:0x045f), top: B:428:0x041a }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0441  */
    /* JADX WARN: Code duplicated, block: B:196:0x0445 A[Catch: all -> 0x0676, TRY_LEAVE, TryCatch #6 {, blocks: (B:190:0x041a, B:192:0x0424, B:196:0x0445, B:199:0x044c, B:201:0x0454, B:203:0x045f), top: B:428:0x041a }] */
    /* JADX WARN: Code duplicated, block: B:199:0x044c A[Catch: all -> 0x0676, TRY_ENTER, TryCatch #6 {, blocks: (B:190:0x041a, B:192:0x0424, B:196:0x0445, B:199:0x044c, B:201:0x0454, B:203:0x045f), top: B:428:0x041a }] */
    /* JADX WARN: Code duplicated, block: B:201:0x0454 A[Catch: all -> 0x0676, TryCatch #6 {, blocks: (B:190:0x041a, B:192:0x0424, B:196:0x0445, B:199:0x044c, B:201:0x0454, B:203:0x045f), top: B:428:0x041a }] */
    /* JADX WARN: Code duplicated, block: B:202:0x045e  */
    /* JADX WARN: Code duplicated, block: B:225:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:227:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:229:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:230:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:231:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:233:0x0502  */
    /* JADX WARN: Code duplicated, block: B:234:0x0518  */
    /* JADX WARN: Code duplicated, block: B:235:0x0525  */
    /* JADX WARN: Code duplicated, block: B:237:0x052f  */
    /* JADX WARN: Code duplicated, block: B:238:0x0545  */
    /* JADX WARN: Code duplicated, block: B:240:0x054f  */
    /* JADX WARN: Code duplicated, block: B:241:0x0565  */
    /* JADX WARN: Code duplicated, block: B:243:0x056f  */
    /* JADX WARN: Code duplicated, block: B:244:0x0585  */
    /* JADX WARN: Code duplicated, block: B:246:0x058f  */
    /* JADX WARN: Code duplicated, block: B:247:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:249:0x05af  */
    /* JADX WARN: Code duplicated, block: B:250:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:251:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:253:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:254:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:256:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:257:0x0610  */
    /* JADX WARN: Code duplicated, block: B:259:0x061a  */
    /* JADX WARN: Code duplicated, block: B:260:0x062f  */
    /* JADX WARN: Code duplicated, block: B:261:0x063b  */
    /* JADX WARN: Code duplicated, block: B:263:0x0645  */
    /* JADX WARN: Code duplicated, block: B:265:0x065c  */
    /* JADX WARN: Code duplicated, block: B:267:0x066c  */
    /* JADX WARN: Code duplicated, block: B:268:0x0673  */
    /* JADX WARN: Code duplicated, block: B:272:0x0679  */
    /* JADX WARN: Code duplicated, block: B:276:0x0681  */
    /* JADX WARN: Code duplicated, block: B:277:0x0684  */
    /* JADX WARN: Code duplicated, block: B:279:0x0688  */
    /* JADX WARN: Code duplicated, block: B:281:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:282:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:283:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:285:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:286:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:287:0x06df  */
    /* JADX WARN: Code duplicated, block: B:289:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:290:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:292:0x0709  */
    /* JADX WARN: Code duplicated, block: B:293:0x071f  */
    /* JADX WARN: Code duplicated, block: B:295:0x0729  */
    /* JADX WARN: Code duplicated, block: B:297:0x073f  */
    /* JADX WARN: Code duplicated, block: B:299:0x0749  */
    /* JADX WARN: Code duplicated, block: B:300:0x075b  */
    /* JADX WARN: Code duplicated, block: B:302:0x0765  */
    /* JADX WARN: Code duplicated, block: B:303:0x077b  */
    /* JADX WARN: Code duplicated, block: B:304:0x0788  */
    /* JADX WARN: Code duplicated, block: B:306:0x0792  */
    /* JADX WARN: Code duplicated, block: B:307:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:309:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:310:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:312:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:313:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:314:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:316:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:318:0x080d A[LOOP:0: B:59:0x00cb->B:318:0x080d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:320:0x081c  */
    /* JADX WARN: Code duplicated, block: B:322:0x0826  */
    /* JADX WARN: Code duplicated, block: B:324:0x0841  */
    /* JADX WARN: Code duplicated, block: B:327:0x085b  */
    /* JADX WARN: Code duplicated, block: B:329:0x0860  */
    /* JADX WARN: Code duplicated, block: B:331:0x0866  */
    /* JADX WARN: Code duplicated, block: B:333:0x086c  */
    /* JADX WARN: Code duplicated, block: B:335:0x0880  */
    /* JADX WARN: Code duplicated, block: B:337:0x0884  */
    /* JADX WARN: Code duplicated, block: B:338:0x0891  */
    /* JADX WARN: Code duplicated, block: B:340:0x089b  */
    /* JADX WARN: Code duplicated, block: B:341:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:342:0x08be  */
    /* JADX WARN: Code duplicated, block: B:344:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:345:0x08de  */
    /* JADX WARN: Code duplicated, block: B:347:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:348:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:350:0x0908  */
    /* JADX WARN: Code duplicated, block: B:352:0x091e  */
    /* JADX WARN: Code duplicated, block: B:354:0x0928  */
    /* JADX WARN: Code duplicated, block: B:355:0x093a  */
    /* JADX WARN: Code duplicated, block: B:357:0x0944  */
    /* JADX WARN: Code duplicated, block: B:358:0x095a  */
    /* JADX WARN: Code duplicated, block: B:359:0x0967  */
    /* JADX WARN: Code duplicated, block: B:361:0x0971  */
    /* JADX WARN: Code duplicated, block: B:362:0x0983  */
    /* JADX WARN: Code duplicated, block: B:364:0x098d  */
    /* JADX WARN: Code duplicated, block: B:365:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:367:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:368:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:369:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:371:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:373:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:375:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:380:0x0a3e  */
    /* JADX WARN: Code duplicated, block: B:404:0x0a9b  */
    /* JADX WARN: Code duplicated, block: B:406:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:408:0x0ab4  */
    /* JADX WARN: Code duplicated, block: B:428:0x041a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x046e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x0464 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:443:0x0ab8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x081a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:144:0x0253. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:228:0x04e3. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r12v10, types: [byte] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3, types: [int] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v187 */
    /* JADX WARN: Type inference failed for: r4v50 */
    public final v66 h(URL url, t tVar, Map map, List list, Map map2, boolean z, List list2, int i, boolean z2, String str) throws Throwable {
        i iVarU;
        String str2;
        o1d o1dVar;
        IOException iOException;
        i iVar;
        Integer num;
        int iIntValue;
        ?? r12;
        o2f o2fVar;
        Date date;
        Date date2;
        boolean z3;
        v66 v66Var;
        Integer num2;
        int iIntValue2;
        int i2;
        Object m66Var;
        Object obj;
        boolean z4;
        v66 v66Var2;
        n66 n66Var;
        v66 v66Var3;
        int i3;
        ?? r2;
        qe8 qe8Var;
        ec ecVar;
        se8 se8Var;
        String strL;
        String str3;
        se8 se8Var2;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        v66 v66VarK;
        IOException iOException2;
        int i4;
        Object hVar;
        h hVar2;
        i iVarA;
        qe8 qe8Var2;
        ah0 ah0Var;
        se8 se8Var11;
        String strL2;
        String str4;
        se8 se8Var12;
        se8 se8Var13;
        se8 se8Var14;
        se8 se8Var15;
        se8 se8Var16;
        se8 se8Var17;
        se8 se8Var18;
        se8 se8Var19;
        se8 se8Var20;
        i iVar2;
        ai2 ai2Var;
        char c;
        r1g r1gVar;
        String string;
        p1g p1gVar;
        Boolean boolValueOf;
        LinkedHashMap linkedHashMap;
        Object obj2;
        ?? r0;
        Object obj3;
        q1g q1gVar;
        boolean zB;
        i iVarU2;
        qe8 qe8Var3;
        j jVar;
        se8 se8Var21;
        se8 se8Var22;
        se8 se8Var23;
        se8 se8Var24;
        se8 se8Var25;
        se8 se8Var26;
        se8 se8Var27;
        se8 se8Var28;
        se8 se8Var29;
        se8 se8Var30;
        Object systemService;
        ConnectivityManager connectivityManager;
        String strL3;
        String str5;
        Integer num3;
        int iIntValue3;
        this = this;
        Map map3 = map2;
        url.getClass();
        tVar.getClass();
        map3.getClass();
        String str6 = str == null ? (String) ((bkc) ((fsc) this.i).u).b() : str;
        np4 np4Var = np4.q;
        boolean z5 = false;
        ?? r4 = 1;
        boolean z6 = i == 0 && !(tVar instanceof nq4);
        ai2 ai2Var2 = (ai2) this.f;
        if (z6) {
            if ((tVar instanceof jq4) || tVar.equals(lq4.x) || tVar.equals(lq4.y) || (tVar instanceof kq4) || (tVar instanceof hq4) || (tVar instanceof oq4) || (tVar instanceof iq4) || tVar.equals(lq4.w) || (tVar instanceof mq4) || tVar.equals(pq4.w) || tVar.equals(lq4.z) || tVar.equals(lq4.A) || (tVar instanceof qq4) || tVar.equals(pq4.z) || tVar.equals(pq4.B) || tVar.equals(pq4.A)) {
                iVarU = e77.i(url.toString(), "https://api.revenuecat.com/") ? ai2Var2.u() : null;
            } else if (!tVar.equals(pq4.x) && !tVar.equals(pq4.y) && !(tVar instanceof nq4)) {
                qp3.c();
                return null;
            }
        }
        i iVar3 = iVarU;
        int i5 = 0;
        while (true) {
            int i6 = i5 + 1;
            URL url2 = iVar3 != null ? iVar3.b : url;
            boolean z7 = i > 0 ? r4 == true ? 1 : 0 : z5;
            LinkedHashMap linkedHashMapW = jk8.W(map3, np4Var);
            ai2 ai2Var3 = (ai2) this.h;
            Date date3 = new Date();
            w66 w66Var = w66.OTHER_RESULT;
            o1d o1dVar2 = new o1d();
            o1d o1dVar3 = new o1d();
            str2 = str6;
            o1d o1dVar4 = new o1d();
            np4 np4Var2 = np4Var;
            ai2 ai2Var4 = ai2Var3;
            try {
                sz4 sz4Var = new sz4(o1dVar2, (byte) 2);
                try {
                    oa0 oa0Var = new oa0(o1dVar3, o1dVar4, (byte) 7);
                    boolean z8 = r4 == true ? 1 : 0;
                    i6 = i6;
                    o1dVar = o1dVar2;
                    iVar = iVar3;
                    try {
                        v66 v66VarF = this.f(url2, z7, tVar, map, list, linkedHashMapW, z, sz4Var, oa0Var);
                        if (z6 && (num3 = (Integer) o1dVar.q) != null && 200 <= (iIntValue3 = num3.intValue()) && iIntValue3 < 400) {
                            w66Var = w66.SUCCESS_ON_MAIN_BACKEND;
                        }
                        ai2Var4.b0(url2.getHost(), w66Var);
                        o2fVar = (o2f) o1dVar3.q;
                        date = (Date) o1dVar4.q;
                        z3 = true;
                        v66Var = v66VarF;
                        date2 = date3;
                        iOException = null;
                        i2 = z8;
                    } catch (IOException e) {
                        e = e;
                        date3 = date3;
                        ai2Var4 = ai2Var4;
                        r12 = z8;
                        iOException = e;
                        try {
                            if ((iOException instanceof SocketTimeoutException) && z6) {
                                w66Var = w66.MAIN_SOURCE_TIMED_OUT;
                            }
                            if (z6 && (num2 = (Integer) o1dVar.q) != null && 200 <= (iIntValue2 = num2.intValue()) && iIntValue2 < 400) {
                                w66Var = w66.SUCCESS_ON_MAIN_BACKEND;
                            }
                            ai2Var4.b0(url2.getHost(), w66Var);
                            o2fVar = (o2f) o1dVar3.q;
                            date = (Date) o1dVar4.q;
                            date2 = date3;
                            z3 = false;
                            v66Var = null;
                            i2 = r12;
                        } catch (Throwable th) {
                            th = th;
                            if (z6 && (num = (Integer) o1dVar.q) != null && 200 <= (iIntValue = num.intValue()) && iIntValue < 400) {
                                w66Var = w66.SUCCESS_ON_MAIN_BACKEND;
                            }
                            ai2Var4.b0(url2.getHost(), w66Var);
                            l(url2, tVar, date3, false, null, (o2f) o1dVar3.q, (Date) o1dVar4.q, z, iOException);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        date3 = date3;
                        iOException = null;
                        ai2Var4 = ai2Var4;
                        if (z6) {
                            w66Var = w66.SUCCESS_ON_MAIN_BACKEND;
                        }
                        ai2Var4.b0(url2.getHost(), w66Var);
                        l(url2, tVar, date3, false, null, (o2f) o1dVar3.q, (Date) o1dVar4.q, z, iOException);
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    o1dVar = o1dVar2;
                    iVar = iVar3;
                    r12 = r4;
                    iOException = e;
                    if (iOException instanceof SocketTimeoutException) {
                        w66Var = w66.MAIN_SOURCE_TIMED_OUT;
                    }
                    if (z6) {
                        w66Var = w66.SUCCESS_ON_MAIN_BACKEND;
                    }
                    ai2Var4.b0(url2.getHost(), w66Var);
                    o2fVar = (o2f) o1dVar3.q;
                    date = (Date) o1dVar4.q;
                    date2 = date3;
                    z3 = false;
                    v66Var = null;
                    i2 = r12;
                    l(url2, tVar, date2, z3, v66Var, o2fVar, date, z, iOException);
                    if (iOException != null) {
                        m66Var = new n66(iOException);
                    } else {
                        m66Var = new m66(v66Var);
                    }
                    obj = m66Var;
                    z4 = obj instanceof n66;
                    if (!z4) {
                        if (obj instanceof m66) {
                            qp3.c();
                            return null;
                        }
                        v66Var2 = ((m66) obj).a;
                        if (v66Var2 == null) {
                        }
                        if (z4) {
                            if (!i(tVar, i, list2)) {
                                throw ((n66) obj).a;
                            }
                            v66VarK = k(list2, i, this, tVar, map, list, map2, z, z2, str2);
                            if (v66VarK.a >= 500) {
                                return v66VarK;
                            }
                        }
                        if (!(obj instanceof m66)) {
                            qp3.c();
                            return null;
                        }
                        v66Var3 = ((m66) obj).a;
                        if (v66Var3 != null) {
                            if (v66Var3.a < 500) {
                            }
                            fsc fscVar = (fsc) this.i;
                            i3 = v66Var3.a;
                            yh1 yh1Var = new yh1((Object) map2, (Object) this, (Object) str2, (byte) 3);
                            if (i3 == 401) {
                                r2 = 0;
                            } else {
                                r2 = 0;
                            }
                            if (r2 != 0) {
                                return h(url, tVar, map, list, map2, z, list2, i, true, str2);
                            }
                            return v66Var3;
                        }
                        qe8Var = qe8.WARNING;
                        ecVar = new ec(qe8Var, (byte) 17);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                    str3 = (String) ecVar.b();
                                    Log.d(strL, str3);
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                    str3 = (String) ecVar.b();
                                    Log.d(strL, str3);
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                    str3 = (String) ecVar.b();
                                    Log.d(strL, str3);
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                    str3 = (String) ecVar.b();
                                    Log.d(strL, str3);
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    n66Var = (n66) obj;
                    if (n66Var != null) {
                        iOException2 = n66Var.a;
                    } else {
                        iOException2 = null;
                    }
                    if (iVar != null) {
                        i4 = i6;
                        if (i4 < 5) {
                            iVar2 = iVar;
                        } else {
                            iVar2 = null;
                        }
                        if (iVar2 != null) {
                            ai2Var = (ai2) this.f;
                            if (iOException2 != null) {
                                try {
                                    systemService = ((ci1) ai2Var.v).q.getSystemService("connectivity");
                                    if (systemService instanceof ConnectivityManager) {
                                        connectivityManager = (ConnectivityManager) systemService;
                                    } else {
                                        connectivityManager = null;
                                    }
                                    if (connectivityManager == null) {
                                    }
                                    c = 0;
                                } catch (RuntimeException e3) {
                                    c = 0;
                                    se8 se8Var31 = se8.VERBOSE;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        Log.v(bjb.l(se8Var31, new StringBuilder("[Purchases] - ")), "Could not determine device connectivity, assuming online: " + e3);
                                    }
                                }
                                r1gVar = (r1g) ai2Var.u;
                                String str7 = iVar2.a.b.a;
                                StringBuilder sb = new StringBuilder();
                                char[] cArr = new char[i2];
                                cArr[c] = '/';
                                sb.append(xcg.A1(str7, cArr));
                                sb.append("/v1/health/connectivity");
                                string = sb.toString();
                                synchronized (r1gVar.b) {
                                    p1gVar = (p1g) r1gVar.d.get(string);
                                    if (p1gVar != null) {
                                        boolValueOf = Boolean.valueOf(p1gVar.b());
                                        if (new Date().getTime() - p1gVar.a() >= 10000) {
                                            boolValueOf = null;
                                        }
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (boolValueOf != null) {
                                        zB = boolValueOf.booleanValue();
                                    } else {
                                        linkedHashMap = r1gVar.c;
                                        obj2 = linkedHashMap.get(string);
                                        if (obj2 == null) {
                                            q1g q1gVar2 = new q1g();
                                            linkedHashMap.put(string, q1gVar2);
                                            r0 = i2;
                                            obj3 = q1gVar2;
                                        } else {
                                            r0 = c;
                                            obj3 = obj2;
                                        }
                                        q1gVar = (q1g) obj3;
                                        if (r0 != 0) {
                                            try {
                                                q1gVar.c(r1gVar.a(string));
                                                synchronized (r1gVar.b) {
                                                    r1gVar.d.put(string, new p1g(new Date().getTime(), q1gVar.b()));
                                                    r1gVar.c.remove(string);
                                                    q1gVar.a().countDown();
                                                    zB = q1gVar.b();
                                                }
                                            } catch (Throwable th3) {
                                                synchronized (r1gVar.b) {
                                                    r1gVar.d.put(string, new p1g(new Date().getTime(), q1gVar.b()));
                                                    r1gVar.c.remove(string);
                                                    q1gVar.a().countDown();
                                                    throw th3;
                                                }
                                            }
                                        } else {
                                            q1gVar.a().await();
                                            zB = q1gVar.b();
                                        }
                                    }
                                    if (zB) {
                                        qe8Var3 = qe8.DEBUG;
                                        i2 = 1;
                                        i2 = 1;
                                        jVar = new j(qe8Var3, iVar2, i2);
                                        switch (ye8.a[qe8Var3.ordinal()]) {
                                            case 1:
                                                se8Var21 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var21) <= 0) {
                                                    Log.d(bjb.l(se8Var21, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 2:
                                                Log.e("[Purchases] - ERROR", (String) jVar.b());
                                                hVar = g.u;
                                                break;
                                            case 3:
                                                se8Var22 = se8.WARN;
                                                if (m23.a.compareTo(se8Var22) <= 0) {
                                                    Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 4:
                                                se8Var23 = se8.INFO;
                                                if (m23.a.compareTo(se8Var23) <= 0) {
                                                    Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 5:
                                                se8Var24 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var24) <= 0) {
                                                    Log.d(bjb.l(se8Var24, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 6:
                                                Log.e("[Purchases] - ERROR", (String) jVar.b());
                                                hVar = g.u;
                                                break;
                                            case 7:
                                                se8Var25 = se8.INFO;
                                                if (m23.a.compareTo(se8Var25) <= 0) {
                                                    Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 8:
                                                se8Var26 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var26) <= 0) {
                                                    Log.d(bjb.l(se8Var26, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 9:
                                                se8Var27 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var27) <= 0) {
                                                    Log.d(bjb.l(se8Var27, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 10:
                                                se8Var28 = se8.WARN;
                                                if (m23.a.compareTo(se8Var28) <= 0) {
                                                    Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 11:
                                                se8Var29 = se8.WARN;
                                                if (m23.a.compareTo(se8Var29) <= 0) {
                                                    Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 12:
                                                Log.e("[Purchases] - ERROR", (String) jVar.b());
                                                hVar = g.u;
                                                break;
                                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                se8Var30 = se8.WARN;
                                                if (m23.a.compareTo(se8Var30) <= 0) {
                                                    Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 14:
                                                Log.e("[Purchases] - ERROR", (String) jVar.b());
                                                hVar = g.u;
                                                break;
                                            default:
                                                qp3.c();
                                                break;
                                        }
                                        if (iVarA == null) {
                                            if (z4) {
                                                if (!i(tVar, i, list2)) {
                                                    throw ((n66) obj).a;
                                                }
                                                v66VarK = k(list2, i, this, tVar, map, list, map2, z, z2, str2);
                                                if (v66VarK.a >= 500) {
                                                    return v66VarK;
                                                }
                                            }
                                            if (!(obj instanceof m66)) {
                                                qp3.c();
                                                return null;
                                            }
                                            v66Var3 = ((m66) obj).a;
                                            if (v66Var3 != null) {
                                                if (v66Var3.a < 500) {
                                                }
                                                fsc fscVar2 = (fsc) this.i;
                                                i3 = v66Var3.a;
                                                yh1 yh1Var2 = new yh1((Object) map2, (Object) this, (Object) str2, (byte) 3);
                                                if (i3 == 401) {
                                                    r2 = 0;
                                                } else {
                                                    r2 = 0;
                                                }
                                                if (r2 != 0) {
                                                    return h(url, tVar, map, list, map2, z, list2, i, true, str2);
                                                }
                                                return v66Var3;
                                            }
                                            qe8Var = qe8.WARNING;
                                            ecVar = new ec(qe8Var, (byte) 17);
                                            switch (ye8.a[qe8Var.ordinal()]) {
                                                case 1:
                                                    se8Var = se8.DEBUG;
                                                    if (m23.a.compareTo(se8Var) <= 0) {
                                                        strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                                        str3 = (String) ecVar.b();
                                                        Log.d(strL, str3);
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 2:
                                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 3:
                                                    se8Var2 = se8.WARN;
                                                    if (m23.a.compareTo(se8Var2) <= 0) {
                                                        Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 4:
                                                    se8Var3 = se8.INFO;
                                                    if (m23.a.compareTo(se8Var3) <= 0) {
                                                        Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 5:
                                                    se8Var4 = se8.DEBUG;
                                                    if (m23.a.compareTo(se8Var4) <= 0) {
                                                        strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                                        str3 = (String) ecVar.b();
                                                        Log.d(strL, str3);
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 6:
                                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 7:
                                                    se8Var5 = se8.INFO;
                                                    if (m23.a.compareTo(se8Var5) <= 0) {
                                                        Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 8:
                                                    se8Var6 = se8.DEBUG;
                                                    if (m23.a.compareTo(se8Var6) <= 0) {
                                                        strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                                        str3 = (String) ecVar.b();
                                                        Log.d(strL, str3);
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 9:
                                                    se8Var7 = se8.DEBUG;
                                                    if (m23.a.compareTo(se8Var7) <= 0) {
                                                        strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                                        str3 = (String) ecVar.b();
                                                        Log.d(strL, str3);
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 10:
                                                    se8Var8 = se8.WARN;
                                                    if (m23.a.compareTo(se8Var8) <= 0) {
                                                        Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 11:
                                                    se8Var9 = se8.WARN;
                                                    if (m23.a.compareTo(se8Var9) <= 0) {
                                                        Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 12:
                                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    se8Var10 = se8.WARN;
                                                    if (m23.a.compareTo(se8Var10) <= 0) {
                                                        Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 14:
                                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                default:
                                                    qp3.c();
                                                    return null;
                                            }
                                        }
                                        int i7 = i4;
                                        iVar3 = iVarA;
                                        i5 = i7;
                                        map3 = map2;
                                        str6 = str2;
                                        r4 = i2;
                                        np4Var = np4Var2;
                                        z5 = false;
                                    } else {
                                        i2 = 1;
                                        i2 = 1;
                                        ((wx3) ai2Var.t).e(iVar2.a);
                                        iVarU2 = ai2Var.u();
                                        if (iVarU2 != null) {
                                            hVar = new h(iVarU2);
                                        } else {
                                            hVar = g.v;
                                        }
                                    }
                                }
                            } else {
                                c = 0;
                                r1gVar = (r1g) ai2Var.u;
                                String str8 = iVar2.a.b.a;
                                StringBuilder sb2 = new StringBuilder();
                                char[] cArr2 = new char[i2];
                                cArr2[c] = '/';
                                sb2.append(xcg.A1(str8, cArr2));
                                sb2.append("/v1/health/connectivity");
                                string = sb2.toString();
                                synchronized (r1gVar.b) {
                                    p1gVar = (p1g) r1gVar.d.get(string);
                                    if (p1gVar != null) {
                                        boolValueOf = Boolean.valueOf(p1gVar.b());
                                        if (new Date().getTime() - p1gVar.a() >= 10000) {
                                            boolValueOf = null;
                                        }
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (boolValueOf != null) {
                                        zB = boolValueOf.booleanValue();
                                    } else {
                                        linkedHashMap = r1gVar.c;
                                        obj2 = linkedHashMap.get(string);
                                        if (obj2 == null) {
                                            q1g q1gVar3 = new q1g();
                                            linkedHashMap.put(string, q1gVar3);
                                            r0 = i2;
                                            obj3 = q1gVar3;
                                        } else {
                                            r0 = c;
                                            obj3 = obj2;
                                        }
                                        q1gVar = (q1g) obj3;
                                        if (r0 != 0) {
                                            q1gVar.c(r1gVar.a(string));
                                            synchronized (r1gVar.b) {
                                                r1gVar.d.put(string, new p1g(new Date().getTime(), q1gVar.b()));
                                                r1gVar.c.remove(string);
                                                q1gVar.a().countDown();
                                                zB = q1gVar.b();
                                            }
                                        } else {
                                            q1gVar.a().await();
                                            zB = q1gVar.b();
                                        }
                                    }
                                    if (zB) {
                                        qe8Var3 = qe8.DEBUG;
                                        i2 = 1;
                                        i2 = 1;
                                        jVar = new j(qe8Var3, iVar2, i2);
                                        switch (ye8.a[qe8Var3.ordinal()]) {
                                            case 1:
                                                se8Var21 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var21) <= 0) {
                                                    Log.d(bjb.l(se8Var21, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 2:
                                                Log.e("[Purchases] - ERROR", (String) jVar.b());
                                                hVar = g.u;
                                                break;
                                            case 3:
                                                se8Var22 = se8.WARN;
                                                if (m23.a.compareTo(se8Var22) <= 0) {
                                                    Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 4:
                                                se8Var23 = se8.INFO;
                                                if (m23.a.compareTo(se8Var23) <= 0) {
                                                    Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 5:
                                                se8Var24 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var24) <= 0) {
                                                    Log.d(bjb.l(se8Var24, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 6:
                                                Log.e("[Purchases] - ERROR", (String) jVar.b());
                                                hVar = g.u;
                                                break;
                                            case 7:
                                                se8Var25 = se8.INFO;
                                                if (m23.a.compareTo(se8Var25) <= 0) {
                                                    Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 8:
                                                se8Var26 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var26) <= 0) {
                                                    Log.d(bjb.l(se8Var26, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 9:
                                                se8Var27 = se8.DEBUG;
                                                if (m23.a.compareTo(se8Var27) <= 0) {
                                                    Log.d(bjb.l(se8Var27, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 10:
                                                se8Var28 = se8.WARN;
                                                if (m23.a.compareTo(se8Var28) <= 0) {
                                                    Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 11:
                                                se8Var29 = se8.WARN;
                                                if (m23.a.compareTo(se8Var29) <= 0) {
                                                    Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 12:
                                                Log.e("[Purchases] - ERROR", (String) jVar.b());
                                                hVar = g.u;
                                                break;
                                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                se8Var30 = se8.WARN;
                                                if (m23.a.compareTo(se8Var30) <= 0) {
                                                    Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                                }
                                                hVar = g.u;
                                                break;
                                            case 14:
                                                Log.e("[Purchases] - ERROR", (String) jVar.b());
                                                hVar = g.u;
                                                break;
                                            default:
                                                qp3.c();
                                                break;
                                        }
                                        if (iVarA == null) {
                                            if (z4) {
                                                if (!i(tVar, i, list2)) {
                                                    throw ((n66) obj).a;
                                                }
                                                v66VarK = k(list2, i, this, tVar, map, list, map2, z, z2, str2);
                                                if (v66VarK.a >= 500) {
                                                    return v66VarK;
                                                }
                                            }
                                            if (!(obj instanceof m66)) {
                                                qp3.c();
                                                return null;
                                            }
                                            v66Var3 = ((m66) obj).a;
                                            if (v66Var3 != null) {
                                                if (v66Var3.a < 500) {
                                                }
                                                fsc fscVar3 = (fsc) this.i;
                                                i3 = v66Var3.a;
                                                yh1 yh1Var3 = new yh1((Object) map2, (Object) this, (Object) str2, (byte) 3);
                                                if (i3 == 401) {
                                                    r2 = 0;
                                                } else {
                                                    r2 = 0;
                                                }
                                                if (r2 != 0) {
                                                    return h(url, tVar, map, list, map2, z, list2, i, true, str2);
                                                }
                                                return v66Var3;
                                            }
                                            qe8Var = qe8.WARNING;
                                            ecVar = new ec(qe8Var, (byte) 17);
                                            switch (ye8.a[qe8Var.ordinal()]) {
                                                case 1:
                                                    se8Var = se8.DEBUG;
                                                    if (m23.a.compareTo(se8Var) <= 0) {
                                                        strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                                        str3 = (String) ecVar.b();
                                                        Log.d(strL, str3);
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 2:
                                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 3:
                                                    se8Var2 = se8.WARN;
                                                    if (m23.a.compareTo(se8Var2) <= 0) {
                                                        Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 4:
                                                    se8Var3 = se8.INFO;
                                                    if (m23.a.compareTo(se8Var3) <= 0) {
                                                        Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 5:
                                                    se8Var4 = se8.DEBUG;
                                                    if (m23.a.compareTo(se8Var4) <= 0) {
                                                        strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                                        str3 = (String) ecVar.b();
                                                        Log.d(strL, str3);
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 6:
                                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 7:
                                                    se8Var5 = se8.INFO;
                                                    if (m23.a.compareTo(se8Var5) <= 0) {
                                                        Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 8:
                                                    se8Var6 = se8.DEBUG;
                                                    if (m23.a.compareTo(se8Var6) <= 0) {
                                                        strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                                        str3 = (String) ecVar.b();
                                                        Log.d(strL, str3);
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 9:
                                                    se8Var7 = se8.DEBUG;
                                                    if (m23.a.compareTo(se8Var7) <= 0) {
                                                        strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                                        str3 = (String) ecVar.b();
                                                        Log.d(strL, str3);
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 10:
                                                    se8Var8 = se8.WARN;
                                                    if (m23.a.compareTo(se8Var8) <= 0) {
                                                        Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 11:
                                                    se8Var9 = se8.WARN;
                                                    if (m23.a.compareTo(se8Var9) <= 0) {
                                                        Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 12:
                                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                    se8Var10 = se8.WARN;
                                                    if (m23.a.compareTo(se8Var10) <= 0) {
                                                        Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                                    }
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                case 14:
                                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                                default:
                                                    qp3.c();
                                                    return null;
                                            }
                                        }
                                        int i8 = i4;
                                        iVar3 = iVarA;
                                        i5 = i8;
                                        map3 = map2;
                                        str6 = str2;
                                        r4 = i2;
                                        np4Var = np4Var2;
                                        z5 = false;
                                    } else {
                                        i2 = 1;
                                        i2 = 1;
                                        ((wx3) ai2Var.t).e(iVar2.a);
                                        iVarU2 = ai2Var.u();
                                        if (iVarU2 != null) {
                                            hVar = new h(iVarU2);
                                        } else {
                                            hVar = g.v;
                                        }
                                    }
                                }
                            }
                            iVarA = null;
                            i2 = i2;
                            if (iVarA == null) {
                                if (z4) {
                                    if (!i(tVar, i, list2)) {
                                        throw ((n66) obj).a;
                                    }
                                    v66VarK = k(list2, i, this, tVar, map, list, map2, z, z2, str2);
                                    if (v66VarK.a >= 500) {
                                        return v66VarK;
                                    }
                                }
                                if (!(obj instanceof m66)) {
                                    qp3.c();
                                    return null;
                                }
                                v66Var3 = ((m66) obj).a;
                                if (v66Var3 != null) {
                                    if (v66Var3.a < 500) {
                                    }
                                    fsc fscVar4 = (fsc) this.i;
                                    i3 = v66Var3.a;
                                    yh1 yh1Var4 = new yh1((Object) map2, (Object) this, (Object) str2, (byte) 3);
                                    if (i3 == 401) {
                                        r2 = 0;
                                    } else {
                                        r2 = 0;
                                    }
                                    if (r2 != 0) {
                                        return h(url, tVar, map, list, map2, z, list2, i, true, str2);
                                    }
                                    return v66Var3;
                                }
                                qe8Var = qe8.WARNING;
                                ecVar = new ec(qe8Var, (byte) 17);
                                switch (ye8.a[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var) <= 0) {
                                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                            str3 = (String) ecVar.b();
                                            Log.d(strL, str3);
                                        }
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 3:
                                        se8Var2 = se8.WARN;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                        }
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 4:
                                        se8Var3 = se8.INFO;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                        }
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 5:
                                        se8Var4 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                            str3 = (String) ecVar.b();
                                            Log.d(strL, str3);
                                        }
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 7:
                                        se8Var5 = se8.INFO;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                        }
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 8:
                                        se8Var6 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                            str3 = (String) ecVar.b();
                                            Log.d(strL, str3);
                                        }
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 9:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                            str3 = (String) ecVar.b();
                                            Log.d(strL, str3);
                                        }
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 10:
                                        se8Var8 = se8.WARN;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                        }
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 11:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                        }
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                        }
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                        return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                    default:
                                        qp3.c();
                                        return null;
                                }
                            }
                            int i9 = i4;
                            iVar3 = iVarA;
                            i5 = i9;
                            map3 = map2;
                            str6 = str2;
                            r4 = i2;
                            np4Var = np4Var2;
                            z5 = false;
                        }
                        if (hVar instanceof h) {
                            hVar2 = (h) hVar;
                        } else {
                            hVar2 = null;
                        }
                        if (hVar2 != null) {
                            iVarA = hVar2.a();
                            qe8Var2 = qe8.DEBUG;
                            ah0Var = new ah0(qe8Var2, tVar, iVarA, (byte) 13);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var11 = se8.DEBUG;
                                    i2 = i2;
                                    if (m23.a.compareTo(se8Var11) <= 0) {
                                        strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                        str4 = (String) ah0Var.b();
                                        Log.d(strL2, str4);
                                        i2 = i2;
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    i2 = i2;
                                    break;
                                case 3:
                                    se8Var12 = se8.WARN;
                                    i2 = i2;
                                    if (m23.a.compareTo(se8Var12) <= 0) {
                                        Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                        i2 = i2;
                                    }
                                    break;
                                case 4:
                                    se8Var13 = se8.INFO;
                                    i2 = i2;
                                    if (m23.a.compareTo(se8Var13) <= 0) {
                                        Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                        i2 = i2;
                                    }
                                    break;
                                case 5:
                                    se8Var14 = se8.DEBUG;
                                    i2 = i2;
                                    if (m23.a.compareTo(se8Var14) <= 0) {
                                        strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                        str4 = (String) ah0Var.b();
                                        Log.d(strL2, str4);
                                        i2 = i2;
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    i2 = i2;
                                    break;
                                case 7:
                                    se8Var15 = se8.INFO;
                                    i2 = i2;
                                    if (m23.a.compareTo(se8Var15) <= 0) {
                                        Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                        i2 = i2;
                                    }
                                    break;
                                case 8:
                                    se8Var16 = se8.DEBUG;
                                    i2 = i2;
                                    if (m23.a.compareTo(se8Var16) <= 0) {
                                        strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                        str4 = (String) ah0Var.b();
                                        Log.d(strL2, str4);
                                        i2 = i2;
                                    }
                                    break;
                                case 9:
                                    se8Var17 = se8.DEBUG;
                                    i2 = i2;
                                    if (m23.a.compareTo(se8Var17) <= 0) {
                                        strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                        str4 = (String) ah0Var.b();
                                        Log.d(strL2, str4);
                                        i2 = i2;
                                    }
                                    break;
                                case 10:
                                    se8Var18 = se8.WARN;
                                    i2 = i2;
                                    if (m23.a.compareTo(se8Var18) <= 0) {
                                        Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                        i2 = i2;
                                    }
                                    break;
                                case 11:
                                    se8Var19 = se8.WARN;
                                    i2 = i2;
                                    if (m23.a.compareTo(se8Var19) <= 0) {
                                        Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                        i2 = i2;
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    i2 = i2;
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var20 = se8.WARN;
                                    i2 = i2;
                                    if (m23.a.compareTo(se8Var20) <= 0) {
                                        Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                        i2 = i2;
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    i2 = i2;
                                    break;
                                default:
                                    qp3.c();
                                    iVarA = null;
                                    i2 = i2;
                                    break;
                            }
                        } else {
                            iVarA = null;
                            i2 = i2;
                        }
                        if (iVarA == null) {
                            if (z4) {
                                if (!i(tVar, i, list2)) {
                                    throw ((n66) obj).a;
                                }
                                v66VarK = k(list2, i, this, tVar, map, list, map2, z, z2, str2);
                                if (v66VarK.a >= 500) {
                                    return v66VarK;
                                }
                            }
                            if (!(obj instanceof m66)) {
                                qp3.c();
                                return null;
                            }
                            v66Var3 = ((m66) obj).a;
                            if (v66Var3 != null) {
                                if (v66Var3.a < 500) {
                                }
                                fsc fscVar5 = (fsc) this.i;
                                i3 = v66Var3.a;
                                yh1 yh1Var5 = new yh1((Object) map2, (Object) this, (Object) str2, (byte) 3);
                                if (i3 == 401) {
                                    r2 = 0;
                                } else {
                                    r2 = 0;
                                }
                                if (r2 != 0) {
                                    return h(url, tVar, map, list, map2, z, list2, i, true, str2);
                                }
                                return v66Var3;
                            }
                            qe8Var = qe8.WARNING;
                            ecVar = new ec(qe8Var, (byte) 17);
                            switch (ye8.a[qe8Var.ordinal()]) {
                                case 1:
                                    se8Var = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        str3 = (String) ecVar.b();
                                        Log.d(strL, str3);
                                    }
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 3:
                                    se8Var2 = se8.WARN;
                                    if (m23.a.compareTo(se8Var2) <= 0) {
                                        Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                    }
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 4:
                                    se8Var3 = se8.INFO;
                                    if (m23.a.compareTo(se8Var3) <= 0) {
                                        Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                    }
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 5:
                                    se8Var4 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var4) <= 0) {
                                        strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                        str3 = (String) ecVar.b();
                                        Log.d(strL, str3);
                                    }
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 7:
                                    se8Var5 = se8.INFO;
                                    if (m23.a.compareTo(se8Var5) <= 0) {
                                        Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                    }
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 8:
                                    se8Var6 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var6) <= 0) {
                                        strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                        str3 = (String) ecVar.b();
                                        Log.d(strL, str3);
                                    }
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 9:
                                    se8Var7 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var7) <= 0) {
                                        strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                        str3 = (String) ecVar.b();
                                        Log.d(strL, str3);
                                    }
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 10:
                                    se8Var8 = se8.WARN;
                                    if (m23.a.compareTo(se8Var8) <= 0) {
                                        Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                    }
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 11:
                                    se8Var9 = se8.WARN;
                                    if (m23.a.compareTo(se8Var9) <= 0) {
                                        Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                    }
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var10 = se8.WARN;
                                    if (m23.a.compareTo(se8Var10) <= 0) {
                                        Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                    }
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                    return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                                default:
                                    qp3.c();
                                    return null;
                            }
                        }
                        int i10 = i4;
                        iVar3 = iVarA;
                        i5 = i10;
                        map3 = map2;
                        str6 = str2;
                        r4 = i2;
                        np4Var = np4Var2;
                        z5 = false;
                    } else {
                        i4 = i6;
                    }
                    hVar = null;
                    i2 = i2;
                    if (hVar instanceof h) {
                        hVar2 = (h) hVar;
                    } else {
                        hVar2 = null;
                    }
                    if (hVar2 != null) {
                        iVarA = hVar2.a();
                        qe8Var2 = qe8.DEBUG;
                        ah0Var = new ah0(qe8Var2, tVar, iVarA, (byte) 13);
                        switch (ye8.a[qe8Var2.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                i2 = i2;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                    str4 = (String) ah0Var.b();
                                    Log.d(strL2, str4);
                                    i2 = i2;
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                i2 = i2;
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                i2 = i2;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                    i2 = i2;
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                i2 = i2;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                    i2 = i2;
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                i2 = i2;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                    str4 = (String) ah0Var.b();
                                    Log.d(strL2, str4);
                                    i2 = i2;
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                i2 = i2;
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                i2 = i2;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                    i2 = i2;
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                i2 = i2;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                    str4 = (String) ah0Var.b();
                                    Log.d(strL2, str4);
                                    i2 = i2;
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                i2 = i2;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                    str4 = (String) ah0Var.b();
                                    Log.d(strL2, str4);
                                    i2 = i2;
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                i2 = i2;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                    i2 = i2;
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                i2 = i2;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                    i2 = i2;
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                i2 = i2;
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                i2 = i2;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                    i2 = i2;
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                i2 = i2;
                                break;
                            default:
                                qp3.c();
                                iVarA = null;
                                i2 = i2;
                                break;
                        }
                    } else {
                        iVarA = null;
                        i2 = i2;
                    }
                    if (iVarA == null) {
                        if (z4) {
                            if (!i(tVar, i, list2)) {
                                throw ((n66) obj).a;
                            }
                            v66VarK = k(list2, i, this, tVar, map, list, map2, z, z2, str2);
                            if (v66VarK.a >= 500) {
                                return v66VarK;
                            }
                        }
                        if (!(obj instanceof m66)) {
                            qp3.c();
                            return null;
                        }
                        v66Var3 = ((m66) obj).a;
                        if (v66Var3 != null) {
                            if (v66Var3.a < 500) {
                            }
                            fsc fscVar6 = (fsc) this.i;
                            i3 = v66Var3.a;
                            yh1 yh1Var6 = new yh1((Object) map2, (Object) this, (Object) str2, (byte) 3);
                            if (i3 == 401) {
                                r2 = 0;
                            } else {
                                r2 = 0;
                            }
                            if (r2 != 0) {
                                return h(url, tVar, map, list, map2, z, list2, i, true, str2);
                            }
                            return v66Var3;
                        }
                        qe8Var = qe8.WARNING;
                        ecVar = new ec(qe8Var, (byte) 17);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                    str3 = (String) ecVar.b();
                                    Log.d(strL, str3);
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                    str3 = (String) ecVar.b();
                                    Log.d(strL, str3);
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                    str3 = (String) ecVar.b();
                                    Log.d(strL, str3);
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                    str3 = (String) ecVar.b();
                                    Log.d(strL, str3);
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                                }
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
                            default:
                                qp3.c();
                                return null;
                        }
                    }
                    int i11 = i4;
                    iVar3 = iVarA;
                    i5 = i11;
                    map3 = map2;
                    str6 = str2;
                    r4 = i2;
                    np4Var = np4Var2;
                    z5 = false;
                } catch (Throwable th4) {
                    th = th4;
                    date3 = date3;
                    iOException = null;
                    ai2Var4 = ai2Var4;
                    o1dVar = o1dVar2;
                }
            } catch (IOException e4) {
                e = e4;
                o1dVar = o1dVar2;
            } catch (Throwable th5) {
                th = th5;
                o1dVar = o1dVar2;
                date3 = date3;
                iOException = null;
                ai2Var4 = ai2Var4;
            }
            l(url2, tVar, date2, z3, v66Var, o2fVar, date, z, iOException);
            if (iOException != null) {
                m66Var = new n66(iOException);
            } else {
                m66Var = new m66(v66Var);
            }
            obj = m66Var;
            z4 = obj instanceof n66;
            if (!z4) {
                n66Var = (n66) obj;
            } else {
                if (obj instanceof m66) {
                    qp3.c();
                    return null;
                }
                v66Var2 = ((m66) obj).a;
                if (v66Var2 == null && v66Var2.a >= 500) {
                    n66Var = null;
                }
            }
            if (n66Var != null) {
                iOException2 = n66Var.a;
            } else {
                iOException2 = null;
            }
            if (iVar != null) {
                i4 = i6;
                if (i4 < 5) {
                    iVar2 = iVar;
                } else {
                    iVar2 = null;
                }
                if (iVar2 != null) {
                    ai2Var = (ai2) this.f;
                    if (iOException2 != null) {
                        systemService = ((ci1) ai2Var.v).q.getSystemService("connectivity");
                        if (systemService instanceof ConnectivityManager) {
                            connectivityManager = (ConnectivityManager) systemService;
                        } else {
                            connectivityManager = null;
                        }
                        if (connectivityManager == null && connectivityManager.getActiveNetwork() == null) {
                            qe8 qe8Var4 = qe8.DEBUG;
                            j jVar2 = new j(qe8Var4, iVar2, (byte) 0);
                            switch (ye8.a[qe8Var4.ordinal()]) {
                                case 1:
                                    se8 se8Var32 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        strL3 = bjb.l(se8Var32, new StringBuilder("[Purchases] - "));
                                        str5 = (String) jVar2.b();
                                        Log.d(strL3, str5);
                                    }
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) jVar2.b());
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 3:
                                    se8 se8Var33 = se8.WARN;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.w(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) jVar2.b());
                                    }
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 4:
                                    se8 se8Var34 = se8.INFO;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        Log.i(bjb.l(se8Var34, new StringBuilder("[Purchases] - ")), (String) jVar2.b());
                                    }
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 5:
                                    se8 se8Var35 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        strL3 = bjb.l(se8Var35, new StringBuilder("[Purchases] - "));
                                        str5 = (String) jVar2.b();
                                        Log.d(strL3, str5);
                                    }
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) jVar2.b());
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 7:
                                    se8 se8Var36 = se8.INFO;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        Log.i(bjb.l(se8Var36, new StringBuilder("[Purchases] - ")), (String) jVar2.b());
                                    }
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 8:
                                    se8 se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL3 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str5 = (String) jVar2.b();
                                        Log.d(strL3, str5);
                                    }
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 9:
                                    se8 se8Var38 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        strL3 = bjb.l(se8Var38, new StringBuilder("[Purchases] - "));
                                        str5 = (String) jVar2.b();
                                        Log.d(strL3, str5);
                                    }
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 10:
                                    se8 se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) jVar2.b());
                                    }
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 11:
                                    se8 se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) jVar2.b());
                                    }
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) jVar2.b());
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8 se8Var41 = se8.WARN;
                                    if (m23.a.compareTo(se8Var41) <= 0) {
                                        Log.w(bjb.l(se8Var41, new StringBuilder("[Purchases] - ")), (String) jVar2.b());
                                    }
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) jVar2.b());
                                    hVar = g.t;
                                    i2 = i2;
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                            if (iVarA == null) {
                                int i12 = i4;
                                iVar3 = iVarA;
                                i5 = i12;
                                map3 = map2;
                                str6 = str2;
                                r4 = i2;
                                np4Var = np4Var2;
                                z5 = false;
                            }
                        } else {
                            c = 0;
                            r1gVar = (r1g) ai2Var.u;
                            String str9 = iVar2.a.b.a;
                            StringBuilder sb3 = new StringBuilder();
                            char[] cArr3 = new char[i2];
                            cArr3[c] = '/';
                            sb3.append(xcg.A1(str9, cArr3));
                            sb3.append("/v1/health/connectivity");
                            string = sb3.toString();
                            synchronized (r1gVar.b) {
                                p1gVar = (p1g) r1gVar.d.get(string);
                                if (p1gVar != null) {
                                    boolValueOf = Boolean.valueOf(p1gVar.b());
                                    if (new Date().getTime() - p1gVar.a() >= 10000) {
                                        boolValueOf = null;
                                    }
                                } else {
                                    boolValueOf = null;
                                }
                                if (boolValueOf != null) {
                                    zB = boolValueOf.booleanValue();
                                } else {
                                    linkedHashMap = r1gVar.c;
                                    obj2 = linkedHashMap.get(string);
                                    if (obj2 == null) {
                                        q1g q1gVar4 = new q1g();
                                        linkedHashMap.put(string, q1gVar4);
                                        r0 = i2;
                                        obj3 = q1gVar4;
                                    } else {
                                        r0 = c;
                                        obj3 = obj2;
                                    }
                                    q1gVar = (q1g) obj3;
                                    if (r0 != 0) {
                                        q1gVar.c(r1gVar.a(string));
                                        synchronized (r1gVar.b) {
                                            r1gVar.d.put(string, new p1g(new Date().getTime(), q1gVar.b()));
                                            r1gVar.c.remove(string);
                                        }
                                        q1gVar.a().countDown();
                                        zB = q1gVar.b();
                                    } else {
                                        q1gVar.a().await();
                                        zB = q1gVar.b();
                                    }
                                }
                            }
                            if (zB) {
                                qe8Var3 = qe8.DEBUG;
                                i2 = 1;
                                i2 = 1;
                                jVar = new j(qe8Var3, iVar2, i2);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            Log.d(bjb.l(se8Var21, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) jVar.b());
                                        hVar = g.u;
                                        break;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            Log.d(bjb.l(se8Var24, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) jVar.b());
                                        hVar = g.u;
                                        break;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            Log.d(bjb.l(se8Var26, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            Log.d(bjb.l(se8Var27, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) jVar.b());
                                        hVar = g.u;
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) jVar.b());
                                        hVar = g.u;
                                        break;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                if (iVarA == null) {
                                    int i13 = i4;
                                    iVar3 = iVarA;
                                    i5 = i13;
                                    map3 = map2;
                                    str6 = str2;
                                    r4 = i2;
                                    np4Var = np4Var2;
                                    z5 = false;
                                }
                            } else {
                                i2 = 1;
                                i2 = 1;
                                ((wx3) ai2Var.t).e(iVar2.a);
                                iVarU2 = ai2Var.u();
                                if (iVarU2 != null) {
                                    hVar = new h(iVarU2);
                                } else {
                                    hVar = g.v;
                                }
                            }
                        }
                    } else {
                        c = 0;
                        r1gVar = (r1g) ai2Var.u;
                        String str10 = iVar2.a.b.a;
                        StringBuilder sb4 = new StringBuilder();
                        char[] cArr4 = new char[i2];
                        cArr4[c] = '/';
                        sb4.append(xcg.A1(str10, cArr4));
                        sb4.append("/v1/health/connectivity");
                        string = sb4.toString();
                        synchronized (r1gVar.b) {
                            p1gVar = (p1g) r1gVar.d.get(string);
                            if (p1gVar != null) {
                                boolValueOf = Boolean.valueOf(p1gVar.b());
                                if (new Date().getTime() - p1gVar.a() >= 10000) {
                                    boolValueOf = null;
                                }
                            } else {
                                boolValueOf = null;
                            }
                            if (boolValueOf != null) {
                                zB = boolValueOf.booleanValue();
                            } else {
                                linkedHashMap = r1gVar.c;
                                obj2 = linkedHashMap.get(string);
                                if (obj2 == null) {
                                    q1g q1gVar5 = new q1g();
                                    linkedHashMap.put(string, q1gVar5);
                                    r0 = i2;
                                    obj3 = q1gVar5;
                                } else {
                                    r0 = c;
                                    obj3 = obj2;
                                }
                                q1gVar = (q1g) obj3;
                                if (r0 != 0) {
                                    q1gVar.c(r1gVar.a(string));
                                    synchronized (r1gVar.b) {
                                        r1gVar.d.put(string, new p1g(new Date().getTime(), q1gVar.b()));
                                        r1gVar.c.remove(string);
                                        q1gVar.a().countDown();
                                        zB = q1gVar.b();
                                    }
                                } else {
                                    q1gVar.a().await();
                                    zB = q1gVar.b();
                                }
                            }
                            if (zB) {
                                qe8Var3 = qe8.DEBUG;
                                i2 = 1;
                                i2 = 1;
                                jVar = new j(qe8Var3, iVar2, i2);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            Log.d(bjb.l(se8Var21, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) jVar.b());
                                        hVar = g.u;
                                        break;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            Log.d(bjb.l(se8Var24, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) jVar.b());
                                        hVar = g.u;
                                        break;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            Log.d(bjb.l(se8Var26, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            Log.d(bjb.l(se8Var27, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) jVar.b());
                                        hVar = g.u;
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) jVar.b());
                                        }
                                        hVar = g.u;
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) jVar.b());
                                        hVar = g.u;
                                        break;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                if (iVarA == null) {
                                    int i14 = i4;
                                    iVar3 = iVarA;
                                    i5 = i14;
                                    map3 = map2;
                                    str6 = str2;
                                    r4 = i2;
                                    np4Var = np4Var2;
                                    z5 = false;
                                }
                            } else {
                                i2 = 1;
                                i2 = 1;
                                ((wx3) ai2Var.t).e(iVar2.a);
                                iVarU2 = ai2Var.u();
                                if (iVarU2 != null) {
                                    hVar = new h(iVarU2);
                                } else {
                                    hVar = g.v;
                                }
                            }
                        }
                    }
                    iVarA = null;
                    i2 = i2;
                    if (iVarA == null) {
                        int i15 = i4;
                        iVar3 = iVarA;
                        i5 = i15;
                        map3 = map2;
                        str6 = str2;
                        r4 = i2;
                        np4Var = np4Var2;
                        z5 = false;
                    }
                }
                if (hVar instanceof h) {
                    hVar2 = (h) hVar;
                } else {
                    hVar2 = null;
                }
                if (hVar2 != null) {
                    iVarA = hVar2.a();
                    qe8Var2 = qe8.DEBUG;
                    ah0Var = new ah0(qe8Var2, tVar, iVarA, (byte) 13);
                    switch (ye8.a[qe8Var2.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            i2 = i2;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                str4 = (String) ah0Var.b();
                                Log.d(strL2, str4);
                                i2 = i2;
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                            i2 = i2;
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            i2 = i2;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                i2 = i2;
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            i2 = i2;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                i2 = i2;
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            i2 = i2;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                str4 = (String) ah0Var.b();
                                Log.d(strL2, str4);
                                i2 = i2;
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                            i2 = i2;
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            i2 = i2;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                i2 = i2;
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            i2 = i2;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                str4 = (String) ah0Var.b();
                                Log.d(strL2, str4);
                                i2 = i2;
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            i2 = i2;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                str4 = (String) ah0Var.b();
                                Log.d(strL2, str4);
                                i2 = i2;
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            i2 = i2;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                i2 = i2;
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            i2 = i2;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                i2 = i2;
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                            i2 = i2;
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            i2 = i2;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                                i2 = i2;
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                            i2 = i2;
                            break;
                        default:
                            qp3.c();
                            iVarA = null;
                            i2 = i2;
                            break;
                    }
                } else {
                    iVarA = null;
                    i2 = i2;
                }
                if (iVarA == null) {
                    int i16 = i4;
                    iVar3 = iVarA;
                    i5 = i16;
                    map3 = map2;
                    str6 = str2;
                    r4 = i2;
                    np4Var = np4Var2;
                    z5 = false;
                }
            } else {
                i4 = i6;
            }
            hVar = null;
            i2 = i2;
            if (hVar instanceof h) {
                hVar2 = (h) hVar;
            } else {
                hVar2 = null;
            }
            if (hVar2 != null) {
                iVarA = hVar2.a();
                qe8Var2 = qe8.DEBUG;
                ah0Var = new ah0(qe8Var2, tVar, iVarA, (byte) 13);
                switch (ye8.a[qe8Var2.ordinal()]) {
                    case 1:
                        se8Var11 = se8.DEBUG;
                        i2 = i2;
                        if (m23.a.compareTo(se8Var11) <= 0) {
                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                            str4 = (String) ah0Var.b();
                            Log.d(strL2, str4);
                            i2 = i2;
                        }
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                        i2 = i2;
                        break;
                    case 3:
                        se8Var12 = se8.WARN;
                        i2 = i2;
                        if (m23.a.compareTo(se8Var12) <= 0) {
                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            i2 = i2;
                        }
                        break;
                    case 4:
                        se8Var13 = se8.INFO;
                        i2 = i2;
                        if (m23.a.compareTo(se8Var13) <= 0) {
                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            i2 = i2;
                        }
                        break;
                    case 5:
                        se8Var14 = se8.DEBUG;
                        i2 = i2;
                        if (m23.a.compareTo(se8Var14) <= 0) {
                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                            str4 = (String) ah0Var.b();
                            Log.d(strL2, str4);
                            i2 = i2;
                        }
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                        i2 = i2;
                        break;
                    case 7:
                        se8Var15 = se8.INFO;
                        i2 = i2;
                        if (m23.a.compareTo(se8Var15) <= 0) {
                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            i2 = i2;
                        }
                        break;
                    case 8:
                        se8Var16 = se8.DEBUG;
                        i2 = i2;
                        if (m23.a.compareTo(se8Var16) <= 0) {
                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                            str4 = (String) ah0Var.b();
                            Log.d(strL2, str4);
                            i2 = i2;
                        }
                        break;
                    case 9:
                        se8Var17 = se8.DEBUG;
                        i2 = i2;
                        if (m23.a.compareTo(se8Var17) <= 0) {
                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                            str4 = (String) ah0Var.b();
                            Log.d(strL2, str4);
                            i2 = i2;
                        }
                        break;
                    case 10:
                        se8Var18 = se8.WARN;
                        i2 = i2;
                        if (m23.a.compareTo(se8Var18) <= 0) {
                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            i2 = i2;
                        }
                        break;
                    case 11:
                        se8Var19 = se8.WARN;
                        i2 = i2;
                        if (m23.a.compareTo(se8Var19) <= 0) {
                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            i2 = i2;
                        }
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                        i2 = i2;
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8Var20 = se8.WARN;
                        i2 = i2;
                        if (m23.a.compareTo(se8Var20) <= 0) {
                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                            i2 = i2;
                        }
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                        i2 = i2;
                        break;
                    default:
                        qp3.c();
                        iVarA = null;
                        i2 = i2;
                        break;
                }
            } else {
                iVarA = null;
                i2 = i2;
            }
            if (iVarA == null) {
                int i17 = i4;
                iVar3 = iVarA;
                i5 = i17;
                map3 = map2;
                str6 = str2;
                r4 = i2;
                np4Var = np4Var2;
                z5 = false;
            }
        }
        if (z4) {
            if (!i(tVar, i, list2)) {
                throw ((n66) obj).a;
            }
            v66VarK = k(list2, i, this, tVar, map, list, map2, z, z2, str2);
            return (v66VarK.a >= 500 || !i(tVar, i, list2)) ? v66VarK : k(list2, i, this, tVar, map, list, map2, z, z2, str2);
        }
        if (!(obj instanceof m66)) {
            qp3.c();
            return null;
        }
        v66Var3 = ((m66) obj).a;
        if (v66Var3 != null) {
            if (v66Var3.a < 500 && i(tVar, i, list2)) {
                return k(list2, i, this, tVar, map, list, map2, z, z2, str2);
            }
            fsc fscVar7 = (fsc) this.i;
            i3 = v66Var3.a;
            yh1 yh1Var7 = new yh1((Object) map2, (Object) this, (Object) str2, (byte) 3);
            if (i3 == 401 || tVar.j() || z2) {
                r2 = 0;
            } else {
                synchronized (fscVar7.v) {
                    String strA = ((iph) fscVar7.t).a("RC-refresh-".concat(str2));
                    soh sohVarQ = strA != null ? fsc.q(strA, yh1Var7) : null;
                    if (sohVarQ == null || (sohVarQ instanceof qoh)) {
                        r2 = 0;
                    } else {
                        if (!(sohVarQ instanceof roh)) {
                            throw new wv2();
                        }
                        woh wohVarA = ((roh) sohVarQ).a();
                        Object obj4 = fscVar7.t;
                        String strA2 = wohVarA.a();
                        wohVarA.c();
                        wohVarA.b();
                        strA2.getClass();
                        "RC-access-".concat(str2);
                        "RC-refresh-".concat(str2);
                        "RC-id-".concat(str2);
                        r2 = i2;
                    }
                }
            }
            if (r2 != 0) {
                return h(url, tVar, map, list, map2, z, list2, i, true, str2);
            }
            return v66Var3;
        }
        qe8Var = qe8.WARNING;
        ecVar = new ec(qe8Var, (byte) 17);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                    str3 = (String) ecVar.b();
                    Log.d(strL, str3);
                }
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 2:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 3:
                se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 4:
                se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 5:
                se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                    str3 = (String) ecVar.b();
                    Log.d(strL, str3);
                }
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 6:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 7:
                se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 8:
                se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                    str3 = (String) ecVar.b();
                    Log.d(strL, str3);
                }
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 9:
                se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                    str3 = (String) ecVar.b();
                    Log.d(strL, str3);
                }
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 10:
                se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 11:
                se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 12:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ecVar.b());
                }
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            case 14:
                Log.e("[Purchases] - ERROR", (String) ecVar.b());
                return h(url, tVar, map, list, map2, true, list2, i, z2, str2);
            default:
                qp3.c();
                return null;
        }
    }

    public final void l(URL url, t tVar, Date date, boolean z, v66 v66Var, o2f o2fVar, Date date2, boolean z2, IOException iOException) {
        int i;
        o2f o2fVar2;
        Date date3;
        s43 s43VarA;
        m64 m64Var = (m64) this.c;
        if (m64Var != null) {
            Date date4 = new Date();
            xw2 xw2Var = uk4.t;
            long jL = v7h.L(date, date4);
            if (z) {
                i = v66Var != null ? v66Var.a : 304;
            } else {
                i = -1;
            }
            r66 r66Var = v66Var != null ? v66Var.c : null;
            if (v66Var == null || (o2fVar2 = v66Var.e) == null) {
                o2fVar2 = o2fVar == null ? m2f.a : o2fVar;
            }
            if (v66Var == null || (date3 = v66Var.d) == null) {
                date3 = date2;
            }
            uk4 uk4Var = date3 != null ? new uk4(v7h.L(date3, date4)) : null;
            boolean z3 = z && 200 <= i && i < 400;
            if (iOException != null) {
                s43.Companion.getClass();
                s43VarA = r43.a(iOException);
            } else {
                s43VarA = null;
            }
            String host = url.getHost();
            host.getClass();
            Integer num = v66Var != null ? v66Var.j : null;
            tVar.getClass();
            boolean z4 = r66Var == r66.CACHE;
            e64 e64Var = e64.HTTP_REQUEST_PERFORMED;
            k3b k3bVar = new k3b("host", host);
            k3b k3bVar2 = new k3b("endpoint_name", (String) tVar.t);
            k3b k3bVar3 = new k3b("response_time_millis", Long.valueOf(uk4.d(jL)));
            k3b k3bVar4 = new k3b("successful", Boolean.valueOf(z3));
            k3b k3bVar5 = new k3b("response_code", Integer.valueOf(i));
            k3b k3bVar6 = new k3b("backend_error_code", num);
            k3b k3bVar7 = new k3b("etag_hit", Boolean.valueOf(z4));
            k3b k3bVar8 = new k3b("verification_result", o2fVar2.a().name());
            k2f k2fVar = o2fVar2 instanceof k2f ? (k2f) o2fVar2 : null;
            l2f l2fVar = k2fVar != null ? k2fVar.a : null;
            m64Var.c(e64Var, zsk.F(jk8.S(k3bVar, k3bVar2, k3bVar3, k3bVar4, k3bVar5, k3bVar6, k3bVar7, k3bVar8, new k3b("verification_failure_reason", l2fVar != null ? l2fVar.name() : null), new k3b("verification_device_clock_offset_minutes", uk4Var != null ? Long.valueOf(uk4.i(uk4Var.q, yk4.MINUTES)) : null), new k3b("is_retry", Boolean.valueOf(z2)), new k3b("connection_error_reason", s43VarA != null ? s43VarA.name() : null))));
        }
    }

    public /* synthetic */ tq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
        this.g = obj7;
        this.h = obj8;
        this.i = obj9;
    }

    public tq0(Context context, String str) {
        str.getClass();
        this.a = context;
        this.g = str;
        this.c = qjc.REVENUECAT;
        this.e = kag.PLAY_STORE;
        gs4.Companion.getClass();
        this.f = gs4.INFORMATIONAL;
        this.h = new jn3(true);
        this.i = mu5.c;
    }
}
