package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hh4 {
    public static final /* synthetic */ int a = 0;

    static {
        int i = 3;
        ja3 ja3Var = null;
        new ah4(i, ja3Var, (byte) 0);
        new ah4(i, ja3Var, (byte) 1);
    }

    public static final boolean a(dsa dsaVar, float f) {
        if (dsaVar == dsa.t) {
            return f <= 30.0f;
        }
        return f > 30.0f && f <= 90.0f;
    }

    public static boolean b(bmb bmbVar) {
        List list = bmbVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jmb jmbVar = (jmb) list.get(i);
            if (jmbVar.d && !q7b.C(jmbVar)) {
                return false;
            }
        }
        List list2 = bmbVar.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (q7b.C((jmb) list2.get(i2))) {
                return true;
            }
        }
        return false;
    }

    public static final long c(long j) {
        return qsh.a(Float.isNaN(qxi.d(j)) ? 0.0f : qxi.d(j), Float.isNaN(qxi.e(j)) ? 0.0f : qxi.e(j));
    }

    public static final void d(qg4 qg4Var, ya yaVar) {
        cs4.m0(qg4Var, new j0((Object) yaVar, (byte) 26));
    }
}
