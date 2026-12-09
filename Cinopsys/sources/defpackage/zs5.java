package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zs5 extends pzi {
    public final wv0 b;
    public final Map c;
    public final n5g d;
    public final oyc e;
    public final n5g f;
    public final v4a g;
    public sl5 h;
    public boolean i;
    public List j;

    public zs5(wv0 wv0Var, Map map) {
        this.b = wv0Var;
        this.c = map;
        n5g n5gVarA = o5g.a(new xs5());
        this.d = n5gVarA;
        this.e = rn3.s(n5gVarA);
        this.f = o5g.a(wv0Var);
        this.g = new v4a();
        this.j = mp4.q;
        g();
    }

    public final mx6 e() {
        ArrayList arrayList = new ArrayList();
        for (eg egVar : this.j) {
            n85 n85Var = (n85) ql2.T0(arrayList);
            if (n85Var != null && e77.i(n85Var.c().c().a(), egVar.c().a())) {
                gg ggVarB = n85Var.c().b();
                gg ggVar = gg.u;
                if (ggVarB == ggVar && egVar.b() == ggVar && e77.i(n85Var.c().a(), egVar.a())) {
                    arrayList.set(arrayList.size() - 1, n85.a(n85Var, n85Var.b() + 1));
                }
            }
            arrayList.add(new n85(egVar, 0));
        }
        return ayc.h0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(boolean z, la3 la3Var) {
        ys5 ys5Var;
        sl5 sl5Var;
        Object value;
        Object value2;
        mx6 mx6VarE;
        boolean z2;
        boolean zF;
        boolean z3;
        if (la3Var instanceof ys5) {
            ys5Var = (ys5) la3Var;
            int i = ys5Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ys5Var.z = i - Integer.MIN_VALUE;
            } else {
                ys5Var = new ys5(this, la3Var);
            }
        } else {
            ys5Var = new ys5(this, la3Var);
        }
        Object obj = ys5Var.x;
        int i2 = ys5Var.z;
        n5g n5gVar = this.d;
        if (i2 == 0) {
            d26.N(obj);
            sl5 sl5Var2 = this.h;
            if (sl5Var2 == null) {
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, xs5.b((xs5) value, null, false, false, false, this.i && this.j.isEmpty(), 1)));
            } else {
                ys5Var.w = sl5Var2;
                ys5Var.v = z;
                ys5Var.z = 1;
                Serializable serializableE = sl5Var2.e(30, ys5Var);
                jc3 jc3Var = jc3.q;
                if (serializableE == jc3Var) {
                    return jc3Var;
                }
                sl5Var = sl5Var2;
                obj = serializableE;
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = ys5Var.v;
        sl5Var = ys5Var.w;
        d26.N(obj);
        this.j = dr4.P(this.j, (List) obj);
        do {
            value2 = n5gVar.getValue();
            xs5 xs5Var = (xs5) value2;
            mx6VarE = e();
            z2 = sl5Var.h() || sl5Var.f();
            zF = sl5Var.f();
            z3 = z && this.j.isEmpty() && (sl5Var.f() || sl5Var.d());
            xs5Var.getClass();
        } while (!n5gVar.i(value2, xs5.a(mx6VarE, false, false, false, z2, zF, z3)));
        return woi.a;
    }

    public final void g() {
        i53.A(e9e.r(this), null, null, new lg0((pzi) this, (ja3) null, (byte) 4), 3);
    }
}
