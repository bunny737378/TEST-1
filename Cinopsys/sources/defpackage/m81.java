package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class m81 {
    public final w7 a;
    public final t8 b;
    public final ce5 c;
    public final ef8 d = new ef8("BadgeDetailModel");

    public m81(w7 w7Var, t8 t8Var, ce5 ce5Var) {
        this.a = w7Var;
        this.b = t8Var;
        this.c = ce5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        l81 l81Var;
        if (la3Var instanceof l81) {
            l81Var = (l81) la3Var;
            int i = l81Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                l81Var.x = i - Integer.MIN_VALUE;
            } else {
                l81Var = new l81(this, la3Var);
            }
        } else {
            l81Var = new l81(this, la3Var);
        }
        Object objT = l81Var.v;
        int i2 = l81Var.x;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(objT);
                t8 t8Var = this.b;
                l81Var.x = 1;
                objT = i53.T(t8Var.g, new k6((Object) t8Var, ja3Var, (byte) 2), l81Var);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objT);
            }
            return sk0.a((List) objT);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.d.a, null, bjb.p("Could not read the Atlas countries: ", e2.getMessage()), false);
            return null;
        }
    }
}
