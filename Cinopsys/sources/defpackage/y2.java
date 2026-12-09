package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class y2 implements id7 {
    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVarE = e();
        h13 h13VarC = jv3Var.c(i9eVarE);
        Object objS = null;
        String strO = null;
        while (true) {
            int iK = h13VarC.k(e());
            if (iK == -1) {
                if (objS != null) {
                    h13VarC.a(i9eVarE);
                    return objS;
                }
                ds.g(bjb.p("Polymorphic value has not been read for class ", strO));
                return null;
            }
            if (iK == 0) {
                strO = h13VarC.o(e(), iK);
            } else {
                if (iK != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    if (strO == null) {
                        strO = "unknown class";
                    }
                    sb.append(strO);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(iK);
                    throw new o9e(sb.toString());
                }
                if (strO == null) {
                    ds.i("Cannot read polymorphic value before its type token");
                    return null;
                }
                objS = h13VarC.s(e(), iK, p7b.N(this, h13VarC, strO), null);
            }
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        obj.getClass();
        id7 id7VarO = p7b.O(this, yp4Var, obj);
        i9e i9eVarE = e();
        i13 i13VarC = yp4Var.c(i9eVarE);
        i13VarC.w(e(), 0, id7VarO.e().a());
        i13VarC.o(e(), 1, id7VarO, obj);
        i13VarC.a(i9eVarE);
    }

    public id7 f(h13 h13Var, String str) {
        return ((vrd) gq3.b.getValue()).f(h13Var, str);
    }

    public id7 g(yp4 yp4Var, Object obj) {
        xt3 xt3Var = (xt3) obj;
        xt3Var.getClass();
        return ((vrd) gq3.b.getValue()).g(yp4Var, xt3Var);
    }

    public kg2 h() {
        return r1d.a(xt3.class);
    }
}
