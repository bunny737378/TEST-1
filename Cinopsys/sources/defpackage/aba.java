package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class aba {
    public static final qpb c = new qpb("new_features_seen");
    public final eo3 a;
    public final yj b;

    public aba(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new yj(eo3Var.b(), (byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Set set, la3 la3Var) {
        xaa xaaVar;
        if (la3Var instanceof xaa) {
            xaaVar = (xaa) la3Var;
            int i = xaaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xaaVar.x = i - Integer.MIN_VALUE;
            } else {
                xaaVar = new xaa(this, la3Var);
            }
        } else {
            xaaVar = new xaa(this, la3Var);
        }
        Object obj = xaaVar.v;
        int i2 = xaaVar.x;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        byte b = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        if (!set.isEmpty()) {
            ox5 ox5Var = new ox5(set, ja3Var, b);
            xaaVar.x = 1;
            Object objE = jn4.E(this.a, ox5Var, xaaVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }
}
