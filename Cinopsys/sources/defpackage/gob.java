package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gob implements gt5 {
    public final /* synthetic */ qjc A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ gt5 C;
    public final /* synthetic */ vt5 D;
    public final /* synthetic */ aca q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ rzc w;
    public final /* synthetic */ kob x;
    public final /* synthetic */ gab y;
    public final /* synthetic */ gek z;

    public /* synthetic */ gob(aca acaVar, String str, String str2, boolean z, rzc rzcVar, kob kobVar, gab gabVar, gek gekVar, qjc qjcVar, boolean z2, gt5 gt5Var, vt5 vt5Var) {
        this.q = acaVar;
        this.t = str;
        this.u = str2;
        this.v = z;
        this.w = rzcVar;
        this.x = kobVar;
        this.y = gabVar;
        this.z = gekVar;
        this.A = qjcVar;
        this.B = z2;
        this.C = gt5Var;
        this.D = vt5Var;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0256  */
    /* JADX WARN: Code duplicated, block: B:68:0x02a3  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        ArrayList arrayList;
        String str;
        String str2;
        LinkedHashMap linkedHashMapF;
        gqb gqbVar;
        aca acaVar = this.q;
        String str3 = this.t;
        String str4 = this.u;
        boolean z = this.v;
        rzc rzcVar = this.w;
        kob kobVar = this.x;
        gab gabVar = this.y;
        gek gekVar = this.z;
        qjc qjcVar = this.A;
        boolean z2 = this.B;
        gt5 gt5Var = this.C;
        vt5 vt5Var = this.D;
        Map map = (Map) obj;
        map.getClass();
        vv0 vv0Var = (vv0) acaVar.c;
        boolean z3 = ((k90) acaVar.b).k;
        Map mapT = k2g.T(map);
        cb3 cb3Var = new cb3(z2, acaVar, str3, str4, map, gt5Var);
        ld0 ld0Var = new ld0(z2, acaVar, str3, str4, map, vt5Var, (byte) 5);
        str3.getClass();
        rzcVar.getClass();
        kobVar.getClass();
        qjcVar.getClass();
        vv0 vv0Var2 = vv0Var;
        List listM0 = ze0.M0(new String[]{str3, str4, String.valueOf(z), String.valueOf(z3), mapT.toString(), rzcVar.toString(), qjcVar.toString()});
        k3b k3bVar = new k3b("fetch_token", str3);
        k3b k3bVar2 = new k3b("product_ids", rzcVar.a);
        k3b k3bVar3 = new k3b("platform_product_ids", rzcVar.j);
        k3b k3bVar4 = new k3b("app_user_id", str4);
        k3b k3bVar5 = new k3b("is_restore", Boolean.valueOf(z));
        hqb hqbVar = rzcVar.c;
        k3b k3bVar6 = new k3b("presented_offering_identifier", hqbVar != null ? hqbVar.q : null);
        k3b k3bVar7 = new k3b("presented_placement_identifier", hqbVar != null ? hqbVar.t : null);
        k3b k3bVar8 = new k3b("presented_checkpoint_identifier", hqbVar != null ? hqbVar.v : null);
        k3b k3bVar9 = new k3b("presented_trace_id", hqbVar != null ? hqbVar.w : null);
        k3b k3bVar10 = new k3b("applied_targeting_rule", (hqbVar == null || (gqbVar = hqbVar.u) == null) ? null : jk8.S(new k3b("revision", Integer.valueOf(gqbVar.q)), new k3b("rule_id", gqbVar.t)));
        k3b k3bVar11 = new k3b("observer_mode", Boolean.valueOf(!z3));
        String lowerCase = qjcVar.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        k3b k3bVar12 = new k3b("purchase_completed_by", lowerCase);
        k3b k3bVar13 = new k3b("price", rzcVar.d);
        k3b k3bVar14 = new k3b("currency", rzcVar.f);
        k3b k3bVar15 = new k3b("attributes", (mapT.isEmpty() || vv0Var2.a.f.t) ? null : mapT);
        k3b k3bVar16 = new k3b("normal_duration", rzcVar.n);
        k3b k3bVar17 = new k3b("store_user_id", rzcVar.l);
        List list = rzcVar.h;
        if (list != null) {
            arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                uqb uqbVar = (uqb) it.next();
                uqbVar.getClass();
                k3b k3bVar18 = k3bVar11;
                k3b k3bVar19 = new k3b("billingPeriod", uqbVar.q.u);
                k3b k3bVar20 = new k3b("billingCycleCount", uqbVar.u);
                k3b k3bVar21 = new k3b("recurrenceMode", uqbVar.t.a());
                sqb sqbVar = uqbVar.v;
                arrayList.add(jk8.S(k3bVar19, k3bVar20, k3bVar21, new k3b("formattedPrice", sqbVar.q), new k3b("priceAmountMicros", Long.valueOf(sqbVar.t)), new k3b("priceCurrencyCode", sqbVar.u)));
                it = it;
                k3bVar3 = k3bVar3;
                k3bVar11 = k3bVar18;
            }
        } else {
            arrayList = null;
        }
        k3b k3bVar22 = k3bVar3;
        k3b k3bVar23 = k3bVar11;
        k3b k3bVar24 = new k3b("pricing_phases", arrayList);
        l9d l9dVar = rzcVar.i;
        if (l9dVar != null) {
            kag kagVar = vv0Var2.a.c;
            kagVar.getClass();
            rag ragVarB = tag.b(l9dVar);
            if (ragVarB == null) {
                str = null;
            } else {
                int i = sag.a[kagVar.ordinal()];
                if (i == 1) {
                    str = ((uag) jk8.R(ragVarB, tag.a)).b;
                } else if (i == 2) {
                    str = ((uag) jk8.R(ragVarB, tag.a)).c;
                } else {
                    str = null;
                }
            }
        } else {
            str = null;
        }
        k3b k3bVar25 = new k3b("proration_mode", str);
        int i2 = job.a[kobVar.ordinal()];
        if (i2 == 1) {
            str2 = "restore";
        } else if (i2 == 2) {
            str2 = "purchase";
        } else {
            if (i2 != 3) {
                qp3.c();
                return null;
            }
            str2 = "unsynced_active_purchases";
        }
        k3b k3bVar26 = new k3b("initiation_source", str2);
        if (gabVar != null) {
            ga7 ga7Var = gab.i;
            ga7Var.getClass();
            id7 id7VarSerializer = gab.Companion.serializer();
            id7VarSerializer.getClass();
            LinkedHashMap linkedHashMapS = lt4.s(zsk.c0(ga7Var, gabVar, id7VarSerializer));
            if (linkedHashMapS != null) {
                linkedHashMapF = zsk.F(linkedHashMapS);
            } else {
                linkedHashMapF = null;
            }
        } else {
            linkedHashMapF = null;
        }
        uv0 uv0Var = new uv0(vv0Var2, zsk.F(jk8.S(k3bVar, k3bVar2, k3bVar22, k3bVar4, k3bVar5, k3bVar6, k3bVar7, k3bVar8, k3bVar9, k3bVar10, k3bVar23, k3bVar12, k3bVar13, k3bVar14, k3bVar15, k3bVar16, k3bVar17, k3bVar24, k3bVar25, k3bVar26, new k3b("paywall", linkedHashMapF), new k3b("presented_workflow_id", gekVar != null ? gekVar.a : null), new k3b("presented_step_id", gekVar != null ? gekVar.b : null), new k3b("sdk_originated", Boolean.valueOf(rzcVar.k)), new k3b("payload_version", 1))), bn1.O(new k3b("app_user_id", str4), new k3b("fetch_token", str3)), zsk.F(jk8.S(new k3b("price_string", rzcVar.e), new k3b("marketplace", rzcVar.m))), str4, listM0);
        synchronized (vv0Var2) {
            try {
                try {
                    vv0Var2.b(vv0Var2.h, uv0Var, vv0Var2.b, listM0, new k3b(cb3Var, ld0Var), lz3.NONE);
                } catch (Throwable th) {
                    th = th;
                    vv0Var2 = vv0Var2;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return woi.a;
    }
}
