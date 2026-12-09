package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dy1 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ dy1(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
        this.v = obj3;
    }

    private final void a() {
        byte b;
        boolean z;
        y9e y9eVar = (y9e) this.u;
        v4g v4gVar = (v4g) this.t;
        final ssb ssbVar = (ssb) y9eVar.t;
        ssbVar.getClass();
        bck bckVar = v4gVar.a;
        final String str = bckVar.a;
        final ArrayList arrayList = new ArrayList();
        bdk bdkVar = (bdk) ssbVar.e.n(new Callable() { // from class: rsb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkDatabase workDatabase = ssbVar.e;
                idk idkVarX = workDatabase.x();
                idkVarX.getClass();
                String str2 = str;
                str2.getClass();
                arrayList.addAll((List) bki.P(idkVarX.a, true, false, new e60(str2, (byte) 20)));
                return workDatabase.w().e(str2);
            }
        });
        byte b2 = 9;
        if (bdkVar == null) {
            df8.e().h(ssb.l, "Didn't find WorkSpec for id " + bckVar);
            ssbVar.d.e.execute(new yt(ssbVar, bckVar, b2));
            return;
        }
        synchronized (ssbVar.k) {
            synchronized (ssbVar.k) {
                try {
                    b = 1;
                    z = ssbVar.c(str) != null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                Set set = (Set) ssbVar.h.get(str);
                if (((v4g) set.iterator().next()).a.b == bckVar.b) {
                    set.add(v4gVar);
                    df8.e().a(ssb.l, "Work " + bckVar + " is already enqueued for processing");
                } else {
                    ssbVar.d.e.execute(new yt(ssbVar, bckVar, b2));
                }
                return;
            }
            if (bdkVar.t != bckVar.b) {
                ssbVar.d.e.execute(new yt(ssbVar, bckVar, b2));
                return;
            }
            vdk vdkVar = new vdk(new ty2(ssbVar.b, ssbVar.c, ssbVar.d, ssbVar, ssbVar.e, bdkVar, arrayList));
            ac3 ac3Var = vdkVar.d.b;
            w97 w97VarI = ick.i();
            ac3Var.getClass();
            ox1 ox1VarE = bv3.E(i53.G(ac3Var, w97VarI), new tdk(vdkVar, null, b));
            ox1VarE.t.a(new dy1(ssbVar, ox1VarE, vdkVar, (byte) 5), ssbVar.d.e);
            ssbVar.g.put(str, vdkVar);
            HashSet hashSet = new HashSet();
            hashSet.add(v4gVar);
            ssbVar.h.put(str, hashSet);
            df8.e().a(ssb.l, ssb.class.getSimpleName() + ": processing " + bckVar);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObjectOptJSONObject;
        bck bckVarF;
        ArrayList arrayList;
        int i = 0;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean z = false;
        boolean zD = false;
        boolean zBooleanValue = true;
        switch (this.q) {
            case 0:
                WorkDatabase workDatabase = (WorkDatabase) this.u;
                String str = (String) this.t;
                gck gckVar = (gck) this.v;
                gdk gdkVarW = workDatabase.w();
                gdkVarW.getClass();
                str.getClass();
                Iterator it = ((List) bki.P(gdkVarW.a, true, false, new e60(str, (byte) 15))).iterator();
                while (it.hasNext()) {
                    ual.h(gckVar, (String) it.next());
                }
                return;
            case 1:
                m3d m3dVar = (m3d) this.u;
                String str2 = (String) this.t;
                u23 u23Var = (u23) this.v;
                pq6 pq6Var = m3dVar.a;
                io ioVar = (io) ((hgc) pq6Var.t).get();
                if (ioVar != null) {
                    JSONObject jSONObject = u23Var.e;
                    if (jSONObject.length() >= 1) {
                        JSONObject jSONObject2 = u23Var.b;
                        if (jSONObject2.length() < 1 || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str2)) == null) {
                            return;
                        }
                        String strOptString = jSONObjectOptJSONObject.optString("choiceId");
                        if (strOptString.isEmpty()) {
                            return;
                        }
                        synchronized (((Map) pq6Var.u)) {
                            if (!strOptString.equals(((Map) pq6Var.u).get(str2))) {
                                ((Map) pq6Var.u).put(str2, strOptString);
                                Bundle bundle = new Bundle();
                                bundle.putString("arm_key", str2);
                                bundle.putString("arm_value", jSONObject2.optString(str2));
                                bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                                bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                                bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                                jo joVar = (jo) ioVar;
                                joVar.a("fp", "personalization_assignment", bundle);
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("_fpid", strOptString);
                                joVar.a("fp", "_fpc", bundle2);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                lo4 lo4Var = (lo4) this.u;
                yy1 yy1Var = (yy1) this.t;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.v;
                try {
                    qn5 qn5VarU = bn1.u(lo4Var.q);
                    if (qn5VarU == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    pn5 pn5Var = (pn5) ((ho4) qn5VarU.b);
                    synchronized (pn5Var.u) {
                        try {
                            pn5Var.w = threadPoolExecutor;
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    ((ho4) qn5VarU.b).a(new ko4(yy1Var, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    yy1Var.o0(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 3:
                ((GaugeManager) this.u).lambda$stopCollectingGauges$3((String) this.t, (bd0) this.v);
                return;
            case 4:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.u;
                lx1 lx1Var = (lx1) this.t;
                et5 et5Var = (et5) this.v;
                if (atomicBoolean.get()) {
                    return;
                }
                try {
                    lx1Var.a(et5Var.b());
                    return;
                } catch (Throwable th3) {
                    lx1Var.b(th3);
                    return;
                }
            case 5:
                ssb ssbVar = (ssb) this.u;
                ox1 ox1Var = (ox1) this.t;
                vdk vdkVar = (vdk) this.v;
                ssbVar.getClass();
                try {
                    zBooleanValue = ((Boolean) ox1Var.t.get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused) {
                }
                synchronized (ssbVar.k) {
                    bckVarF = ual.F(vdkVar.a);
                    String str3 = bckVarF.a;
                    if (ssbVar.c(str3) == vdkVar) {
                        ssbVar.b(str3);
                    }
                    df8.e().a(ssb.l, ssb.class.getSimpleName() + " " + str3 + " executed; reschedule = " + zBooleanValue);
                    arrayList = new ArrayList(ssbVar.j);
                    break;
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((h05) obj).b(bckVarF, zBooleanValue);
                }
                return;
            case 6:
                ((SessionManager) this.u).lambda$setApplicationContext$0((Context) this.t, (sbb) this.v);
                return;
            case 7:
                qhi qhiVar = (qhi) this.u;
                arh arhVar = (arh) this.t;
                bd0 bd0Var = (bd0) this.v;
                mbb mbbVarT = nbb.t();
                mbbVarT.j();
                ((nbb) mbbVarT.t).x(arhVar);
                qhiVar.d(mbbVarT, bd0Var);
                return;
            case 8:
                qhi qhiVar2 = (qhi) this.u;
                jaa jaaVar = (jaa) this.t;
                bd0 bd0Var2 = (bd0) this.v;
                qhiVar2.getClass();
                mbb mbbVarT2 = nbb.t();
                mbbVarT2.j();
                ((nbb) mbbVarT2.t).w(jaaVar);
                qhiVar2.d(mbbVarT2, bd0Var2);
                return;
            case 9:
                a();
                return;
            default:
                sdk sdkVar = (sdk) this.u;
                j1d j1dVar = (j1d) this.t;
                vdk vdkVar2 = (vdk) this.v;
                if (!(sdkVar instanceof pdk)) {
                    if (sdkVar instanceof odk) {
                        vdkVar2.a(new k78());
                        j1dVar.q = false;
                        return;
                    } else {
                        if (sdkVar instanceof qdk) {
                            j1dVar.q = vdkVar2.d(((qdk) sdkVar).a());
                            return;
                        }
                        if (!(sdkVar instanceof rdk)) {
                            qp3.c();
                            return;
                        }
                        if (((rdk) sdkVar).a()) {
                            zD = vdkVar2.d(-256);
                        } else {
                            vdkVar2.a(new k78());
                        }
                        j1dVar.q = zD;
                        return;
                    }
                }
                n78 n78Var = ((pdk) sdkVar).a;
                gdk gdkVar = vdkVar2.h;
                String str4 = vdkVar2.c;
                dck dckVarD = gdkVar.d(str4);
                tck tckVarV = vdkVar2.g.v();
                tckVarV.getClass();
                bki.P(tckVarV.a, false, true, new e60(str4, (byte) 11));
                if (dckVarD != null) {
                    if (dckVarD == dck.t) {
                        bdk bdkVar = vdkVar2.a;
                        String str5 = vdkVar2.k;
                        if (n78Var instanceof m78) {
                            df8.e().f(wdk.a, "Worker result SUCCESS for ".concat(str5));
                            if (bdkVar.c()) {
                                vdkVar2.c();
                            } else {
                                gdkVar.j(dck.u, str4);
                                ln3 ln3Var = ((m78) n78Var).a;
                                ln3Var.getClass();
                                bki.P(gdkVar.a, false, true, new i2b(ln3Var, str4, (byte) 24));
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                f14 f14Var = vdkVar2.i;
                                for (String str6 : f14Var.a(str4)) {
                                    if (gdkVar.d(str6) == dck.w && ((Boolean) bki.P(f14Var.a, true, false, new e60(str6, (byte) 3))).booleanValue()) {
                                        df8.e().f(wdk.a, "Setting status to enqueued for ".concat(str6));
                                        gdkVar.j(dck.q, str6);
                                        gdkVar.i(str6, jCurrentTimeMillis);
                                        vdkVar2.m.add(str6);
                                    }
                                }
                            }
                        } else if (n78Var instanceof l78) {
                            df8.e().f(wdk.a, "Worker result RETRY for ".concat(str5));
                            vdkVar2.b(-256);
                            z = true;
                        } else {
                            df8.e().f(wdk.a, "Worker result FAILURE for ".concat(str5));
                            if (bdkVar.c()) {
                                vdkVar2.c();
                            } else {
                                vdkVar2.f(n78Var);
                            }
                        }
                    } else if (!dckVarD.a()) {
                        vdkVar2.b(-512);
                        z = true;
                    }
                }
                j1dVar.q = z;
                return;
        }
    }
}
