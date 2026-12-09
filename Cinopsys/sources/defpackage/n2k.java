package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n2k {
    public final bm2 a;

    public n2k(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public final Object a(List list, String str, wwj wwjVar) {
        qo6 qo6Var = qo6.c;
        b5h b5hVar = new b5h(str, list, (byte) 12);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "sync/tracklogs/remove", b5hVar, new m2k(bm2Var, (byte) 1), wwjVar);
    }

    public final Object b(String str, o6k o6kVar, String str2, ja3 ja3Var) {
        qo6 qo6Var = qo6.c;
        crj crjVar = new crj(str2, o6kVar, (byte) 1);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, str, crjVar, new m2k(bm2Var, (byte) 6), ja3Var);
    }
}
