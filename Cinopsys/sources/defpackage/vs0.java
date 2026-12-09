package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vs0 {
    public final tgd a;
    public final ts0 b = new ts0((byte) 0);

    public vs0(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final Object a(String str, String str2, List list, gs0 gs0Var) {
        Object objM0 = leg.M0(gs0Var, new us0(lra.q(")", q8k.h("DELETE FROM availability_notifications WHERE shown_at < ? AND media_type = ? AND tmdb_id IN ("), list), str, str2, list, null, (byte) 0), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
