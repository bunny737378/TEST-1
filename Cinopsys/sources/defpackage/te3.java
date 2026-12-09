package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class te3 {
    public final lb5 a;

    public te3(lb5 lb5Var) {
        this.a = lb5Var;
    }

    public final void a(er0 er0Var) {
        lb5 lb5Var = this.a;
        HashSet<igd> hashSet = er0Var.a;
        ArrayList arrayList = new ArrayList(rl2.t0(hashSet, 10));
        for (igd igdVar : hashSet) {
            arrayList.add(jgd.a(igdVar.e(), igdVar.d(), igdVar.b(), igdVar.c(), igdVar.f()));
        }
        synchronized (((wx6) lb5Var.y)) {
            if (((wx6) lb5Var.y).b(arrayList)) {
                ((eg3) ((ai2) lb5Var.v).u).a(new xh1(lb5Var, ((wx6) lb5Var.y).a(), (byte) 19));
            }
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Updated Crashlytics Rollout State", null);
        }
    }
}
