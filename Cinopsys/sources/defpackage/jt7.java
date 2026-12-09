package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jt7 {
    public final tgd a;
    public final hi2 c = new hi2((byte) 3);
    public final ts0 b = new ts0(this, (byte) 13);
    public final ts0 d = new ts0(this, (byte) 14);

    public jt7(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final Object a(la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new mu4(null, (byte) 22), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object b(ArrayList arrayList, la3 la3Var) {
        StringBuilder sbH = q8k.h("DELETE FROM liked_lists WHERE list_backend_id NOT IN (");
        qgl.h(arrayList.size(), sbH);
        sbH.append(") AND list_backend_id NOT IN (SELECT backend_id FROM sync_queue WHERE operation_type = 'LIKE_LIST')");
        Object objM0 = leg.M0(la3Var, new yl5(sbH.toString(), arrayList, null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object c(la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new mu4(null, (byte) 23), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object d(List list, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new it7((byte) 1, null, this, list), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object e(la3 la3Var, String str, List list) {
        Object objM0 = leg.M0(la3Var, new xh((Object) this, (Object) list, str, (ja3) null, (byte) 14), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
