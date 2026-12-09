package defpackage;

import androidx.glance.session.SessionWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class cbe implements wae {
    public final Class a;
    public final lnd b;
    public final j7k c;
    public final v4a d;
    public final bbe e;

    public cbe() {
        lnd lndVar = new lnd((byte) 4);
        this.a = SessionWorker.class;
        this.b = lndVar;
        this.c = mck.a;
        this.d = new v4a();
        this.e = new bbe(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object a(cbe cbeVar, ut5 ut5Var, la3 la3Var) {
        xae xaeVar;
        v4a v4aVar;
        ut5 ut5Var2;
        t4a t4aVar;
        if (la3Var instanceof xae) {
            xaeVar = (xae) la3Var;
            int i = xaeVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                xaeVar.A = i - Integer.MIN_VALUE;
            } else {
                xaeVar = new xae(cbeVar, la3Var);
            }
        } else {
            xaeVar = new xae(cbeVar, la3Var);
        }
        Object obj = xaeVar.y;
        int i2 = xaeVar.A;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                v4aVar = cbeVar.d;
                xaeVar.v = cbeVar;
                xaeVar.w = (ojg) ut5Var;
                xaeVar.x = v4aVar;
                xaeVar.A = 1;
                ut5Var2 = ut5Var;
                if (v4aVar.c(xaeVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                t4aVar = (t4a) xaeVar.v;
                try {
                    d26.N(obj);
                    t4aVar.g(null);
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    t4aVar.g(null);
                    throw th;
                }
            }
            v4a v4aVar2 = xaeVar.x;
            ut5 ut5Var3 = (ut5) xaeVar.w;
            cbe cbeVar2 = (cbe) xaeVar.v;
            d26.N(obj);
            v4aVar = v4aVar2;
            cbeVar = cbeVar2;
            ut5Var2 = ut5Var3;
            Object obj3 = cbeVar.e;
            xaeVar.v = v4aVar;
            xaeVar.w = null;
            xaeVar.x = null;
            xaeVar.A = 2;
            Object objP = ut5Var2.p(obj3, xaeVar);
            if (objP != obj2) {
                v4a v4aVar3 = v4aVar;
                obj = objP;
                t4aVar = v4aVar3;
                t4aVar.g(null);
                return obj;
            }
            return obj2;
        } catch (Throwable th2) {
            th = th2;
            t4aVar = v4aVar;
            t4aVar.g(null);
            throw th;
        }
    }
}
