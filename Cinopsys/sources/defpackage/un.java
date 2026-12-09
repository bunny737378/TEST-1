package defpackage;

import android.util.Log;
import com.cinopsys.movieshows.data.worker.DriveBackupWorker;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class un extends fu5 implements gt5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(zg1 zg1Var, byte b) {
        super(1, zg1Var, zg1.class, "onOk", "onOk(Ljava/lang/Object;)V", 0);
        this.z = b;
        switch (b) {
            case 7:
                super(1, zg1Var, zg1.class, "forwardError", "forwardError(Lcom/android/billingclient/api/BillingResult;)V", 0);
                break;
            default:
                break;
        }
    }

    private final Object f(Object obj) {
        Object value;
        Object value2;
        h75 h75Var;
        Object value3;
        f75 f75Var;
        Object value4;
        Object value5;
        Object value6;
        h75 h75VarA;
        Object value7;
        h75 h75Var2;
        f75 f75Var2;
        mx6 mx6Var;
        Object value8;
        snc sncVar;
        Object value9;
        Object value10;
        Object value11;
        Object value12;
        Object value13;
        Object value14;
        Object value15;
        g75 g75Var;
        t55 t55Var = (t55) obj;
        t55Var.getClass();
        x75 x75Var = (x75) this.t;
        boolean z = x75Var.i;
        n5g n5gVar = x75Var.k;
        if (t55Var instanceof e55) {
            do {
                value15 = n5gVar.getValue();
                g75Var = ((e55) t55Var).a;
            } while (!n5gVar.i(value15, h75.a((h75) value15, null, null, g75Var, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67108859)));
            x75Var.m(g75Var);
        } else if (t55Var instanceof d55) {
            do {
                value14 = n5gVar.getValue();
            } while (!n5gVar.i(value14, h75.a((h75) value14, null, null, null, ((d55) t55Var).a, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67104759)));
            x75Var.o();
        } else if (t55Var.equals(r55.a)) {
            d75 d75Var = ((h75) n5gVar.getValue()).e;
            d75 d75Var2 = d75.q;
            if (d75Var == d75Var2) {
                d75Var2 = d75.t;
            }
            d75 d75Var3 = d75Var2;
            do {
                value13 = n5gVar.getValue();
            } while (!n5gVar.i(value13, h75.a((h75) value13, null, null, null, null, d75Var3, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67108847)));
            x75Var.o();
        } else if (t55Var.equals(l55.a)) {
            if (!z) {
                do {
                    value12 = n5gVar.getValue();
                } while (!n5gVar.i(value12, h75.a((h75) value12, null, null, null, null, null, false, true, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67108799)));
                x75Var.i();
            }
        } else if (t55Var instanceof m55) {
            if (!z) {
                x75Var.l(((m55) t55Var).a);
            }
        } else if (t55Var.equals(p55.a)) {
            do {
                value11 = n5gVar.getValue();
            } while (!n5gVar.i(value11, h75.a((h75) value11, null, null, null, null, null, false, false, null, null, 0, 0, true, null, false, null, false, false, false, false, false, false, false, false, null, 67104767)));
        } else if (t55Var.equals(i55.a)) {
            do {
                value10 = n5gVar.getValue();
            } while (!n5gVar.i(value10, h75.a((h75) value10, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67104767)));
        } else {
            ja3 ja3Var = null;
            if (t55Var instanceof o55) {
                w35 w35Var = ((o55) t55Var).a;
                wh9 wh9Var = w35Var.c;
                if (wh9Var == wh9.t || wh9Var == wh9.u) {
                    String str = w35Var.a;
                    String str2 = w35Var.d;
                    Integer num = w35Var.e;
                    Double d = w35Var.h;
                    Integer num2 = w35Var.i;
                    String str3 = w35Var.j;
                    String str4 = w35Var.o;
                    sncVar = new snc(str, wh9Var, str2, null, num, d, num2, null, mp4.q, str3, w35Var.f, w35Var.g, null, null, null, false, w35Var.b, null, null, null, null, null, null, null, null, jsh.q, null, d3j.q, (str4 == null || xcg.X0(str4)) ? null : str4, false, null, false, null, false, false, null, false, false, false, -1610711032, -10, 63);
                } else {
                    sncVar = null;
                }
                if (sncVar != null) {
                    do {
                        value9 = n5gVar.getValue();
                    } while (!n5gVar.i(value9, h75.a((h75) value9, null, null, null, null, null, false, false, null, null, 0, 0, false, sncVar, false, null, false, false, false, false, false, false, false, false, null, 67100671)));
                }
            } else if (t55Var.equals(g55.a)) {
                do {
                    value8 = n5gVar.getValue();
                } while (!n5gVar.i(value8, h75.a((h75) value8, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67100671)));
            } else if (t55Var.equals(h55.a)) {
                do {
                    value7 = n5gVar.getValue();
                    h75Var2 = (h75) value7;
                    f75Var2 = (f75) h75Var2.a.get(g75.q);
                } while (!n5gVar.i(value7, h75.a(h75Var2, null, null, null, null, null, false, false, null, null, 0, 0, false, null, true, (f75Var2 == null || (mx6Var = f75Var2.a) == null) ? null : ayc.k0(ql2.n1(mx6Var, lyb.T)), false, false, false, false, false, false, false, false, "", 16728063)));
            } else if (t55Var instanceof k55) {
                k55 k55Var = (k55) t55Var;
                int i = k55Var.a;
                int i2 = k55Var.b;
                do {
                    value6 = n5gVar.getValue();
                    h75VarA = (h75) value6;
                    v2 v2Var = h75VarA.p;
                    if (v2Var != null) {
                        ArrayList arrayList = new ArrayList(v2Var);
                        if (i >= 0 && i < arrayList.size() && i2 >= 0 && i2 < arrayList.size()) {
                            arrayList.add(i2, (w35) arrayList.remove(i));
                            h75VarA = h75.a(h75VarA, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, ayc.k0(arrayList), false, false, false, false, false, false, false, false, null, 67076095);
                        }
                    }
                } while (!n5gVar.i(value6, h75VarA));
            } else if (t55Var.equals(n55.a)) {
                v2 v2Var2 = ((h75) n5gVar.getValue()).p;
                if (v2Var2 != null) {
                    i53.A(e9e.r(x75Var), null, null, new n93((byte) 17, ja3Var, x75Var, v2Var2), 3);
                }
            } else if (t55Var.equals(c55.a)) {
                do {
                    value5 = n5gVar.getValue();
                } while (!n5gVar.i(value5, h75.a((h75) value5, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67059711)));
            } else if (t55Var.equals(j55.a)) {
                h75 h75Var3 = (h75) n5gVar.getValue();
                g75 g75Var2 = h75Var3.c;
                String str5 = (String) x75Var.p.get(g75Var2);
                if (str5 != null && (f75Var = (f75) h75Var3.a.get(g75Var2)) != null && !f75Var.e && h75Var3.x) {
                    do {
                        value4 = n5gVar.getValue();
                    } while (!n5gVar.i(value4, x75.s((h75) value4, g75Var2, new fw4((byte) 7))));
                    x75Var.n.put(g75Var2, i53.A(e9e.r(x75Var), null, null, new xg3(x75Var, g75Var2, str5, ja3Var, (byte) 13), 3));
                }
            } else if (t55Var.equals(f55.a)) {
                do {
                    value3 = n5gVar.getValue();
                } while (!n5gVar.i(value3, h75.a((h75) value3, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, null, 67108607)));
            } else if (t55Var.equals(q55.a)) {
                do {
                    value2 = n5gVar.getValue();
                    h75Var = (h75) value2;
                } while (!n5gVar.i(value2, h75Var.y ? h75.a(h75Var, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, "", 16777215) : h75.a(h75Var, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, true, null, 50331647)));
            } else {
                if (!(t55Var instanceof s55)) {
                    qp3.c();
                    return null;
                }
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, h75.a((h75) value, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, false, false, false, false, false, false, false, ((s55) t55Var).a, 33554431)));
            }
        }
        return woi.a;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Object value;
        Object value2;
        k3b k3bVar;
        String strL;
        String str;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        Object value8;
        Object value9;
        Object value10;
        Object value11;
        Object value12;
        Object value13;
        Object value14;
        Object value15;
        Object value16;
        Object acdVar;
        byte b = this.z;
        byte b2 = 2;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                p26 p26VarK = ((vn) obj2).k();
                if (p26VarK != null) {
                    p26VarK.t(ujcVar);
                }
                return woiVar;
            case 1:
                dw6 dw6Var = (dw6) obj;
                dw6Var.getClass();
                n5g n5gVar = ((mg0) obj2).g;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, cg0.a((cg0) value, dw6Var, null, null, false, 30)));
                return woiVar;
            case 2:
                dw6 dw6Var2 = (dw6) obj;
                dw6Var2.getClass();
                n5g n5gVar2 = ((mg0) obj2).g;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, cg0.a((cg0) value2, dw6Var2, null, null, false, 30)));
                return woiVar;
            case 3:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                ((il0) obj2).getClass();
                try {
                    pb7 pb7VarG = xa7.g(hc7.a.d(edg.t0(bArr)));
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : pb7VarG.q.entrySet()) {
                        String str2 = (String) entry.getKey();
                        wa7 wa7Var = (wa7) entry.getValue();
                        try {
                            hb7 hb7Var = hc7.a;
                            hb7Var.getClass();
                            k3bVar = new k3b(str2, hb7Var.a(el0.Companion.serializer(), wa7Var));
                        } catch (o9e e) {
                            Log.e("[Purchases] - ERROR", "Ignoring audience '" + str2 + "' in the audiences blob: it could not be parsed.", e);
                            k3bVar = null;
                        }
                        if (k3bVar != null) {
                            arrayList.add(k3bVar);
                        }
                        break;
                    }
                    return jk8.b0(arrayList);
                } catch (o9e e2) {
                    Log.e("[Purchases] - ERROR", "Failed to parse the audiences blob as JSON.", e2);
                    return null;
                } catch (IllegalArgumentException e3) {
                    Log.e("[Purchases] - ERROR", "The audiences blob is not a JSON object.", e3);
                    return null;
                }
            case 4:
                long jLongValue = ((Number) obj).longValue();
                ((gu3) obj2).getClass();
                return gu3.l(jLongValue);
            case 5:
                j31 j31Var = (j31) obj;
                j31Var.getClass();
                ((tme) obj2).h(j31Var);
                return woiVar;
            case 6:
                ((zg1) obj2).d(obj);
                return woiVar;
            case 7:
                ih1 ih1Var = (ih1) obj;
                ih1Var.getClass();
                zg1 zg1Var = (zg1) obj2;
                String str3 = zg1Var.c() + " - " + ick.E0(ih1Var);
                qe8 qe8Var = qe8.GOOGLE_ERROR;
                fc fcVar = new fc(qe8Var, str3, b2);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) fcVar.b();
                            Log.d(strL, str);
                        }
                        gt5 gt5Var = zg1Var.b;
                        ujc ujcVarI = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI);
                        gt5Var.j(ujcVarI);
                        return woiVar;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        gt5 gt5Var2 = zg1Var.b;
                        ujc ujcVarI2 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI2);
                        gt5Var2.j(ujcVarI2);
                        return woiVar;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        gt5 gt5Var3 = zg1Var.b;
                        ujc ujcVarI3 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI3);
                        gt5Var3.j(ujcVarI3);
                        return woiVar;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        gt5 gt5Var4 = zg1Var.b;
                        ujc ujcVarI4 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI4);
                        gt5Var4.j(ujcVarI4);
                        return woiVar;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) fcVar.b();
                            Log.d(strL, str);
                        }
                        gt5 gt5Var5 = zg1Var.b;
                        ujc ujcVarI5 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI5);
                        gt5Var5.j(ujcVarI5);
                        return woiVar;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        gt5 gt5Var6 = zg1Var.b;
                        ujc ujcVarI6 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI6);
                        gt5Var6.j(ujcVarI6);
                        return woiVar;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        gt5 gt5Var7 = zg1Var.b;
                        ujc ujcVarI7 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI7);
                        gt5Var7.j(ujcVarI7);
                        return woiVar;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) fcVar.b();
                            Log.d(strL, str);
                        }
                        gt5 gt5Var8 = zg1Var.b;
                        ujc ujcVarI8 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI8);
                        gt5Var8.j(ujcVarI8);
                        return woiVar;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) fcVar.b();
                            Log.d(strL, str);
                        }
                        gt5 gt5Var9 = zg1Var.b;
                        ujc ujcVarI9 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI9);
                        gt5Var9.j(ujcVarI9);
                        return woiVar;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        gt5 gt5Var10 = zg1Var.b;
                        ujc ujcVarI10 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI10);
                        gt5Var10.j(ujcVarI10);
                        return woiVar;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        gt5 gt5Var11 = zg1Var.b;
                        ujc ujcVarI11 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI11);
                        gt5Var11.j(ujcVarI11);
                        return woiVar;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        gt5 gt5Var12 = zg1Var.b;
                        ujc ujcVarI12 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI12);
                        gt5Var12.j(ujcVarI12);
                        return woiVar;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) fcVar.b());
                        }
                        gt5 gt5Var13 = zg1Var.b;
                        ujc ujcVarI13 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI13);
                        gt5Var13.j(ujcVarI13);
                        return woiVar;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) fcVar.b());
                        gt5 gt5Var14 = zg1Var.b;
                        ujc ujcVarI14 = bv3.i(ih1Var.a, str3);
                        ayc.w(ujcVarI14);
                        gt5Var14.j(ujcVarI14);
                        return woiVar;
                    default:
                        qp3.c();
                        return null;
                }
            case 8:
                return ((zt1) obj2).g((ja3) obj);
            case 9:
                uc2 uc2Var = (uc2) obj;
                uc2Var.getClass();
                ((m7a) obj2).f(uc2Var);
                return woiVar;
            case 10:
                it2 it2Var = (it2) obj;
                it2Var.getClass();
                ((cv2) obj2).n(it2Var);
                return woiVar;
            case 11:
                it2 it2Var2 = (it2) obj;
                it2Var2.getClass();
                ((cv2) obj2).n(it2Var2);
                return woiVar;
            case 12:
                it2 it2Var3 = (it2) obj;
                it2Var3.getClass();
                ((cv2) obj2).n(it2Var3);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                it2 it2Var4 = (it2) obj;
                it2Var4.getClass();
                ((cv2) obj2).n(it2Var4);
                return woiVar;
            case 14:
                it2 it2Var5 = (it2) obj;
                it2Var5.getClass();
                ((cv2) obj2).n(it2Var5);
                return woiVar;
            case 15:
                String str4 = (String) obj;
                str4.getClass();
                ((wd3) obj2).f(str4);
                return woiVar;
            case 16:
                j31 j31Var2 = (j31) obj;
                j31Var2.getClass();
                ((wd3) obj2).g(j31Var2);
                return woiVar;
            case 17:
                m34 m34Var = (m34) obj;
                m34Var.getClass();
                o54 o54Var = (o54) obj2;
                hdd hddVar = o54Var.j;
                n5g n5gVar3 = o54Var.o;
                byte b3 = 1;
                if (m34Var.equals(e34.a)) {
                    o54Var.e(((x44) n5gVar3.getValue()).c, true);
                } else {
                    ja3 ja3Var = null;
                    if (m34Var instanceof u24) {
                        z9h z9hVar = ((u24) m34Var).a;
                        if (((x44) n5gVar3.getValue()).c != z9hVar) {
                            p4g p4gVar = o54Var.t;
                            if (p4gVar != null) {
                                p4gVar.l(null);
                            }
                            while (true) {
                                Object value17 = n5gVar3.getValue();
                                x44 x44Var = (x44) value17;
                                x44Var.getClass();
                                z9h z9hVar2 = z9hVar;
                                if (n5gVar3.i(value17, x44.a(x44.a(x44Var, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 62915583), false, null, z9hVar2, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108859))) {
                                    o54Var.e(z9hVar2, true);
                                } else {
                                    z9hVar = z9hVar2;
                                }
                            }
                        }
                    } else if (m34Var instanceof f34) {
                        f34 f34Var = (f34) m34Var;
                        o54Var.h(new w9h(f34Var.a, f34Var.b));
                    } else if (m34Var instanceof g34) {
                        o54Var.h(new x9h(((g34) m34Var).a));
                    } else if (m34Var instanceof d34) {
                        o54Var.h(((d34) m34Var).a);
                    } else {
                        byte b4 = 3;
                        if (m34Var instanceof z24) {
                            int i = ((z24) m34Var).a;
                            Integer num = ((x44) n5gVar3.getValue()).k;
                            if (num == null || num.intValue() != i) {
                                do {
                                    value14 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value14, x44.a((x44) value14, false, null, null, null, null, null, null, null, null, null, Integer.valueOf(i), null, true, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67101695)));
                                i53.A(e9e.r(o54Var), null, null, new a54(o54Var, i, ja3Var, (byte) 0), 3);
                            } else {
                                do {
                                    value15 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value15, x44.a((x44) value15, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67101695)));
                            }
                        } else if (m34Var instanceof a34) {
                            int i2 = ((a34) m34Var).a;
                            Integer num2 = ((x44) n5gVar3.getValue()).n;
                            if (num2 == null || num2.intValue() != i2) {
                                do {
                                    value12 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value12, x44.a((x44) value12, false, null, null, null, null, null, null, null, null, null, null, null, false, Integer.valueOf(i2), null, true, null, null, false, null, null, false, false, 0, false, null, 67051519)));
                                i53.A(e9e.r(o54Var), null, null, new a54(o54Var, i2, ja3Var, b3), 3);
                            } else {
                                do {
                                    value13 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value13, x44.a((x44) value13, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67051519)));
                            }
                        } else if (m34Var instanceof b34) {
                            int i3 = ((b34) m34Var).a;
                            Integer num3 = ((x44) n5gVar3.getValue()).q;
                            if (num3 == null || num3.intValue() != i3) {
                                do {
                                    value10 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value10, x44.a((x44) value10, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, Integer.valueOf(i3), null, true, null, null, false, false, 0, false, null, 66650111)));
                                i53.A(e9e.r(o54Var), null, null, new a54(o54Var, i3, ja3Var, b2), 3);
                            } else {
                                do {
                                    value11 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value11, x44.a((x44) value11, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 66650111)));
                            }
                        } else if (m34Var instanceof c34) {
                            int i4 = ((c34) m34Var).a;
                            Integer num4 = ((x44) n5gVar3.getValue()).t;
                            if (num4 == null || num4.intValue() != i4) {
                                do {
                                    value8 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value8, x44.a((x44) value8, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, Integer.valueOf(i4), null, true, false, 0, false, null, 63438847)));
                                i53.A(e9e.r(o54Var), null, null, new a54(o54Var, i4, ja3Var, b4), 3);
                            } else {
                                do {
                                    value9 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value9, x44.a((x44) value9, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 63438847)));
                            }
                        } else if (m34Var instanceof i34) {
                            xs9 xs9Var = ((i34) m34Var).a;
                            if (((x44) n5gVar3.getValue()).g != xs9Var) {
                                while (true) {
                                    Object value18 = n5gVar3.getValue();
                                    xs9 xs9Var2 = xs9Var;
                                    if (n5gVar3.i(value18, x44.a((x44) value18, false, null, null, null, null, null, xs9Var2, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108799))) {
                                        z9h z9hVar3 = ((x44) n5gVar3.getValue()).c;
                                        z44 z44Var = (z44) o54Var.r.get(z9hVar3);
                                        if (z44Var == null || !z44Var.b.c()) {
                                            y9h y9hVar = ((ccb) jk8.R(z9hVar3, ((x44) n5gVar3.getValue()).d)).a;
                                            boolean zBooleanValue = ((Boolean) o54Var.g.c.q.getValue()).booleanValue();
                                            xs9 xs9Var3 = ((x44) n5gVar3.getValue()).g;
                                            p4g p4gVar2 = o54Var.t;
                                            if (p4gVar2 != null) {
                                                p4gVar2.l(null);
                                            }
                                            o54Var.t = i53.A(e9e.r(o54Var), null, null, new vf2(zBooleanValue ? 1 : 0, (ja3) null, o54Var, xs9Var3, y9hVar, z9hVar3), 3);
                                        } else {
                                            o54Var.e(z9hVar3, true);
                                        }
                                    } else {
                                        xs9Var = xs9Var2;
                                    }
                                }
                            }
                        } else if (m34Var instanceof h34) {
                            do {
                                value7 = n5gVar3.getValue();
                            } while (!n5gVar3.i(value7, x44.a((x44) value7, false, null, null, null, null, null, null, ((h34) m34Var).a, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108735)));
                        } else if (m34Var.equals(j34.a)) {
                            i53.A(e9e.r(o54Var), null, null, new kd((Object) o54Var, (Object) ((x44) n5gVar3.getValue()).h, (Object) ((x44) n5gVar3.getValue()).b().a, ja3Var, (byte) 14), 3);
                        } else if (m34Var.equals(w24.a)) {
                            do {
                                value6 = n5gVar3.getValue();
                            } while (!n5gVar3.i(value6, x44.a((x44) value6, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108607)));
                        } else if (m34Var.equals(k34.a)) {
                            i53.A(e9e.r(o54Var), null, null, new ha(o54Var, ((x44) n5gVar3.getValue()).b().a, ((x44) n5gVar3.getValue()).h, ja3Var, (byte) 10), 3);
                        } else if (m34Var.equals(x24.a)) {
                            do {
                                value5 = n5gVar3.getValue();
                            } while (!n5gVar3.i(value5, x44.a((x44) value5, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108351)));
                        } else if (m34Var.equals(l34.a)) {
                            o54Var.k.b(op.a);
                            hddVar.b();
                            do {
                                value4 = n5gVar3.getValue();
                            } while (!n5gVar3.i(value4, x44.a((x44) value4, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, true, null, 50331647)));
                        } else {
                            if (!m34Var.equals(y24.a)) {
                                qp3.c();
                                return null;
                            }
                            hddVar.g.n(null, ((add) hddVar.i.getValue()).f ? hddVar.d() : mh1.a);
                            do {
                                value3 = n5gVar3.getValue();
                            } while (!n5gVar3.i(value3, x44.a((x44) value3, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 50331647)));
                        }
                    }
                }
                return woiVar;
            case 18:
                DriveBackupWorker driveBackupWorker = (DriveBackupWorker) obj2;
                ef8 ef8Var = DriveBackupWorker.j;
                return driveBackupWorker.g((ja3) obj);
            case 19:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                n5g n5gVar4 = ((b41) obj2).c;
                do {
                    value16 = n5gVar4.getValue();
                } while (!n5gVar4.i(value16, uj4.a((uj4) value16, null, null, null, zBooleanValue2, null, false, false, null, 247)));
                return woiVar;
            case 20:
                return f(obj);
            case 21:
                String str5 = (String) obj;
                str5.getClass();
                ((cx5) obj2).g(str5);
                return woiVar;
            case 22:
                qw5 qw5Var = (qw5) obj;
                qw5Var.getClass();
                cx5 cx5Var = (cx5) obj2;
                cx5Var.getClass();
                cx5Var.g(qw5Var.b);
                return woiVar;
            case 23:
                ((Number) obj).intValue();
                ((ia4) obj2).getClass();
                return ja4.t;
            case 24:
                ((x97) obj2).n((Throwable) obj);
                return woiVar;
            case 25:
                vtg vtgVar = (vtg) obj;
                vtgVar.getClass();
                u68 u68Var = (u68) obj2;
                u68Var.getClass();
                String str6 = vtgVar.g;
                if (str6 == null) {
                    return null;
                }
                try {
                    acdVar = ((z38) u68Var.q.b(z38.Companion.serializer(), u68.y(str6))).a;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                return (String) (acdVar instanceof acd ? null : acdVar);
            case 26:
                return ((mpi) obj2).b((ja3) obj);
            case 27:
                vtg vtgVar2 = (vtg) obj;
                vtgVar2.getClass();
                return ((gw8) obj2).m(vtgVar2);
            case 28:
                ((yw8) obj2).b(((Number) obj).intValue());
                return woiVar;
            default:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                ((cd9) obj2).getClass();
                return Boolean.valueOf(cd9.n(th2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(il0 il0Var) {
        super(1, il0Var, il0.class, "parseAudiences", "parseAudiences([B)Ljava/util/Map;", 0);
        this.z = (byte) 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ un(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(ia4 ia4Var) {
        super(1, ia4Var, ia4.class, "listsPattern", "listsPattern(I)Lcom/cinopsys/movieshows/ui/screens/home/DiscoverItemType;", 0);
        this.z = (byte) 23;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(u68 u68Var) {
        super(1, u68Var, u68.class, "extractListLocalId", "extractListLocalId(Lcom/cinopsys/movieshows/core/database/entity/SyncQueueEntity;)Ljava/lang/String;", 0);
        this.z = (byte) 25;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(gw8 gw8Var) {
        super(1, gw8Var, gw8.class, "listLocalIdOf", "listLocalIdOf(Lcom/cinopsys/movieshows/core/database/entity/SyncQueueEntity;)Ljava/lang/String;", 0);
        this.z = (byte) 27;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(yw8 yw8Var) {
        super(1, yw8Var, yw8.class, "spend", "spend(I)V", 0);
        this.z = (byte) 28;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(DriveBackupWorker driveBackupWorker) {
        super(1, driveBackupWorker, DriveBackupWorker.class, "awaitQuiet", "awaitQuiet(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.z = (byte) 18;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(Object obj, byte b) {
        super(1, obj, zt1.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.z = b;
        switch (b) {
            case 24:
                super(1, obj, x97.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
                break;
            default:
                break;
        }
    }
}
