package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vof {
    public final bm2 a;

    public vof(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public static Object c(vof vofVar, String str, String str2, String str3, eif eifVar) {
        bm2 bm2Var = vofVar.a;
        return bm2Var.e(qo6.b, "sync/all-items/{type}/", new ulb(str, str2, str3, (byte) 2), new dff(bm2Var, (byte) 16), eifVar);
    }

    public static Object d(vof vofVar, ajf ajfVar) {
        bm2 bm2Var = vofVar.a;
        return bm2Var.e(qo6.b, "sync/all-items/", new n6f((byte) 15), new dff(bm2Var, (byte) 17), ajfVar);
    }

    public static Object e(vof vofVar, String str, String str2, sif sifVar) {
        bm2 bm2Var = vofVar.a;
        return bm2Var.e(qo6.b, "sync/all-items/", new sq3(str, str2, (byte) 19), new dff(bm2Var, (byte) 18), sifVar);
    }

    public final Object a(l3f l3fVar, la3 la3Var) {
        qo6 qo6Var = qo6.c;
        tof tofVar = new tof((Object) l3fVar, (byte) 1);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "sync/add-to-list", tofVar, new dff(bm2Var, (byte) 11), la3Var);
    }

    public final Object b(g6f g6fVar, pof pofVar) {
        qo6 qo6Var = qo6.c;
        tof tofVar = new tof((Object) g6fVar, (byte) 0);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "scrobble/checkin", tofVar, new dff(bm2Var, (byte) 12), pofVar);
    }

    public final Object f(uaf uafVar, la3 la3Var) {
        qo6 qo6Var = qo6.c;
        sof sofVar = new sof(uafVar, (byte) 1);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "sync/history/remove", sofVar, new dff(bm2Var, (byte) 20), la3Var);
    }

    public final Object g(ilf ilfVar, ujf ujfVar) {
        qo6 qo6Var = qo6.c;
        uof uofVar = new uof(ilfVar, (byte) 0);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "sync/ratings/remove", uofVar, new dff(bm2Var, (byte) 21), ujfVar);
    }
}
