package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class avj {
    public static final ai2 a = d26.o(uuj.z, new wwi(2), "WetrakrHeaders");
    public static final ai2 b = d26.o(tuj.z, new wwi(3), "WetrakrAuth");
    public static final ai2 c = d26.o(xuj.z, new wwi(4), "WetrakrRetry");
    public static final ai2 d = d26.o(vuj.z, new wwi(5), "WetrakrRateLimit");

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable a(ln6 ln6Var, la3 la3Var) {
        zuj zujVar;
        Serializable acdVar;
        int i;
        if (la3Var instanceof zuj) {
            zujVar = (zuj) la3Var;
            int i2 = zujVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zujVar.x = i2 - Integer.MIN_VALUE;
            } else {
                zujVar = new zuj(la3Var);
            }
        } else {
            zujVar = new zuj(la3Var);
        }
        Object obj = zujVar.w;
        int i3 = zujVar.x;
        try {
            if (i3 == 0) {
                d26.N(obj);
                int i4 = ln6Var.d().e().q;
                up6 up6VarD = ln6Var.d();
                zujVar.v = i4;
                zujVar.x = 1;
                Serializable serializableQ = leg.Q(up6VarD, zujVar);
                jc3 jc3Var = jc3.q;
                if (serializableQ == jc3Var) {
                    return jc3Var;
                }
                obj = serializableQ;
                i = i4;
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = zujVar.v;
                d26.N(obj);
            }
            uij uijVarA = wij.a(i, edg.t0((byte[]) obj));
            acdVar = Boolean.valueOf((uijVarA instanceof qij) && ((qij) uijVarA).c());
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (dcd.a(acdVar) != null) {
            yb3 yb3Var = zujVar.t;
            yb3Var.getClass();
            ick.O(yb3Var);
        }
        return acdVar instanceof acd ? Boolean.FALSE : acdVar;
    }
}
