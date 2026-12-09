package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class o23 implements Runnable {
    public final /* synthetic */ int q;
    public final /* synthetic */ long t;
    public final /* synthetic */ p23 u;

    public o23(p23 p23Var, int i, long j) {
        this.u = p23Var;
        this.q = i;
        this.t = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final p23 p23Var = this.u;
        int i = this.q;
        final long j = this.t;
        synchronized (p23Var) {
            final int i2 = i - 1;
            final nfl nflVarC = ((z23) p23Var.d).c(3 - i2);
            final nfl nflVarB = ((s23) p23Var.e).b();
            leg.Z0(nflVarC, nflVarB).f((ScheduledExecutorService) p23Var.g, new ka3() { // from class: n23
                @Override // defpackage.ka3
                public final Object h(nfl nflVar) throws JSONException {
                    Boolean boolValueOf;
                    p23 p23Var2 = p23Var;
                    nfl nflVar2 = nflVarC;
                    nfl nflVar3 = nflVarB;
                    long j2 = j;
                    int i3 = i2;
                    if (!nflVar2.j()) {
                        return leg.k0(new pe5(nflVar2.g(), "Failed to auto-fetch config update."));
                    }
                    if (!nflVar3.j()) {
                        return leg.k0(new pe5(nflVar3.g(), "Failed to get activated config for auto-fetch"));
                    }
                    y23 y23Var = (y23) nflVar2.h();
                    u23 u23VarA = (u23) nflVar3.h();
                    u23 u23Var = y23Var.b;
                    if (u23Var != null) {
                        boolValueOf = Boolean.valueOf(u23Var.f >= j2);
                    } else {
                        boolValueOf = Boolean.valueOf(y23Var.a == 1);
                    }
                    if (!boolValueOf.booleanValue()) {
                        Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
                        p23Var2.a(i3, j2);
                        return leg.l0(null);
                    }
                    if (y23Var.b == null) {
                        Log.d("FirebaseRemoteConfig", "The fetch succeeded, but the backend had no updates.");
                        return leg.l0(null);
                    }
                    if (u23VarA == null) {
                        u23VarA = u23.d().a();
                    }
                    u23 u23Var2 = y23Var.b;
                    JSONObject jSONObject = u23VarA.e;
                    JSONObject jSONObject2 = u23Var2.a;
                    JSONObject jSONObject3 = u23Var2.b;
                    JSONObject jSONObject4 = u23Var2.e;
                    JSONObject jSONObject5 = u23.a(new JSONObject(jSONObject2.toString())).b;
                    HashMap mapC = u23VarA.c();
                    HashMap mapC2 = u23Var2.c();
                    HashMap mapB = u23VarA.b();
                    HashMap mapB2 = u23Var2.b();
                    HashSet hashSet = new HashSet();
                    JSONObject jSONObject6 = u23VarA.b;
                    Iterator<String> itKeys = jSONObject6.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!jSONObject3.has(next)) {
                            hashSet.add(next);
                        } else if (!jSONObject6.get(next).equals(jSONObject3.get(next))) {
                            hashSet.add(next);
                        } else if ((jSONObject.has(next) && !jSONObject4.has(next)) || (!jSONObject.has(next) && jSONObject4.has(next))) {
                            hashSet.add(next);
                        } else if (jSONObject.has(next) && jSONObject4.has(next) && !jSONObject.getJSONObject(next).toString().equals(jSONObject4.getJSONObject(next).toString())) {
                            hashSet.add(next);
                        } else if (mapC.containsKey(next) != mapC2.containsKey(next)) {
                            hashSet.add(next);
                        } else if (mapC.containsKey(next) && mapC2.containsKey(next) && !((Map) mapC.get(next)).equals(mapC2.get(next))) {
                            hashSet.add(next);
                        } else if (mapB.containsKey(next) != mapB2.containsKey(next)) {
                            hashSet.add(next);
                        } else if (mapB2.containsKey(next) && mapB.containsKey(next) && !((JSONObject) mapB2.get(next)).toString().equals(((JSONObject) mapB.get(next)).toString())) {
                            hashSet.add(next);
                        } else {
                            jSONObject5.remove(next);
                        }
                    }
                    Iterator<String> itKeys2 = jSONObject5.keys();
                    while (itKeys2.hasNext()) {
                        hashSet.add(itKeys2.next());
                    }
                    if (hashSet.isEmpty()) {
                        Log.d("FirebaseRemoteConfig", "Config was fetched, but no params changed.");
                        return leg.l0(null);
                    }
                    oo0 oo0Var = new oo0(hashSet);
                    synchronized (p23Var2) {
                        Iterator it = ((CopyOnWriteArraySet) p23Var2.b).iterator();
                        while (it.hasNext()) {
                            ((l33) it.next()).a(oo0Var);
                        }
                    }
                    return leg.l0(null);
                }
            });
        }
    }
}
