package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class sc6 {
    public final tgd a;
    public final hi2 c = new hi2((byte) 3);
    public final ts0 b = new ts0(this, (byte) 11);
    public final ts0 d = new ts0(this, (byte) 12);

    public sc6(tgd tgdVar) {
        this.a = tgdVar;
    }

    public static Object i(sc6 sc6Var, de6 de6Var, wh9 wh9Var, String str, la3 la3Var) {
        return leg.M0(la3Var, new gc1((Object) sc6Var, (Enum) de6Var, wh9Var, str, (ja3) null, (byte) 3), sc6Var.a, true, false);
    }

    public final Object a(de6 de6Var, wh9 wh9Var, String str, int i, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new jc6(this, de6Var, wh9Var, str, i, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object c(de6 de6Var, wh9 wh9Var, List list, la3 la3Var) {
        StringBuilder sbH = q8k.h("\n        DELETE FROM hidden_items\n        WHERE section = ?\n        AND media_type = ?\n        AND backend_id IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("    ");
        Object objM0 = leg.M0(la3Var, new kc6(sbH.toString(), this, de6Var, wh9Var, list, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object d(String str, int i, g1f g1fVar) {
        Object objM0 = leg.M0(g1fVar, new c7(str, i, (ja3) null, (byte) 23), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object e(List list, ojg ojgVar) {
        StringBuilder sbH = q8k.h("\n        DELETE FROM hidden_items\n        WHERE section = ?\n        AND media_type = 'SEASON'\n        AND (backend_id || ':' || season_number) IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("    ");
        Object objM0 = leg.M0(ojgVar, new xh((Object) sbH.toString(), (Object) this, (Object) list, (ja3) null, (byte) 10), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object f(de6 de6Var, la3 la3Var) {
        vh9 vh9Var = wh9.Companion;
        return leg.M0(la3Var, new iw1(this, de6Var, null), this.a, true, false);
    }

    public final Object g(de6 de6Var, wh9 wh9Var, la3 la3Var) {
        return leg.M0(la3Var, new xh((Object) this, (Object) de6Var, (Object) wh9Var, (ja3) null, (byte) 11), this.a, true, false);
    }

    public final Object h(String str, v4j v4jVar) {
        return leg.M0(v4jVar, new mc6(this, str, null, (byte) 0), this.a, true, false);
    }

    public final Object j(de6 de6Var, wh9 wh9Var, List list, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new kc6(lra.q(")", q8k.h("UPDATE hidden_items SET remote_confirmed = 1 WHERE section = ? AND media_type = ? AND backend_id IN ("), list), this, de6Var, wh9Var, list, null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object k(la3 la3Var, de6 de6Var, List list) {
        Object objM0 = leg.M0(la3Var, new gc1((Object) lra.q(")", q8k.h("UPDATE hidden_items SET remote_confirmed = 1 WHERE section = ? AND media_type = 'SEASON' AND (backend_id || ':' || season_number) IN ("), list), (Object) this, (Object) de6Var, (Object) list, (ja3) null, (byte) 4), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object l(String str, int i, int i2, g1f g1fVar) {
        Object objM0 = leg.M0(g1fVar, new du4(i2, str, i, (ja3) null, (byte) 15), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final c83 m(de6 de6Var, wh9 wh9Var) {
        de6Var.getClass();
        oc6 oc6Var = new oc6(this, de6Var, wh9Var, null, (byte) 0);
        return jn4.D(this.a, new String[]{"hidden_items"}, oc6Var);
    }

    public final c83 n(de6 de6Var, wh9 wh9Var, String str, int i) {
        str.getClass();
        jc6 jc6Var = new jc6(this, de6Var, wh9Var, str, i, null, (byte) 1);
        return jn4.D(this.a, new String[]{"hidden_items"}, jc6Var);
    }

    public final Object o(tc6 tc6Var, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new xg3((byte) 22, null, this, tc6Var), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object p(List list, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new xg3((byte) 23, null, this, list), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
