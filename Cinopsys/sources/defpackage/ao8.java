package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ao8 {
    public final bm2 a;

    public ao8(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public static Object a(ao8 ao8Var, int i, String str, la3 la3Var, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        bm2 bm2Var = ao8Var.a;
        return bm2Var.e(qo6.b, "following/activity", new un8(i, str), new df7(bm2Var, (byte) 9), la3Var);
    }

    public static Object d(ao8 ao8Var, String str, String str2, la3 la3Var, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        int i2 = (i & 4) != 0 ? 1000 : 4;
        bm2 bm2Var = ao8Var.a;
        return bm2Var.e(qo6.b, "lists/official/{slug}/items", new vn8(str, str2, i2, (byte) 0), new df7(bm2Var, (byte) 13), la3Var);
    }

    public static Object e(ao8 ao8Var, aq8 aq8Var) {
        bm2 bm2Var = ao8Var.a;
        return bm2Var.e(qo6.b, "lists/official", new il8((byte) 2), new df7(bm2Var, (byte) 14), aq8Var);
    }

    public static Object f(ao8 ao8Var, final long j, final String str, la3 la3Var, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        final int i2 = (i & 4) != 0 ? 1000 : 5;
        bm2 bm2Var = ao8Var.a;
        return bm2Var.e(qo6.b, "lists/{id}/items", new gt5() { // from class: zn8
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                kad kadVar = (kad) obj;
                ee6.p(kadVar, j, "id", false);
                kadVar.e(str, "cursor", false);
                kadVar.e(Integer.valueOf(i2), "limit", false);
                kadVar.e("poster", "append_to_response", false);
                return woi.a;
            }
        }, new df7(bm2Var, (byte) 15), la3Var);
    }

    public static Object g(ao8 ao8Var, String str, cq8 cq8Var) {
        bm2 bm2Var = ao8Var.a;
        return bm2Var.e(qo6.b, "lists/search", new bf6(str, (byte) 18), new df7(bm2Var, (byte) 23), cq8Var);
    }

    public final Object b(long j, a49 a49Var) {
        qo6 qo6Var = qo6.b;
        byte b = 10;
        xa xaVar = new xa(j, b);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "lists/{id}", xaVar, new df7(bm2Var, b), a49Var);
    }

    public final Object c(String str, a49 a49Var) {
        qo6 qo6Var = qo6.b;
        bf6 bf6Var = new bf6(str, (byte) 16);
        bm2 bm2Var = this.a;
        return bm2Var.e(qo6Var, "lists/official/{slug}", bf6Var, new df7(bm2Var, (byte) 12), a49Var);
    }
}
