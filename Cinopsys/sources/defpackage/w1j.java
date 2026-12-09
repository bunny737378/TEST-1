package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w1j {
    public final tgd a;
    public final hi2 c = new hi2((byte) 3);
    public final lud b = new lud(this, (byte) 14);

    public w1j(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final c83 A(int i) {
        a7 a7Var = new a7(i, null, (byte) 29);
        return jn4.D(this.a, new String[]{"shows", "watch_history", "hidden_items"}, a7Var);
    }

    public final Object B(nug nugVar) {
        return leg.M0(nugVar, new mtg(2, null, (byte) 6), this.a, false, true);
    }

    public final Object C(String str, la3 la3Var) {
        return leg.M0(la3Var, new bu4(str, null, (byte) 13), this.a, false, true);
    }

    public final Object D(int i, la3 la3Var, String str) {
        return leg.M0(la3Var, new hu4(i, null, str), this.a, false, true);
    }

    public final Object E(long j, la3 la3Var, String str) {
        Object objM0 = leg.M0(la3Var, new u41(str, j, (ja3) null, (byte) 6), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object a(la3 la3Var) {
        return leg.M0(la3Var, new mtg(2, null, (byte) 1), this.a, false, true);
    }

    public final Object b(String str, la3 la3Var) {
        return leg.M0(la3Var, new sse(str, null, (byte) 24), this.a, true, false);
    }

    public final Object c(String str, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new sse(str, null, (byte) 28), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object d(String str, la3 la3Var) {
        return leg.M0(la3Var, new bu4(str, null, (byte) 10), this.a, false, true);
    }

    public final Object e(String str, ojg ojgVar) {
        return leg.M0(ojgVar, new bu4(str, null, (byte) 11), this.a, false, true);
    }

    public final Object f(List list, la3 la3Var) {
        return leg.M0(la3Var, new pc6(lra.q(")", q8k.h("DELETE FROM watch_history WHERE backend_history_id IN ("), list), list, null, (byte) 2), this.a, false, true);
    }

    public final Object g(int i, int i2, la3 la3Var, String str) {
        return leg.M0(la3Var, new ju4(str, i, i2, null, (byte) 1), this.a, false, true);
    }

    public final Object h(List list, la3 la3Var) {
        return leg.M0(la3Var, new pc6(lra.q(") AND provenance IN ('SYNCED','UNKNOWN')", q8k.h("DELETE FROM watch_history WHERE media_type = 'movie' AND media_backend_id IN ("), list), list, null, (byte) 3), this.a, false, true);
    }

    public final Object i(la3 la3Var) {
        return leg.M0(la3Var, new mtg(2, null, (byte) 3), this.a, false, true);
    }

    public final Object j(List list, la3 la3Var) {
        return leg.M0(la3Var, new hrg(lra.q(")", q8k.h("SELECT * FROM watch_history WHERE backend_history_id IN ("), list), list, this, null, (byte) 3), this.a, true, false);
    }

    public final Object k(String str, la3 la3Var) {
        return leg.M0(la3Var, new o1j(str, null, (byte) 0), this.a, true, false);
    }

    public final Object l(List list, la3 la3Var) {
        return leg.M0(la3Var, new mud(lra.q(")", q8k.h("SELECT backend_history_id FROM watch_history WHERE backend_history_id IN ("), list), list, null, (byte) 24), this.a, true, false);
    }

    public final Object m(o2j o2jVar) {
        return leg.M0(o2jVar, new tse(2, null, (byte) 29), this.a, true, false);
    }

    public final Object n(String str, la3 la3Var) {
        return leg.M0(la3Var, new o1j(str, null, (byte) 2), this.a, true, false);
    }

    public final Object o(List list, la3 la3Var) {
        return leg.M0(la3Var, new mud(lra.q(") AND provenance = 'SYNCED'", q8k.h("SELECT DISTINCT media_backend_id FROM watch_history WHERE media_type = 'movie' AND media_backend_id IN ("), list), list, null, (byte) 26), this.a, true, false);
    }

    public final Object p(List list, la3 la3Var) {
        return leg.M0(la3Var, new mud(lra.q(") AND provenance IN ('LOCAL','UNBOUND','RESTORED')", q8k.h("SELECT DISTINCT media_backend_id FROM watch_history WHERE media_type = 'movie' AND media_backend_id IN ("), list), list, null, (byte) 27), this.a, true, false);
    }

    public final Object q(q2j q2jVar) {
        return leg.M0(q2jVar, new r1j(2, null, (byte) 0), this.a, true, false);
    }

    public final Object r(q2j q2jVar) {
        return leg.M0(q2jVar, new r1j(2, null, (byte) 1), this.a, true, false);
    }

    public final Object s(String str, long j, long j2, q2j q2jVar) {
        return leg.M0(q2jVar, new t1j(str, j, j2, null, (byte) 0), this.a, true, false);
    }

    public final Object t(List list, la3 la3Var) {
        return leg.M0(la3Var, new mud(lra.q(") AND provenance = 'SYNCED'", q8k.h("SELECT DISTINCT show_backend_id FROM watch_history WHERE media_type = 'episode' AND show_backend_id IN ("), list), list, null, (byte) 28), this.a, true, false);
    }

    public final Object u(q2j q2jVar) {
        byte b = 2;
        return leg.M0(q2jVar, new r1j(b, null, b), this.a, true, false);
    }

    public final Object v(q2j q2jVar) {
        return leg.M0(q2jVar, new r1j(2, null, (byte) 3), this.a, true, false);
    }

    public final Object w(nug nugVar) {
        return leg.M0(nugVar, new mqi(null, (byte) 12), this.a, true, false);
    }

    public final Object x(String str, long j, long j2, q2j q2jVar) {
        return leg.M0(q2jVar, new t1j(str, j, j2, null, (byte) 1), this.a, true, false);
    }

    public final Object y(nug nugVar) {
        return leg.M0(nugVar, new mtg(2, null, (byte) 5), this.a, false, true);
    }

    public final Object z(List list, ja3 ja3Var) {
        return leg.M0(ja3Var, new oy0((byte) 27, (ja3) null, (Object) this, (Object) list), this.a, false, true);
    }
}
