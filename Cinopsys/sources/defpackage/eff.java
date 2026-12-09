package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class eff {
    public final bm2 a;

    public eff(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public static Object c(eff effVar, String str, int i, la3 la3Var, int i2) {
        byte b = 1;
        if ((i2 & 2) != 0) {
            i = 1;
        }
        boolean z = (i2 & 8) == 0;
        bm2 bm2Var = effVar.a;
        return bm2Var.e(qo6.b, "lists/user/{userId}", new vw6(b, i, str, z), new dff(bm2Var, (byte) 4), la3Var);
    }

    public final Object a(long j, jcf jcfVar, la3 la3Var) {
        qo6 qo6Var = qo6.c;
        byte b = 0;
        aff affVar = new aff(j, jcfVar, b);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "lists/{listId}/items", affVar, new dff(bm2Var, b), la3Var);
    }

    public final Object b(final long j, final int i, final int i2, la3 la3Var) {
        qo6 qo6Var = qo6.b;
        gt5 gt5Var = new gt5() { // from class: bff
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.c("Cache-Control", "no-cache, no-store");
                kadVar.d(Long.valueOf(j), "listId", false);
                kadVar.e(cg5.g(i, kadVar, "page", false, i2), "limit", false);
                return woi.a;
            }
        };
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "lists/{listId}", gt5Var, new dff(bm2Var, (byte) 3), la3Var);
    }
}
