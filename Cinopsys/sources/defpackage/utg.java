package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class utg {
    public final tgd a;
    public final hi2 c = new hi2((byte) 3);
    public final lud b = new lud(this, (byte) 8);

    public utg(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final Object a(List list, la3 la3Var) {
        return leg.M0(la3Var, new pc6(lra.q(")", q8k.h("UPDATE sync_queue SET last_error = NULL WHERE last_error IN ("), list), list, null, (byte) 1), this.a, false, true);
    }

    public final Object b(rmg rmgVar, wh9 wh9Var, String str, la3 la3Var) {
        return leg.M0(la3Var, new gc1((Object) this, (Enum) rmgVar, wh9Var, str, (ja3) null, (byte) 9), this.a, true, false);
    }

    public final Object c(String str, ja3 ja3Var) {
        return leg.M0(ja3Var, new sse(str, null, (byte) 16), this.a, true, false);
    }

    public final Object d(long j, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new w41(j, null, (byte) 17), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object e(List list, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new mud(lra.q(")", q8k.h("DELETE FROM sync_queue WHERE id IN ("), list), list, null, (byte) 19), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object f(la3 la3Var, rmg rmgVar, String str) {
        return leg.M0(la3Var, new ltg(str, this, rmgVar, null, (byte) 1), this.a, false, true);
    }

    public final Object g(la3 la3Var) {
        return leg.M0(la3Var, new mtg(2, null, (byte) 0), this.a, false, true);
    }

    public final Object h(rmg rmgVar, String str, int i, int i2, la3 la3Var) {
        vh9 vh9Var = wh9.Companion;
        return leg.M0(la3Var, new su4(this, rmgVar, str, i, i2, (ja3) null), this.a, false, true);
    }

    public final Object i(la3 la3Var, rmg rmgVar, String str) {
        return leg.M0(la3Var, new ltg(this, rmgVar, str, null), this.a, false, true);
    }

    public final Object j(rmg rmgVar, wh9 wh9Var, String str, String str2, la3 la3Var) {
        return leg.M0(la3Var, new ptg(this, rmgVar, wh9Var, str, str2, null, (byte) 0), this.a, false, true);
    }

    public final Object k(rmg rmgVar, wh9 wh9Var, String str, ja3 ja3Var) {
        return leg.M0(ja3Var, new y53((byte) 10, (ja3) null, (Object) this, (Object) rmgVar, (Object) wh9Var, str), this.a, false, true);
    }

    public final Object l(rmg rmgVar, String str, int i, la3 la3Var) {
        vh9 vh9Var = wh9.Companion;
        return leg.M0(la3Var, new otg(this, rmgVar, str, i, null), this.a, false, true);
    }

    public final Object m(String str, ja3 ja3Var) {
        return leg.M0(ja3Var, new jtg(str, this, null, (byte) 1), this.a, true, false);
    }

    public final Object n(rmg rmgVar, ja3 ja3Var) {
        return leg.M0(ja3Var, new ryd((byte) 10, null, this, rmgVar), this.a, true, false);
    }

    public final Object o(rmg rmgVar, wh9 wh9Var, ja3 ja3Var) {
        return leg.M0(ja3Var, new oc6(this, rmgVar, wh9Var, null, (byte) 2), this.a, true, false);
    }

    public final Object p(String str, ja3 ja3Var) {
        return leg.M0(ja3Var, new jtg(str, this, null, (byte) 2), this.a, true, false);
    }

    public final Object q(rmg rmgVar, la3 la3Var) {
        vh9 vh9Var = wh9.Companion;
        return leg.M0(la3Var, new rtg(this, rmgVar, null, (byte) 0), this.a, true, false);
    }

    public final Object r(int i, la3 la3Var, List list) {
        StringBuilder sbH = q8k.h("\n        SELECT * FROM sync_queue\n        WHERE operation_type IN (");
        int size = list.size();
        qgl.h(size, sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        ORDER BY created_at ASC");
        tb2.A(sbH, "\n", "        LIMIT ", "?", "\n");
        sbH.append("    ");
        return leg.M0(la3Var, new stg(sbH.toString(), list, this, size, i, null), this.a, true, false);
    }

    public final Object s(String str, ja3 ja3Var) {
        return leg.M0(ja3Var, new jtg(str, this, null, (byte) 3), this.a, true, false);
    }

    public final Object t(rmg rmgVar, la3 la3Var) {
        vh9 vh9Var = wh9.Companion;
        return leg.M0(la3Var, new rtg(this, rmgVar, null, (byte) 1), this.a, true, false);
    }

    public final Object u(List list, List list2, la3 la3Var) {
        StringBuilder sbH = q8k.h("\n        SELECT * FROM sync_queue\n        WHERE operation_type IN (");
        int size = list.size();
        qgl.h(size, sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        AND (last_error IS NULL OR last_error NOT IN (");
        int size2 = list2.size();
        qgl.h(size2, sbH);
        sbH.append("))");
        sbH.append("\n");
        sbH.append("        ORDER BY created_at ASC, id ASC");
        tb2.A(sbH, "\n", "        LIMIT ", "?", "\n");
        sbH.append("    ");
        return leg.M0(la3Var, new wg3(sbH.toString(), list, this, size, list2, size2, (ja3) null), this.a, true, false);
    }

    public final Object v(long j, ja3 ja3Var, String str) {
        Object objM0 = leg.M0(ja3Var, new u41(str, j, (ja3) null, (byte) 5), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object w(ja3 ja3Var, String str, List list) {
        Object objM0 = leg.M0(ja3Var, new cu4(lra.q(")", q8k.h("UPDATE sync_queue SET retry_count = retry_count + 1, last_error = ? WHERE id IN ("), list), str, list, null, (byte) 5), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object x(ja3 ja3Var, String str, List list) {
        Object objM0 = leg.M0(ja3Var, new cu4(lra.q(")", q8k.h("UPDATE sync_queue SET last_error = ? WHERE id IN ("), list), str, list, null, (byte) 6), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
