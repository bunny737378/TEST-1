package defpackage;

import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class nph {
    public static final ef8 d = new ef8("TokenUpkeep");
    public final rpf a;
    public final h79 b;
    public final b3k c;

    public nph(rpf rpfVar, h79 h79Var, b3k b3kVar) {
        rpfVar.getClass();
        h79Var.getClass();
        b3kVar.getClass();
        this.a = rpfVar;
        this.b = h79Var;
        this.c = b3kVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0069 -> B:17:0x004d). Please report as a decompilation issue!!! */
    public final Object a(la3 la3Var) {
        mph mphVar;
        Iterator it;
        if (la3Var instanceof mph) {
            mphVar = (mph) la3Var;
            int i = mphVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                mphVar.z = i - Integer.MIN_VALUE;
            } else {
                mphVar = new mph(this, la3Var);
            }
        } else {
            mphVar = new mph(this, la3Var);
        }
        Object obj = mphVar.x;
        int i2 = mphVar.z;
        if (i2 == 0) {
            d26.N(obj);
            it = bn1.O(this.a, this.b, this.c).iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            a25 a25Var = mphVar.w;
            it = mphVar.v;
            try {
                d26.N(obj);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                leg.X0(d.a, e2, bjb.p("Token upkeep failed for ", r1d.a(a25Var.getClass()).d()), true);
            }
        }
        while (it.hasNext()) {
            a25 a25Var2 = (a25) it.next();
            mphVar.v = it;
            mphVar.w = a25Var2;
            mphVar.z = 1;
            Object objJ = a25Var2.j(mphVar);
            jc3 jc3Var = jc3.q;
            if (objJ == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }
}
