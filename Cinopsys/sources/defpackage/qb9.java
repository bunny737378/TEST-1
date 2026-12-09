package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qb9 {
    public final tgd a;
    public final hi2 c = new hi2((byte) 3);
    public final ts0 b = new ts0(this, (byte) 19);
    public final ts0 d = new ts0(this, (byte) 20);

    public qb9(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final Object a(la3 la3Var, wh9 wh9Var, String str) {
        return leg.M0(la3Var, new xh((Object) str, (Object) this, (Object) wh9Var, (ja3) null, (byte) 18), this.a, true, false);
    }

    public final Object b(List list, wh9 wh9Var, la3 la3Var) {
        StringBuilder sbH = q8k.h("SELECT * FROM media_cache WHERE backend_id IN (");
        int size = list.size();
        qgl.h(size, sbH);
        sbH.append(") AND media_type = ");
        sbH.append("?");
        return leg.M0(la3Var, new mb9(sbH.toString(), list, size, this, wh9Var, null, (byte) 0), this.a, true, false);
    }

    public final Object c(List list, wh9 wh9Var, long j, ojg ojgVar) {
        StringBuilder sbH = q8k.h("SELECT * FROM media_cache WHERE backend_id IN (");
        int size = list.size();
        qgl.h(size, sbH);
        sbH.append(") AND media_type = ");
        sbH.append("?");
        sbH.append(" AND cached_at > ");
        sbH.append("?");
        return leg.M0(ojgVar, new nk3(sbH.toString(), list, size, this, wh9Var, j, null), this.a, true, false);
    }

    public final Object d(rb9 rb9Var, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new nb9(this, rb9Var, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final c83 e(List list, wh9 wh9Var) {
        list.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM media_cache WHERE backend_id IN (");
        int size = list.size();
        qgl.h(size, sb);
        sb.append(") AND media_type = ");
        sb.append("?");
        mb9 mb9Var = new mb9(sb.toString(), list, size, this, wh9Var, null, (byte) 1);
        return jn4.D(this.a, new String[]{"media_cache"}, mb9Var);
    }

    public final Object f(rb9 rb9Var, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new nb9(this, rb9Var, null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
