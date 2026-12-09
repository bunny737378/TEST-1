package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ok2 {
    public final tgd a;
    public final hi2 c = new hi2((byte) 3);
    public final ts0 b = new ts0(this, (byte) 1);
    public final pe8 d = new pe8(new ts0(this, (byte) 2), new jk2(this, 0));

    public ok2(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final Object a(List list, wh9 wh9Var, ojg ojgVar) {
        StringBuilder sbH = q8k.h("DELETE FROM collected_items WHERE backend_id IN (");
        int size = list.size();
        qgl.h(size, sbH);
        sbH.append(") AND item_media_type = ");
        sbH.append("?");
        Object objM0 = leg.M0(ojgVar, new lk2(sbH.toString(), list, size, this, wh9Var, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object b(wh9 wh9Var, ojg ojgVar) {
        return leg.M0(ojgVar, new iw1((byte) 1, (ja3) null, (Object) this, (Object) wh9Var), this.a, true, false);
    }

    public final Object c(List list, wh9 wh9Var, la3 la3Var) {
        StringBuilder sbH = q8k.h("UPDATE collected_items SET remote_confirmed = 1 WHERE backend_id IN (");
        int size = list.size();
        qgl.h(size, sbH);
        sbH.append(") AND item_media_type = ");
        sbH.append("?");
        Object objM0 = leg.M0(la3Var, new lk2(sbH.toString(), list, size, this, wh9Var, null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final c83 d(wh9 wh9Var, String str) {
        str.getClass();
        kk2 kk2Var = new kk2(str, this, wh9Var, null, (byte) 1);
        return jn4.D(this.a, new String[]{"collected_items"}, kk2Var);
    }

    public final Object e(List list, m6i m6iVar) {
        StringBuilder sbH = q8k.h("\n        UPDATE collected_items SET remote_confirmed = 0\n        WHERE backend_id IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        AND item_media_type = 'MOVIE'");
        Object objM0 = leg.M0(m6iVar, new nw1(cg5.r(sbH, "\n", "        AND NOT EXISTS (SELECT 1 FROM movies m WHERE m.backend_id = collected_items.backend_id)", "\n", "    "), list, null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object f(List list, r6i r6iVar) {
        StringBuilder sbH = q8k.h("\n        UPDATE collected_items SET remote_confirmed = 0\n        WHERE backend_id IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("        AND item_media_type = 'SHOW'");
        Object objM0 = leg.M0(r6iVar, new nw1(cg5.r(sbH, "\n", "        AND NOT EXISTS (SELECT 1 FROM shows s WHERE s.backend_id = collected_items.backend_id)", "\n", "    "), list, null, (byte) 2), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object g(ArrayList arrayList, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new nk2(this, arrayList, null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
