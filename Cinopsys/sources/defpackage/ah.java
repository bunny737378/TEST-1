package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ah implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ ah(i9a i9aVar, dyj dyjVar, pxj pxjVar, ehj ehjVar, k60 k60Var, ne4 ne4Var) {
        this.q = (byte) 4;
        this.u = dyjVar;
        this.v = pxjVar;
        this.w = ehjVar;
        this.x = k60Var;
        this.t = ne4Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String str;
        String str2;
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = 2;
        byte b3 = 1;
        ja3 ja3Var = null;
        Object obj2 = this.u;
        Object obj3 = this.t;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.v;
        switch (b) {
            case 0:
                ug ugVar = (ug) obj2;
                byte b4 = 0;
                ugVar.a = ((nw2) obj6).c((String) obj5, (nal) obj4, new bh((e4a) obj3, b4));
                return new ch(ugVar, b4);
            case 1:
                return new ov3(this.u, (Set) obj6, (Set) obj5, (e4a) obj3, (e4a) obj4);
            case 2:
                eaf eafVar = (eaf) obj6;
                ne4 ne4Var = (ne4) obj3;
                nn6 nn6Var = (nn6) obj;
                nn6Var.getClass();
                ja3 ja3Var2 = null;
                z9a z9aVar = new z9a(ne4Var, ja3Var2, b3);
                aaa aaaVar = new aaa(ne4Var, ja3Var2, b3);
                nn6Var.a(ihf.a, new wgf(eafVar, (oqc) obj4, (byte) 2));
                nn6Var.a(ihf.b, new iqd((Object) z9aVar, (byte) 6));
                nn6Var.a(ihf.c, new xgf((i9a) obj2, (byte) 0));
                nn6Var.a(ihf.d, new i2b(eafVar, (p8f) obj5, (byte) 10));
                nn6Var.a(lg1.b, new iqd((Object) aaaVar, (byte) 7));
                return woiVar;
            case 3:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                gy0 gy0Var = (gy0) obj6;
                k90 k90Var = (k90) gy0Var.u;
                JSONObject jSONObject = (JSONObject) obj5;
                pn6 pn6Var = (pn6) obj4;
                c16 c16Var = (c16) obj3;
                Map map = (Map) obj;
                map.getClass();
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj7 : linkedHashSet) {
                        if (!map.containsKey((String) obj7)) {
                            arrayList.add(obj7);
                        }
                    }
                    Set setD1 = ql2.D1(arrayList);
                    Set set = !setD1.isEmpty() ? setD1 : null;
                    if (set != null) {
                        boolean z = k90Var.c == kag.TEST_STORE;
                        qe8 qe8Var = qe8.GOOGLE_WARNING;
                        ai aiVar = new ai(qe8Var, z, set);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8 se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str = "[Purchases] - " + se8Var.name();
                                    str2 = (String) aiVar.b();
                                    Log.d(str, str2);
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) aiVar.b());
                                break;
                            case 3:
                                se8 se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) aiVar.b());
                                }
                                break;
                            case 4:
                                se8 se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) aiVar.b());
                                }
                                break;
                            case 5:
                                se8 se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str = "[Purchases] - " + se8Var4.name();
                                    str2 = (String) aiVar.b();
                                    Log.d(str, str2);
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) aiVar.b());
                                break;
                            case 7:
                                se8 se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) aiVar.b());
                                }
                                break;
                            case 8:
                                se8 se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str = "[Purchases] - " + se8Var6.name();
                                    str2 = (String) aiVar.b();
                                    Log.d(str, str2);
                                }
                                break;
                            case 9:
                                se8 se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str = "[Purchases] - " + se8Var7.name();
                                    str2 = (String) aiVar.b();
                                    Log.d(str, str2);
                                }
                                break;
                            case 10:
                                se8 se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) aiVar.b());
                                }
                                break;
                            case 11:
                                se8 se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) aiVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) aiVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8 se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) aiVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) aiVar.b());
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    qgl qglVar = (qgl) gy0Var.w;
                    kag kagVar = k90Var.c;
                    ola olaVarG = qglVar.G(jSONObject, map, kagVar);
                    Map map2 = olaVarG.b;
                    if (map2.isEmpty()) {
                        pn6Var.j(new ujc(wjc.ConfigurationError, kagVar == kag.TEST_STORE ? "There's a problem with your configuration. None of the products registered in the RevenueCat dashboard could be found.\nMore information: https://rev.cat/why-are-offerings-empty" : "There's a problem with your configuration. None of the products registered in the RevenueCat dashboard could be fetched from the Play Store.\nMore information: https://rev.cat/why-are-offerings-empty"));
                        return woiVar;
                    }
                    se8 se8Var11 = se8.VERBOSE;
                    if (m23.a.compareTo(se8Var11) <= 0) {
                        Log.v("[Purchases] - " + se8Var11.name(), String.format("Offerings object created with %d offerings", Arrays.copyOf(new Object[]{Integer.valueOf(map2.size())}, 1)));
                    }
                    c16Var.j(new vla(olaVarG, linkedHashSet, setD1));
                    return woiVar;
                } catch (Exception e) {
                    if (!(e instanceof JSONException) && !(e instanceof o9e)) {
                        throw e;
                    }
                    qe8 qe8Var2 = qe8.RC_ERROR;
                    o66 o66Var = new o66(qe8Var2, e, (byte) 1);
                    switch (ye8.a[qe8Var2.ordinal()]) {
                        case 1:
                            se8 se8Var12 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.d(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) o66Var.b());
                            break;
                        case 3:
                            se8 se8Var13 = se8.WARN;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.w(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            break;
                        case 4:
                            se8 se8Var14 = se8.INFO;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.i(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            break;
                        case 5:
                            se8 se8Var15 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.d(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) o66Var.b());
                            break;
                        case 7:
                            se8 se8Var16 = se8.INFO;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.i(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            break;
                        case 8:
                            se8 se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            break;
                        case 9:
                            se8 se8Var18 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.d(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            break;
                        case 10:
                            se8 se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            break;
                        case 11:
                            se8 se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) o66Var.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var21 = se8.WARN;
                            if (m23.a.compareTo(se8Var21) <= 0) {
                                Log.w(bjb.l(se8Var21, new StringBuilder("[Purchases] - ")), (String) o66Var.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) o66Var.b());
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                    pn6Var.j(new ujc(wjc.UnexpectedBackendResponseError, e.getLocalizedMessage()));
                    return woiVar;
                }
            default:
                pxj pxjVar = (pxj) obj6;
                ne4 ne4Var2 = (ne4) obj3;
                nn6 nn6Var2 = (nn6) obj;
                nn6Var2.getClass();
                z9a z9aVar2 = new z9a(ne4Var2, ja3Var, b2);
                aaa aaaVar2 = new aaa(ne4Var2, ja3Var, b2);
                nn6Var2.a(avj.c, new iqd((Object) pxjVar, (byte) 20));
                nn6Var2.a(avj.a, new itj((dyj) obj2, (byte) 3));
                nn6Var2.a(avj.b, new iqd((Object) z9aVar2, (byte) 21));
                nn6Var2.a(avj.d, new yh1((Object) pxjVar, obj5, obj4, (byte) 17));
                nn6Var2.a(lg1.b, new iqd((Object) aaaVar2, (byte) 22));
                return woiVar;
        }
    }

    public /* synthetic */ ah(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
        this.t = obj5;
    }

    public /* synthetic */ ah(Object obj, Set set, Set set2, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 1;
        this.u = obj;
        this.v = set;
        this.w = set2;
        this.t = e4aVar;
        this.x = e4aVar2;
    }

    public /* synthetic */ ah(LinkedHashSet linkedHashSet, gy0 gy0Var, JSONObject jSONObject, q66 q66Var, boolean z, pn6 pn6Var, c16 c16Var) {
        this.q = (byte) 3;
        this.u = linkedHashSet;
        this.v = gy0Var;
        this.w = jSONObject;
        this.x = pn6Var;
        this.t = c16Var;
    }
}
