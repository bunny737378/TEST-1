package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class fpe {
    public static final zk4 a = new zk4(new w9e((byte) 5), (byte) 1);
    public static final z3g b = new z3g(8.0f, 8.0f, 8.0f, 8.0f);

    public static final kpe a(String str, fje fjeVar, uu5 uu5Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            fjeVar = b;
        }
        Object[] objArr = new Object[0];
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = new w9e((byte) 6);
            uu5Var.t0(objT);
        }
        String str2 = (String) bf3.W(objArr, (et5) objT, uu5Var, 48);
        int i3 = (i & 14) ^ 6;
        boolean zG = uu5Var.g(str2) | ((i3 > 4 && uu5Var.g(str)) || (i & 6) == 4);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == obj) {
            objT2 = gzf.a(new f6a((Object) str, (Object) str2, (byte) 10));
            uu5Var.t0(objT2);
        }
        sr9 sr9VarB = b(pr9.q, ((Boolean) ((d5g) objT2).getValue()).booleanValue() ? str : null, fjeVar, uu5Var);
        boolean zG2 = uu5Var.g(str2) | ((i3 > 4 && uu5Var.g(str)) || (i & 6) == 4) | uu5Var.g(sr9VarB);
        Object objT3 = uu5Var.T();
        if (zG2 || objT3 == obj) {
            objT3 = new kpe(sr9VarB, str, str2);
            uu5Var.t0(objT3);
        }
        return (kpe) objT3;
    }

    public static final sr9 b(sr9 sr9Var, String str, fje fjeVar, uu5 uu5Var) {
        eqe eqeVar;
        sr9Var.getClass();
        uu5Var.i0(-2027018609);
        if (str == null || (eqeVar = (eqe) uu5Var.k(a)) == null) {
            uu5Var.r(false);
            return sr9Var;
        }
        m00 m00Var = (m00) uu5Var.k(rb8.a);
        String strConcat = "poster-".concat(str);
        uu5Var.i0(800730162);
        uu5Var.i0(-148945892);
        boolean zG = uu5Var.g(strConcat);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new bqe(strConcat);
            uu5Var.t0(objT);
        }
        bqe bqeVar = (bqe) objT;
        bqeVar.c();
        uu5Var.r(false);
        uu5Var.r(false);
        znd zndVarP = bgd.P();
        dqe dqeVar = new dqe(fjeVar);
        wr4 wr4VarB = xpe.b();
        h15 h15VarC = xpe.c();
        c00 c00VarA = xpe.a();
        aqe.a.getClass();
        sr9 sr9VarO = v7h.O(v7h.O(sr9Var, new tx1(bqeVar, m00Var.a.a(), new rne((byte) 3), eqeVar, false, dqeVar, c00VarA, (byte) 5)), new tg0((Object) m00Var, (Object) wr4VarB, (Object) h15VarC, (Object) bqeVar, (Object) zndVarP, (byte) 17));
        uu5Var.r(false);
        return sr9VarO;
    }
}
