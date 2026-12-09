package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class etd implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ etd(w04 w04Var, gt5 gt5Var, gt5 gt5Var2) {
        this.q = (byte) 17;
        this.t = w04Var;
        this.u = gt5Var;
        this.v = gt5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.et5
    public final Object b() throws JSONException {
        Map mapSingletonMap;
        String id;
        byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.q) {
            case 0:
                et5 et5Var = (et5) this.t;
                et5 et5Var2 = (et5) this.u;
                if (xcg.X0(((c4h) ((e4a) this.v).getValue()).a.t)) {
                    et5Var.b();
                } else {
                    et5Var2.b();
                }
                return woi.a;
            case 1:
                kie kieVar = (kie) this.t;
                Context context = (Context) this.u;
                String str = (String) this.v;
                kieVar.W.getClass();
                String str2 = Build.VERSION.RELEASE;
                int i = Build.VERSION.SDK_INT;
                String str3 = Build.MANUFACTURER;
                String str4 = Build.MODEL;
                StringBuilder sbN = b3.n("\n                |\n                |\n                |\n                |---\n                |App: Cinopsys v2.2.114 (2020114)\n                |Android: ", i, str2, " (SDK ", ")\n                |Device: ");
                sbN.append(str3);
                sbN.append(" ");
                sbN.append(str4);
                sbN.append("\n            ");
                String strN0 = ycg.n0(sbN.toString());
                Intent intent = new Intent("android.intent.action.SENDTO");
                Uri uri = Uri.parse("mailto:");
                uri.getClass();
                intent.setData(uri);
                intent.putExtra("android.intent.extra.EMAIL", new String[]{"cinopsysapp@gmail.com"});
                intent.putExtra("android.intent.extra.SUBJECT", str);
                intent.putExtra("android.intent.extra.TEXT", strN0);
                context.startActivity(intent);
                return woi.a;
            case 2:
                gt5 gt5Var = (gt5) this.u;
                j7a j7aVar = (j7a) this.v;
                et5 et5Var3 = (et5) this.t;
                gt5Var.j(j7aVar);
                et5Var3.b();
                return woi.a;
            case 3:
                gt5 gt5Var2 = (gt5) this.u;
                v4c v4cVar = (v4c) this.v;
                et5 et5Var4 = (et5) this.t;
                gt5Var2.j(v4cVar);
                et5Var4.b();
                return woi.a;
            case 4:
                kie kieVar2 = (kie) this.t;
                qge qgeVar = (qge) this.u;
                e4a e4aVar = (e4a) this.v;
                kieVar2.h(new oce(((lhe) e4aVar.getValue()).a.b, ((lhe) e4aVar.getValue()).a.c));
                qgeVar.e.j("banner");
                return woi.a;
            case 5:
                gt5 gt5Var3 = (gt5) this.u;
                lw3 lw3Var = (lw3) this.v;
                et5 et5Var5 = (et5) this.t;
                gt5Var3.j(lw3Var);
                et5Var5.b();
                return woi.a;
            case 6:
                gt5 gt5Var4 = (gt5) this.u;
                kb0 kb0Var = (kb0) this.v;
                et5 et5Var6 = (et5) this.t;
                gt5Var4.j(kb0Var);
                et5Var6.b();
                return woi.a;
            case 7:
                gt5 gt5Var5 = (gt5) this.u;
                ws3 ws3Var = (ws3) this.v;
                et5 et5Var7 = (et5) this.t;
                gt5Var5.j(ws3Var);
                et5Var7.b();
                return woi.a;
            case 8:
                gt5 gt5Var6 = (gt5) this.u;
                mx3 mx3Var = (mx3) this.v;
                et5 et5Var8 = (et5) this.t;
                gt5Var6.j(mx3Var);
                et5Var8.b();
                return woi.a;
            case 9:
                ((ut5) this.t).p((String) this.u, (String) this.v);
                return woi.a;
            case 10:
                yrf yrfVar = (yrf) this.t;
                uyg uygVar = (uyg) this.u;
                String str5 = uygVar.a;
                hqb hqbVar = (hqb) this.v;
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    q8k.i(se8Var, new StringBuilder("[Purchases] - "), "[Test store] Performing test purchase. This purchase won't appear in production.");
                }
                long time = new Date().getTime();
                String str6 = "test_" + time + '_' + UUID.randomUUID();
                List listN = bn1.N(str5);
                ntb ntbVarA = uygVar.a();
                hjc hjcVar = hjc.PURCHASED;
                Boolean boolValueOf = Boolean.valueOf(uygVar.a() == ntb.SUBS);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("orderId", str6);
                jSONObject.put("productId", str5);
                jSONObject.put("purchaseTime", time);
                jSONObject.put("purchaseToken", str6);
                jSONObject.put("purchaseState", hjcVar.ordinal());
                ijc ijcVar = ijc.GOOGLE_PURCHASE;
                dfg dfgVarE = uygVar.e();
                String id2 = dfgVarE != null ? dfgVarE.getId() : null;
                dfg dfgVarE2 = uygVar.e();
                if (dfgVarE2 == null || (id = dfgVarE2.getId()) == null) {
                    mapSingletonMap = np4.q;
                } else {
                    mapSingletonMap = Collections.singletonMap(str5, id);
                    mapSingletonMap.getClass();
                }
                wag wagVar = new wag(str6, listN, ntbVarA, time, str6, hjcVar, boolValueOf, null, jSONObject, hqbVar, null, ijcVar, null, id2, mapSingletonMap, null);
                p26 p26VarK = yrfVar.k();
                if (p26VarK != null) {
                    p26VarK.u(bn1.N(wagVar));
                }
                return woi.a;
            case 11:
                hwf hwfVar = (hwf) this.u;
                e4a e4aVar2 = (e4a) this.v;
                et5 et5Var9 = (et5) this.t;
                e4aVar2.setValue(Boolean.FALSE);
                c4c c4cVar = new c4c(et5Var9, (byte) 6);
                hwfVar.getClass();
                i53.A(e9e.r(hwfVar), null, null, new sbe((byte) 17, (ja3) (objArr == true ? 1 : 0), (Object) hwfVar, (Object) c4cVar), 3);
                return woi.a;
            case 12:
                z0g z0gVar = (z0g) this.t;
                return Boolean.valueOf(z0gVar.d && !z0gVar.b && ((i0g) this.u) == ((j0g) this.v).a);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                l8g l8gVar = (l8g) this.t;
                a6a a6aVar = (a6a) this.u;
                lk8 lk8Var = (lk8) this.v;
                h9g.p(l8gVar, a6aVar, lk8Var.a, lk8Var.c, false, false, true, (256 & 64) != 0 ? null : lk8Var.b, lk8Var.d, null);
                return woi.a;
            case 14:
                gt5 gt5Var7 = (gt5) this.t;
                zd9 zd9Var = (zd9) this.u;
                ((e4a) this.v).setValue(Boolean.FALSE);
                gt5Var7.j(zd9Var);
                return woi.a;
            case 15:
                l8g l8gVar2 = (l8g) this.t;
                a6a a6aVar2 = (a6a) this.u;
                mgb mgbVar = (mgb) this.v;
                mgbVar.getClass();
                String str7 = mgbVar.e;
                String str8 = mgbVar.c;
                boolean zI = e77.i(mgbVar.b, "movie");
                boolean zJ0 = o7g.j0(mgbVar.g, mgbVar.f);
                Integer numValueOf = Integer.valueOf(mgbVar.a);
                String str9 = mgbVar.d;
                str7.getClass();
                str8.getClass();
                l8gVar2.getClass();
                a6aVar2.getClass();
                h9g.p(l8gVar2, a6aVar2, str7, str8, zI, zJ0, true, numValueOf, str9, null);
                return woi.a;
            case 16:
                ((gob) this.t).j(((y9e) ((fsc) this.u).t).o((String) this.v));
                return woi.a;
            case 17:
                return new xjg(yjg.u, (w04) this.t, (gt5) this.u, (gt5) this.v);
            case 18:
                kie kieVar3 = (kie) this.t;
                wv0 wv0Var = (wv0) this.u;
                ((e4a) this.v).setValue(null);
                kieVar3.getClass();
                i53.A(e9e.r(kieVar3), null, null, new lb1(true, (Object) kieVar3, (Object) wv0Var, (ja3) null, (byte) 11), 3);
                return woi.a;
            case 19:
                c2 c2Var = (c2) this.t;
                id7 id7Var = (id7) this.u;
                if (id7Var.e().c() || c2Var.x()) {
                    return c2Var.e(id7Var);
                }
                return null;
            case 20:
                go goVar = (go) this.t;
                w04 w04Var = (w04) this.u;
                e4a e4aVar3 = (e4a) this.v;
                long jR = oah.r(goVar);
                return Boolean.valueOf(((b1d) e4aVar3.getValue()).a((((long) Float.floatToRawIntBits(w04Var.y0(ef4.a(jR)))) << 32) | (((long) Float.floatToRawIntBits(w04Var.y0(ef4.b(jR)))) & 4294967295L)));
            case 21:
                ybh ybhVar = (ybh) this.u;
                bch bchVar = (bch) this.v;
                et5 et5Var10 = (et5) this.t;
                if (ybhVar.f != c85.E) {
                    bchVar.f.j(null);
                    bchVar.k = null;
                    i53.A(bchVar.e, null, null, new zbh(bchVar, ybhVar, objArr2 == true ? 1 : 0, b), 3);
                    bchVar.d.b(new zp(ybhVar.a.name()));
                }
                et5Var10.b();
                return woi.a;
            default:
                a6a a6aVar3 = (a6a) this.t;
                k1f k1fVar = (k1f) this.u;
                ut5 ut5Var = (ut5) this.v;
                rh9.a(a6aVar3, k1fVar.a, wh9.u, k1fVar.c, false, k1fVar.d, k1fVar.e, k1fVar.f, k1fVar.g, k1fVar.j, k1fVar.k, k1fVar.l, null, k1fVar.m, k1fVar.o, k1fVar.n, k1fVar.b, null, null, true, 133120);
                ut5Var.p(k1fVar.a, Boolean.FALSE);
                return woi.a;
        }
    }

    public /* synthetic */ etd(Object obj, Object obj2, et5 et5Var, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = et5Var;
    }

    public /* synthetic */ etd(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
