package defpackage;

import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ur7 {
    public final Map a;

    public ur7(Map map) {
        map.getClass();
        this.a = map;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(wv0 wv0Var, la3 la3Var) {
        tr7 tr7Var;
        CinopsysDatabase cinopsysDatabase;
        CinopsysDatabase cinopsysDatabase2;
        List list;
        Object objM0;
        if (la3Var instanceof tr7) {
            tr7Var = (tr7) la3Var;
            int i = tr7Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                tr7Var.z = i - Integer.MIN_VALUE;
            } else {
                tr7Var = new tr7(this, la3Var);
            }
        } else {
            tr7Var = new tr7(this, la3Var);
        }
        Object objM1 = tr7Var.x;
        int i2 = tr7Var.z;
        woi woiVar = woi.a;
        byte b = 2;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM1);
            cinopsysDatabase = (CinopsysDatabase) jk8.R(wv0Var, this.a);
            jk3 jk3VarO = cinopsysDatabase.o();
            tr7Var.v = cinopsysDatabase;
            tr7Var.z = 1;
            qk3 qk3Var = (qk3) jk3VarO;
            objM1 = leg.M0(tr7Var, new p6(qk3Var, ja3Var, (byte) 16), qk3Var.a, true, false);
            if (objM1 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            cinopsysDatabase = tr7Var.v;
            d26.N(objM1);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(objM1);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = tr7Var.w;
            cinopsysDatabase2 = tr7Var.v;
            d26.N(objM1);
        }
        jk3 jk3VarO2 = cinopsysDatabase2.o();
        tr7Var.v = null;
        tr7Var.w = null;
        tr7Var.z = 3;
        qk3 qk3Var2 = (qk3) jk3VarO2;
        objM0 = leg.M0(tr7Var, new xg3(b, ja3Var, qk3Var2, list), qk3Var2.a, false, true);
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        if (objM0 != jc3Var) {
            return jc3Var;
        }
        return woiVar;
        cinopsysDatabase2 = cinopsysDatabase;
        list = (List) objM1;
        tr7Var.v = cinopsysDatabase2;
        tr7Var.w = list;
        tr7Var.z = 2;
        if (cinopsysDatabase2.a(tr7Var) != jc3Var) {
            jk3 jk3VarO3 = cinopsysDatabase2.o();
            tr7Var.v = null;
            tr7Var.w = null;
            tr7Var.z = 3;
            qk3 qk3Var3 = (qk3) jk3VarO3;
            objM0 = leg.M0(tr7Var, new xg3(b, ja3Var, qk3Var3, list), qk3Var3.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                return woiVar;
            }
        }
        return jc3Var;
    }
}
