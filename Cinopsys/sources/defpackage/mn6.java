package defpackage;

import com.cinopsys.movieshows.MainActivity;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mn6 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ mn6(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0320  */
    /* JADX WARN: Code duplicated, block: B:113:0x032a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0349  */
    /* JADX WARN: Code duplicated, block: B:120:0x0355  */
    /* JADX WARN: Code duplicated, block: B:125:0x0370  */
    /* JADX WARN: Code duplicated, block: B:127:0x0388  */
    /* JADX WARN: Code duplicated, block: B:130:0x0392  */
    /* JADX WARN: Code duplicated, block: B:158:0x0358 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x03c2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x03cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0338 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:? A[LOOP:4: B:111:0x0324->B:164:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x028e  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Set setKeySet;
        Iterator it;
        String string;
        StringBuilder sb;
        double d;
        bl6 bl6Var;
        byte b = this.q;
        ja3 ja3Var = null;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((ina) obj).getClass();
                return woiVar;
            case 1:
                zh2 zh2Var = (zh2) obj;
                zh2Var.getClass();
                uo6 uo6Var = (uo6) zh2Var.b;
                LinkedHashMap linkedHashMap = uo6Var.b;
                LinkedHashMap linkedHashMap2 = uo6Var.b;
                List<k3b> listN1 = ql2.n1(jk8.Z(linkedHashMap), new uoa((byte) 8));
                Charset charset = uo6Var.c;
                LinkedHashSet linkedHashSet = uo6Var.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : linkedHashSet) {
                    if (!linkedHashMap2.containsKey((Charset) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                List<Charset> listN2 = ql2.n1(arrayList, new uoa((byte) 7));
                if (linkedHashSet.isEmpty()) {
                    setKeySet = linkedHashMap2.keySet();
                    if (setKeySet instanceof Collection) {
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!e77.i((Charset) it.next(), g52.a)) {
                                    sb = new StringBuilder();
                                    for (Charset charset2 : listN2) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        charset2.getClass();
                                        String strName = charset2.name();
                                        strName.getClass();
                                        sb.append(strName);
                                    }
                                    for (k3b k3bVar : listN1) {
                                        Charset charset3 = (Charset) k3bVar.q;
                                        float fFloatValue = ((Number) k3bVar.t).floatValue();
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        d = fFloatValue;
                                        if (0.0d <= d) {
                                        }
                                        ds.r("Check failed.");
                                        return null;
                                    }
                                    string = sb.toString();
                                }
                            }
                        }
                    } else {
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!e77.i((Charset) it.next(), g52.a)) {
                                    sb = new StringBuilder();
                                    while (r1.hasNext()) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        charset2.getClass();
                                        String strName2 = charset2.name();
                                        strName2.getClass();
                                        sb.append(strName2);
                                    }
                                    while (r1.hasNext()) {
                                        Charset charset4 = (Charset) k3bVar.q;
                                        float fFloatValue2 = ((Number) k3bVar.t).floatValue();
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        d = fFloatValue2;
                                        if (0.0d <= d) {
                                        }
                                        ds.r("Check failed.");
                                        return null;
                                    }
                                    string = sb.toString();
                                }
                            }
                        }
                    }
                    string = null;
                } else {
                    Iterator it2 = linkedHashSet.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            setKeySet = linkedHashMap2.keySet();
                            if ((setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!e77.i((Charset) it.next(), g52.a)) {
                                        }
                                    }
                                }
                            }
                            string = null;
                        } else if (!e77.i((Charset) it2.next(), g52.a)) {
                        }
                        sb = new StringBuilder();
                        while (r1.hasNext()) {
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            charset2.getClass();
                            String strName3 = charset2.name();
                            strName3.getClass();
                            sb.append(strName3);
                        }
                        while (r1.hasNext()) {
                            Charset charset5 = (Charset) k3bVar.q;
                            float fFloatValue3 = ((Number) k3bVar.t).floatValue();
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            d = fFloatValue3;
                            if (0.0d <= d || d > 1.0d) {
                                ds.r("Check failed.");
                                return null;
                            }
                            double dR = ((double) ul8.R(100.0f * fFloatValue3)) / 100.0d;
                            charset5.getClass();
                            String strName4 = charset5.name();
                            strName4.getClass();
                            sb.append(strName4 + ";q=" + dR);
                        }
                        string = sb.toString();
                    }
                }
                Charset charset6 = (Charset) ql2.M0(listN2);
                if (charset6 == null) {
                    k3b k3bVar2 = (k3b) ql2.M0(listN1);
                    charset6 = k3bVar2 != null ? (Charset) k3bVar2.q : null;
                    if (charset6 == null) {
                        charset6 = g52.a;
                    }
                }
                zh2Var.a(ya6.I, new wo6(string, charset6, null));
                zh2Var.a(xe8.a0, new xo6(charset, null));
                return woiVar;
            case 2:
                zh2 zh2Var2 = (zh2) obj;
                zh2Var2.getClass();
                zh2Var2.a(xe8.Z, new lp6(zh2Var2, null));
                return woiVar;
            case 3:
                if (((Character) obj).charValue() == '-') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                if (((Character) obj).charValue() == '-') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                char cCharValue = ((Character) obj).charValue();
                if (cCharValue == 'T' || cCharValue == 't') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                if (((Character) obj).charValue() == ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                if (((Character) obj).charValue() == ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' <= cCharValue2 && cCharValue2 < ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                lg2 lg2Var = (lg2) obj;
                lg2Var.getClass();
                lg2Var.a("JsonPrimitive", new bb7(new my5((byte) 29)), (12 & 8) == 0);
                lg2Var.a("JsonNull", new bb7(new za7((byte) 0)), (12 & 8) == 0);
                lg2Var.a("JsonLiteral", new bb7(new za7((byte) 1)), (12 & 8) == 0);
                lg2Var.a("JsonObject", new bb7(new za7((byte) 2)), (12 & 8) == 0);
                lg2Var.a("JsonArray", new bb7(new za7((byte) 3)), (12 & 8) == 0);
                return woiVar;
            case 10:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                ma7Var.a = true;
                ma7Var.b = false;
                return woiVar;
            case 11:
                ma7 ma7Var2 = (ma7) obj;
                ma7Var2.getClass();
                bm2 bm2Var = new bm2((byte) 16);
                pq6 pq6Var = new pq6(r1d.a(fy0.class));
                pq6Var.L(r1d.a(px0.class), px0.Companion.serializer());
                pq6Var.L(r1d.a(fx0.class), fx0.Companion.serializer());
                pq6Var.L(r1d.a(sx0.class), sx0.Companion.serializer());
                pq6Var.L(r1d.a(ey0.class), ey0.Companion.serializer());
                pq6Var.g(bm2Var);
                ma7Var2.e = new bm2(bm2Var.t, bm2Var.u, bm2Var.v, bm2Var.w, bm2Var.x, (byte) 15);
                ma7Var2.d = "discriminator";
                ma7Var2.a = false;
                ma7Var2.c = true;
                return woiVar;
            case 12:
                ma7 ma7Var3 = (ma7) obj;
                ma7Var3.getClass();
                ma7Var3.c = true;
                ma7Var3.b = false;
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                List list = (List) obj;
                return new ml7(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 14:
                ((Integer) obj).getClass();
                return mp4.q;
            case 15:
                ((Integer) obj).getClass();
                return -1;
            case 16:
                ma7 ma7Var4 = (ma7) obj;
                ma7Var4.getClass();
                ma7Var4.c = true;
                return woiVar;
            case 17:
                mib mibVar = (mib) obj;
                if (mibVar.E()) {
                    og8 og8Var = mibVar.t;
                    if (!og8Var.G) {
                        gt5 gt5VarG = mibVar.q.g();
                        if (mibVar.q.f() != null) {
                            og8Var.Z0();
                        } else if (gt5VarG == null) {
                            og8Var.z = null;
                            og8Var.A = null;
                            og8Var.y = null;
                            og8Var.Z0();
                        } else {
                            og8Var.z = null;
                            og8Var.A = null;
                            og8Var.D0(mibVar, 9223372034707292159L, 0L);
                            og8Var.y = gt5VarG;
                        }
                    }
                }
                return woiVar;
            case 18:
                mib mibVar2 = (mib) obj;
                if (mibVar2.E() && (bl6Var = mibVar2.u) != null) {
                    mibVar2.t.a1(bl6Var);
                }
                return woiVar;
            case 19:
                ((ci7) obj).z = true;
                return woiVar;
            case 20:
                String str = (String) obj;
                int i = MainActivity.M0;
                str.getClass();
                pv pvVar = je5.b;
                ((je5) nd5.c().b(je5.class)).getClass();
                return new Trace(str, qhi.K, new hi2(false ? (byte) 1 : (byte) 0), bc0.a(), GaugeManager.getInstance());
            case 21:
                ma7 ma7Var5 = (ma7) obj;
                ma7Var5.getClass();
                ma7Var5.c = true;
                return woiVar;
            case 22:
                zh2 zh2Var3 = (zh2) obj;
                zh2Var3.getClass();
                q29 q29Var = ((k49) zh2Var3.b).a;
                if (q29Var != null) {
                    zh2Var3.a(pp6.L, new yy8(q29Var, new ef8("MdblistRetry"), null));
                    return woiVar;
                }
                ds.i("MdblistRetry needs a MdblistRateLimiter");
                return null;
            case 23:
                zh2 zh2Var4 = (zh2) obj;
                zh2Var4.getClass();
                zh2Var4.a(pp6.L, new uy8(false ? (byte) 1 : (byte) 0, ja3Var, ((am8) zh2Var4.b).a));
                return woiVar;
            case 24:
                zh2 zh2Var5 = (zh2) obj;
                zh2Var5.getClass();
                o29 o29Var = (o29) zh2Var5.b;
                q29 q29Var2 = o29Var.a;
                if (q29Var2 == null) {
                    ds.i("MdblistRateLimit needs a MdblistRateLimiter");
                    return null;
                }
                hp8 hp8Var = o29Var.b;
                if (hp8Var != null) {
                    zh2Var5.a(pp6.L, new wy8(o29Var.d, q29Var2, o29Var.c, hp8Var, null));
                    return woiVar;
                }
                ds.i("MdblistRateLimit needs a MdblistQuotaSink");
                return null;
            case 25:
                ma7 ma7Var6 = (ma7) obj;
                ma7Var6.getClass();
                ma7Var6.c = true;
                return woiVar;
            case 26:
                return Boolean.TRUE;
            case 27:
                return new e10((fsf) obj);
            case 28:
                return woiVar;
            default:
                return Integer.valueOf((int) (((Integer) obj).intValue() * 0.15f));
        }
    }
}
