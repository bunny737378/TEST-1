package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ml5 extends pzi {
    public final wv0 b;
    public final Map c;
    public final n5g d;
    public final oyc e;

    public ml5(wv0 wv0Var, Map map) {
        this.b = wv0Var;
        this.c = map;
        n5g n5gVarA = o5g.a(new jl5());
        this.d = n5gVarA;
        this.e = rn3.s(n5gVarA);
        e();
    }

    public static Object g(dcd dcdVar) {
        return dcdVar != null ? dcdVar.q : new acd(new UnsupportedOperationException("No social graph"));
    }

    public final void e() {
        i53.A(e9e.r(this), null, null, new l6(this, null, (byte) 15), 3);
    }

    public final void f(al5 al5Var) {
        n5g n5gVar;
        Object value;
        if (al5Var.equals(xk5.a)) {
            e();
            return;
        }
        if (al5Var instanceof zk5) {
            il5 il5VarA = ((zk5) al5Var).a();
            do {
                n5gVar = this.d;
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, jl5.a((jl5) value, false, null, null, null, il5VarA, null, 47)));
            return;
        }
        ja3 ja3Var = null;
        if (al5Var instanceof uk5) {
            i53.A(e9e.r(this), null, null, new ll5(this, ((uk5) al5Var).a(), ja3Var, (byte) 0), 3);
            return;
        }
        if (al5Var instanceof wk5) {
            i53.A(e9e.r(this), null, null, new ll5(this, ((wk5) al5Var).a(), ja3Var, (byte) 1), 3);
            return;
        }
        if (!(al5Var instanceof vk5)) {
            if (al5Var.equals(yk5.a)) {
                e();
                return;
            } else {
                qp3.c();
                return;
            }
        }
        vk5 vk5Var = (vk5) al5Var;
        byte b = 1;
        i53.A(e9e.r(this), null, null, new av2(b, vk5Var.a(), (ja3) null, this, vk5Var.b()), 3);
    }
}
