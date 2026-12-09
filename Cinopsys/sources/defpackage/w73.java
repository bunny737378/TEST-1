package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public interface w73 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static Object E(w73 w73Var, String str, int i, Integer num, la3 la3Var) {
        v73 v73Var;
        if (la3Var instanceof v73) {
            v73Var = (v73) la3Var;
            int i2 = v73Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                v73Var.x = i2 - Integer.MIN_VALUE;
            } else {
                v73Var = new v73(w73Var, la3Var);
            }
        } else {
            v73Var = new v73(w73Var, la3Var);
        }
        Object objR = v73Var.v;
        int i3 = v73Var.x;
        if (i3 == 0) {
            d26.N(objR);
            v73Var.x = 1;
            objR = w73Var.r(i, v73Var, num, str);
            Object obj = jc3.q;
            if (objR == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objR);
        }
        return ((sud) objR).a();
    }

    static /* synthetic */ Object j(w73 w73Var, String str, boolean z, la3 la3Var, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        return w73Var.a(la3Var, str, z);
    }

    Object A(la3 la3Var, wh9 wh9Var, Integer num, String str);

    default Object B(gc5 gc5Var, la3 la3Var) {
        return new rad(gc5Var.b(), false);
    }

    Object C(String str, wh9 wh9Var, boolean z, la3 la3Var);

    Object D(na4 na4Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var);

    Object F(int i, la3 la3Var);

    Object G(String str, Integer num, ja3 ja3Var);

    Serializable H(String str, x73 x73Var, la3 la3Var);

    Object I(String str, ja3 ja3Var);

    Object J(String str, wh9 wh9Var, ja3 ja3Var);

    default Object K(x73 x73Var, ja3 ja3Var) {
        return mp4.q;
    }

    Object L(zs6 zs6Var, String str, boolean z, la3 la3Var);

    Object M(cte cteVar, la3 la3Var);

    Object N(nv9 nv9Var, g0a g0aVar);

    Object O(cte cteVar, la3 la3Var);

    default Object P(String str, wh9 wh9Var, boolean z, ja3 ja3Var) {
        return null;
    }

    Object a(la3 la3Var, String str, boolean z);

    Object b(zs6 zs6Var, String str, x73 x73Var, la3 la3Var);

    default Object c(String str, la3 la3Var) {
        return bv3.q(la3Var, new c0((byte) 28, null, this, str));
    }

    default Object d(ma4 ma4Var, la4 la4Var, int i, boolean z, ja3 ja3Var) {
        return new o73(mp4.q, null);
    }

    Object e(String str, wh9 wh9Var, boolean z, la3 la3Var);

    Object f(x73 x73Var, ja3 ja3Var);

    default Object g(String str, wh9 wh9Var, ja3 ja3Var) {
        return null;
    }

    Object h(cte cteVar, pye pyeVar);

    default Object i(String str, ja3 ja3Var) {
        return mp4.q;
    }

    boolean k(ty1 ty1Var);

    default Object l(String str, ja3 ja3Var) {
        return mp4.q;
    }

    Object m(zb4 zb4Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var);

    default Object n(x73 x73Var, ja3 ja3Var) {
        return mp4.q;
    }

    Object o(String str, wh9 wh9Var, ja3 ja3Var);

    Object p(la3 la3Var, String str, boolean z);

    wv0 q();

    Object r(int i, la3 la3Var, Integer num, String str);

    Object s(la3 la3Var, wh9 wh9Var, String str);

    default Object t(String str, int i, zw4 zw4Var) {
        return null;
    }

    default Object u(e84 e84Var, int i, ga4 ga4Var, boolean z, ja3 ja3Var) {
        return new o73(mp4.q, null);
    }

    default boolean v() {
        return true;
    }

    default Object w(int i, la3 la3Var, Integer num, String str) {
        return E(this, str, i, num, la3Var);
    }

    default Object x(String str, int i, int i2, dzd dzdVar) {
        return null;
    }

    Object y(String str, la3 la3Var);

    default boolean z() {
        return true;
    }
}
