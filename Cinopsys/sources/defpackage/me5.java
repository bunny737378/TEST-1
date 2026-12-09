package defpackage;

import android.util.Log;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class me5 implements kfg, ka3 {
    public final /* synthetic */ oe5 q;

    public /* synthetic */ me5(oe5 oe5Var) {
        this.q = oe5Var;
    }

    @Override // defpackage.ka3
    public final Object h(nfl nflVar) {
        boolean z;
        oe5 oe5Var = this.q;
        if (nflVar.j()) {
            s23 s23Var = oe5Var.d;
            synchronized (s23Var) {
                s23Var.c = leg.l0(null);
            }
            h33 h33Var = s23Var.b;
            synchronized (h33Var) {
                h33Var.a.deleteFile(h33Var.b);
            }
            u23 u23Var = (u23) nflVar.h();
            if (u23Var != null) {
                JSONArray jSONArray = u23Var.d;
                jd5 jd5Var = oe5Var.b;
                if (jd5Var != null) {
                    try {
                        jd5Var.c(oe5.j(jSONArray));
                    } catch (d4 e) {
                        Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e);
                    } catch (JSONException e2) {
                        Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e2);
                    }
                }
                gy0 gy0Var = oe5Var.k;
                try {
                    er0 er0VarV = ((pq6) gy0Var.u).v(u23Var);
                    Iterator it = ((Set) gy0Var.w).iterator();
                    while (it.hasNext()) {
                        ((Executor) gy0Var.v).execute(new yt((te3) it.next(), er0VarV, (byte) 11));
                    }
                } catch (qe5 e3) {
                    Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e3);
                }
            } else {
                Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.kfg
    public final nfl m(Object obj) {
        return this.q.a();
    }
}
