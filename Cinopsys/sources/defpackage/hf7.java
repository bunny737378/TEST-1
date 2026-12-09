package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hf7 {
    public final bm2 a;

    public hf7(bm2 bm2Var) {
        this.a = bm2Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, String str2, la3 la3Var) {
        ef7 ef7Var;
        qo6 qo6Var;
        String str3;
        if (la3Var instanceof ef7) {
            ef7Var = (ef7) la3Var;
            int i = ef7Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ef7Var.z = i - Integer.MIN_VALUE;
            } else {
                ef7Var = new ef7(this, la3Var);
            }
        } else {
            ef7Var = new ef7(this, la3Var);
        }
        ef7 ef7Var2 = ef7Var;
        Object objE = ef7Var2.x;
        int i2 = ef7Var2.z;
        byte b = 1;
        if (i2 == 0) {
            d26.N(objE);
            qo6 qo6Var2 = qo6.b;
            sq3 sq3Var = new sq3(str, str2, b);
            bm2 bm2Var = this.a;
            df7 df7Var = new df7(bm2Var, (byte) 0);
            ef7Var2.v = qo6Var2;
            ef7Var2.w = "{key}/gifs/categories";
            ef7Var2.z = 1;
            objE = bm2Var.e(qo6Var2, "{key}/gifs/categories", sq3Var, df7Var, ef7Var2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
            qo6Var = qo6Var2;
            str3 = "{key}/gifs/categories";
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = ef7Var2.w;
            qo6Var = ef7Var2.v;
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        Object obj = pbdVar.d;
        if (obj != null) {
            return obj;
        }
        vm4.p(qo6Var, str3);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(final String str, final String str2, final int i, final int i2, final String str3, final String str4, final String str5, final String str6, la3 la3Var) {
        ff7 ff7Var;
        qo6 qo6Var;
        String str7;
        if (la3Var instanceof ff7) {
            ff7Var = (ff7) la3Var;
            int i3 = ff7Var.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ff7Var.z = i3 - Integer.MIN_VALUE;
            } else {
                ff7Var = new ff7(this, la3Var);
            }
        } else {
            ff7Var = new ff7(this, la3Var);
        }
        Object objE = ff7Var.x;
        int i4 = ff7Var.z;
        byte b = 1;
        if (i4 == 0) {
            d26.N(objE);
            qo6 qo6Var2 = qo6.b;
            gt5 gt5Var = new gt5() { // from class: bf7
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    kad kadVar = (kad) obj;
                    kadVar.getClass();
                    kadVar.d(str, "key", false);
                    kadVar.e(str2, "q", false);
                    kadVar.e(cg5.g(i, kadVar, "page", false, i2), "per_page", false);
                    kadVar.e(str3, "customer_id", false);
                    kadVar.e(str4, "locale", false);
                    kadVar.e(str5, "content_filter", false);
                    kadVar.e(str6, "format_filter", false);
                    return woi.a;
                }
            };
            bm2 bm2Var = this.a;
            df7 df7Var = new df7(bm2Var, b);
            ff7Var.v = qo6Var2;
            ff7Var.w = "{key}/gifs/search";
            ff7Var.z = 1;
            objE = bm2Var.e(qo6Var2, "{key}/gifs/search", gt5Var, df7Var, ff7Var);
            qo6Var = qo6Var2;
            str7 = "{key}/gifs/search";
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str7 = ff7Var.w;
            qo6Var = ff7Var.v;
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        Object obj = pbdVar.d;
        if (obj != null) {
            return obj;
        }
        vm4.p(qo6Var, str7);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object c(final String str, final int i, final int i2, final String str2, final String str3, final String str4, final String str5, la3 la3Var) {
        gf7 gf7Var;
        qo6 qo6Var;
        String str6;
        if (la3Var instanceof gf7) {
            gf7Var = (gf7) la3Var;
            int i3 = gf7Var.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gf7Var.z = i3 - Integer.MIN_VALUE;
            } else {
                gf7Var = new gf7(this, la3Var);
            }
        } else {
            gf7Var = new gf7(this, la3Var);
        }
        Object objE = gf7Var.x;
        int i4 = gf7Var.z;
        if (i4 == 0) {
            d26.N(objE);
            qo6 qo6Var2 = qo6.b;
            gt5 gt5Var = new gt5() { // from class: cf7
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    kad kadVar = (kad) obj;
                    kadVar.e(ee6.h(kadVar, "key", str, false, i), "page", false);
                    kadVar.e(Integer.valueOf(i2), "per_page", false);
                    kadVar.e(str2, "customer_id", false);
                    kadVar.e(str3, "locale", false);
                    kadVar.e(str4, "content_filter", false);
                    kadVar.e(str5, "format_filter", false);
                    return woi.a;
                }
            };
            bm2 bm2Var = this.a;
            df7 df7Var = new df7(bm2Var, (byte) 2);
            gf7Var.v = qo6Var2;
            gf7Var.w = "{key}/gifs/trending";
            gf7Var.z = 1;
            qo6Var = qo6Var2;
            objE = bm2Var.e(qo6Var, "{key}/gifs/trending", gt5Var, df7Var, gf7Var);
            str6 = "{key}/gifs/trending";
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str6 = gf7Var.w;
            qo6Var = gf7Var.v;
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        Object obj = pbdVar.d;
        if (obj != null) {
            return obj;
        }
        vm4.p(qo6Var, str6);
        return null;
    }
}
