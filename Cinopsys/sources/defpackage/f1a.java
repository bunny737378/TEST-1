package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f1a extends f78 {
    public static final f1a c = new f1a((byte) 3);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.f78
    public final Object z(l7k l7kVar, int i, ja3 ja3Var) {
        e1a e1aVar;
        if (ja3Var instanceof e1a) {
            e1aVar = (e1a) ja3Var;
            int i2 = e1aVar.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e1aVar.z = i2 - Integer.MIN_VALUE;
            } else {
                e1aVar = new e1a(this, (la3) ja3Var);
            }
        } else {
            e1aVar = new e1a(this, (la3) ja3Var);
        }
        Object objM0 = e1aVar.x;
        int i3 = e1aVar.z;
        byte b = 1;
        ja3 ja3Var2 = null;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objM0);
            String strA = ((nd3) l7kVar.g.a.y.getValue()).a();
            mv9 mv9Var = (mv9) l7kVar.g.j.b();
            e1aVar.v = l7kVar;
            e1aVar.w = i;
            e1aVar.z = 1;
            objM0 = leg.M0(e1aVar, new yu9(strA, mv9Var, ja3Var2, b), mv9Var.a, true, false);
            if (objM0 != jc3Var) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                d26.N(objM0);
                return objM0;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = e1aVar.w;
        l7kVar = e1aVar.v;
        d26.N(objM0);
        List listQ1 = ql2.q1((Iterable) objM0, 15);
        ht4 ht4Var = new ht4(l7kVar, ja3Var2, b);
        e1aVar.v = null;
        e1aVar.w = i;
        e1aVar.z = 2;
        ef8 ef8Var = xf2.a;
        Object objQ = bv3.q(e1aVar, new c0((byte) 21, ja3Var2, listQ1, ht4Var));
        return objQ == jc3Var ? jc3Var : objQ;
    }
}
