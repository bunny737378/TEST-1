package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class lg1 {
    public static final al0 a;
    public static final ai2 b;

    static {
        eki ekiVarC;
        kg2 kg2VarA = r1d.a(Boolean.class);
        try {
            ekiVarC = r1d.c(Boolean.TYPE);
        } catch (Throwable unused) {
            ekiVarC = null;
        }
        a = new al0("BearerRefreshReplayed", new aki(kg2VarA, false, ekiVarC));
        b = new ai2(ig1.z, new n3((byte) 19), "BearerRefresh");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ln6 ln6Var, la3 la3Var) throws Throwable {
        kg1 kg1Var;
        Object acdVar;
        if (la3Var instanceof kg1) {
            kg1Var = (kg1) la3Var;
            int i = kg1Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                kg1Var.w = i - Integer.MIN_VALUE;
            } else {
                kg1Var = new kg1(la3Var);
            }
        } else {
            kg1Var = new kg1(la3Var);
        }
        Object objR = kg1Var.v;
        int i2 = kg1Var.w;
        woi woiVar = woi.a;
        try {
            if (i2 == 0) {
                d26.N(objR);
                up6 up6VarD = ln6Var.d();
                kg1Var.w = 1;
                objR = leg.R(up6VarD, kg1Var);
                jc3 jc3Var = jc3.q;
                if (objR == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objR);
            }
            d26.k((zs1) objR);
            acdVar = woiVar;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Throwable thA = dcd.a(acdVar);
        if (thA == null || !(thA instanceof CancellationException)) {
            return woiVar;
        }
        throw thA;
    }
}
