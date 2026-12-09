package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ugg implements txc, anb {
    public final ogg a;

    public ugg(ogg oggVar) {
        this.a = oggVar;
    }

    @Override // defpackage.anb
    public final Object a(String str, gt5 gt5Var, la3 la3Var) {
        chg chgVarF0 = this.a.f0(str);
        try {
            Object objJ = gt5Var.j(chgVarF0);
            bv3.l(chgVarF0, null);
            return objJ;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(chgVarF0, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.txc
    public final bjd b() {
        return this.a;
    }

    public final Object c(ojg ojgVar) {
        return Boolean.valueOf(this.a.q.P());
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(rfi rfiVar, ut5 ut5Var, la3 la3Var) throws Throwable {
        tgg tggVar;
        ugg uggVar;
        rr5 rr5Var;
        if (la3Var instanceof tgg) {
            tggVar = (tgg) la3Var;
            int i = tggVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                tggVar.z = i - Integer.MIN_VALUE;
            } else {
                tggVar = new tgg(this, la3Var);
            }
        } else {
            tggVar = new tgg(this, la3Var);
        }
        Object obj = tggVar.x;
        int i2 = tggVar.z;
        if (i2 == 0) {
            d26.N(obj);
            rr5 rr5Var2 = this.a.q;
            rr5Var2.P();
            int iOrdinal = rfiVar.ordinal();
            if (iOrdinal == 0) {
                rr5Var2.i();
            } else if (iOrdinal == 1) {
                rr5Var2.g();
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                rr5Var2.c();
            }
            try {
                Object sggVar = new sgg(this);
                tggVar.v = this;
                tggVar.w = rr5Var2;
                tggVar.z = 1;
                Object objP = ut5Var.p(sggVar, tggVar);
                Object obj2 = jc3.q;
                if (objP == obj2) {
                    return obj2;
                }
                uggVar = this;
                rr5Var = rr5Var2;
                obj = objP;
            } catch (Throwable th) {
                th = th;
                uggVar = this;
                rr5Var = rr5Var2;
                rr5Var.m();
                if (!rr5Var.P()) {
                    uggVar.getClass();
                }
                throw th;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr5Var = tggVar.w;
            uggVar = tggVar.v;
            try {
                d26.N(obj);
            } catch (Throwable th2) {
                th = th2;
                rr5Var.m();
                if (!rr5Var.P()) {
                    uggVar.getClass();
                }
                throw th;
            }
        }
        rr5Var.w();
        rr5Var.m();
        if (!rr5Var.P()) {
            uggVar.getClass();
        }
        return obj;
    }

    public final Object e(rfi rfiVar, ut5 ut5Var, ojg ojgVar) {
        return d(rfiVar, ut5Var, ojgVar);
    }
}
