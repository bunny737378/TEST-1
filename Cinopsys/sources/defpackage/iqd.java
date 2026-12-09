package defpackage;

import android.util.Log;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iqd implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ iqd(gdk gdkVar, bdk bdkVar) {
        this.q = (byte) 23;
        this.t = bdkVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws JSONException {
        String strL;
        String str;
        byte b = this.q;
        byte b2 = 7;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                lqd lqdVar = (lqd) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                c4b c4bVar = lqdVar.a;
                float fH = c4bVar.h() + fFloatValue + lqdVar.g;
                float fT = zsk.t(fH, 0.0f, lqdVar.f.h());
                boolean z = fH == fT;
                float fH2 = fT - c4bVar.h();
                int iRound = Math.round(fH2);
                c4bVar.i(c4bVar.h() + iRound);
                lqdVar.g = fH2 - iRound;
                if (!z) {
                    fFloatValue = fH2;
                }
                return Float.valueOf(fFloatValue);
            case 1:
                nrd nrdVar = (nrd) obj2;
                return new rma(nrdVar.d(nrdVar.k, ((rma) obj).a, nrdVar.j));
            case 2:
                j8e.r((l8e) obj, ((hgd) obj2).a);
                return woi.a;
            case 3:
                ((List) obj).add((Float) ((gn7) obj2).b());
                return true;
            case 4:
                obj.getClass();
                return ((wg) obj2).b();
            case 5:
                return new r47(((ipe) obj2).j);
            case 6:
                i4f i4fVar = (i4f) obj;
                i4fVar.getClass();
                i4fVar.a = (z9a) obj2;
                return woi.a;
            case 7:
                hg1 hg1Var = (hg1) obj;
                hg1Var.getClass();
                hg1Var.a = (aaa) obj2;
                hg1Var.b = true;
                return woi.a;
            case 8:
                srf srfVar = (srf) obj2;
                xcd xcdVar = (xcd) obj;
                xcdVar.o(srfVar.G);
                xcdVar.p(srfVar.H);
                xcdVar.c(srfVar.I);
                xcdVar.w(0.0f);
                xcdVar.D(0.0f);
                xcdVar.r(srfVar.J);
                xcdVar.k(0.0f);
                xcdVar.m(srfVar.K);
                xcdVar.e(srfVar.L);
                xcdVar.v(srfVar.M);
                xcdVar.s(srfVar.N);
                xcdVar.f(srfVar.O);
                xcdVar.h(null);
                xcdVar.d(srfVar.P);
                xcdVar.u(srfVar.Q);
                xcdVar.g(0);
                byte b3 = srfVar.R;
                if (xcdVar.N != b3) {
                    xcdVar.q |= 524288;
                    xcdVar.N = b3;
                }
                og7 og7Var = srfVar.S;
                if (!e77.i(xcdVar.J, og7Var)) {
                    xcdVar.q |= 1048576;
                    xcdVar.J = og7Var;
                }
                return woi.a;
            case 9:
                ksf ksfVar = (ksf) obj2;
                s32 s32Var = ksfVar.x;
                s32Var.getClass();
                if (!e77.i(ksfVar.x, s32Var)) {
                    gpb.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                z3a z3aVar = ksfVar.w;
                Object obj3 = ksfVar.u;
                if (z3aVar != null) {
                    if (obj3 != null) {
                        gpb.b("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    z3aVar.a(obj);
                } else if (obj3 == null) {
                    ksfVar.u = obj;
                } else {
                    z3a z3aVar2 = eod.a;
                    z3a z3aVar3 = new z3a();
                    z3aVar3.a(obj3);
                    z3aVar3.a(obj);
                    ksfVar.w = z3aVar3;
                    ksfVar.u = null;
                }
                return woi.a;
            case 10:
                pzf pzfVar = (pzf) obj2;
                synchronized (pzfVar.g) {
                    ozf ozfVar = pzfVar.i;
                    ozfVar.getClass();
                    Object obj4 = ozfVar.b;
                    obj4.getClass();
                    int i = ozfVar.d;
                    l3a l3aVar = ozfVar.c;
                    if (l3aVar == null) {
                        l3aVar = new l3a();
                        ozfVar.c = l3aVar;
                        ozfVar.a().m(obj4, l3aVar);
                    }
                    ozfVar.e(obj, i, obj4, l3aVar);
                }
                return woi.a;
            case 11:
                String str2 = (String) obj;
                Object obj5 = ((JSONObject) obj2).get(str2);
                obj5.getClass();
                JSONObject jSONObject = (JSONObject) obj5;
                Iterator<String> itKeys = jSONObject.keys();
                itKeys.getClass();
                return new k3b(str2, jk8.a0(new hgi(d9e.O(itKeys), new tof(jSONObject, b2))));
            case 12:
                a30 a30Var = (a30) obj;
                ((ut5) obj2).p(a30Var.e.getValue(), ick.i.b.j(a30Var.f));
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                yh1 yh1Var = (yh1) obj2;
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                qe8 qe8Var = qe8.RC_ERROR;
                tn tnVar = new tn(qe8Var, ujcVar, (byte) 4);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) tnVar.b();
                            Log.d(strL, str);
                        }
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) tnVar.b());
                        }
                        yh1Var.j(ujcVar);
                        return woi.a;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) tnVar.b());
                        yh1Var.j(ujcVar);
                        return woi.a;
                    default:
                        qp3.c();
                        return null;
                }
            case 14:
                rlh rlhVar = (rlh) obj;
                rlhVar.getClass();
                rlhVar.a = (ulh) obj2;
                return woi.a;
            case 15:
                eeh eehVar = (eeh) obj;
                eehVar.getClass();
                eehVar.a = (ui) obj2;
                return woi.a;
            case 16:
                return new ch((rgi) obj2, (byte) 8);
            case 17:
                return new ch((qgi) obj2, b2);
            case 18:
                vwi vwiVar = (vwi) obj2;
                ph4 ph4Var = (ph4) obj;
                a66 a66Var = vwiVar.b;
                float f = vwiVar.o;
                float f2 = vwiVar.p;
                ai2 ai2VarE0 = ph4Var.E0();
                long jO = ai2VarE0.O();
                ai2VarE0.H().j();
                try {
                    ((p26) ai2VarE0.t).A(f, f2, 0L);
                    a66Var.a(ph4Var);
                    return woi.a;
                } finally {
                    lra.v(ai2VarE0, jO);
                }
            case 19:
                b0j b0jVarA = ((c0j) obj2).a();
                a0j a0jVar = (a0j) b0jVarA.b.g(obj);
                if (a0jVar != null) {
                    a0jVar.d = true;
                    if (a0jVar.c <= 0) {
                        b0jVarA.e(obj);
                    }
                }
                return woi.a;
            case 20:
                uyj uyjVar = (uyj) obj;
                uyjVar.getClass();
                uyjVar.a = (pxj) obj2;
                return woi.a;
            case 21:
                raj rajVar = (raj) obj;
                rajVar.getClass();
                rajVar.a = (z9a) obj2;
                return woi.a;
            case 22:
                hg1 hg1Var2 = (hg1) obj;
                hg1Var2.getClass();
                hg1Var2.a = (aaa) obj2;
                hg1Var2.b = true;
                return woi.a;
            default:
                bdk bdkVar = (bdk) obj2;
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                jjd jjdVarF0 = bjdVar.f0("UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`backoff_on_system_interruptions` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?");
                try {
                    uug.b(jjdVarF0, bdkVar);
                    jjdVarF0.Z();
                    bv3.l(jjdVarF0, null);
                    zsk.J(bjdVar);
                    return woi.a;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        bv3.l(jjdVarF0, th);
                        throw th2;
                    }
                }
        }
    }

    public /* synthetic */ iqd(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
