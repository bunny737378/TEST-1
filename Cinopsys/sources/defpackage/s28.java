package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class s28 extends ojg implements vt5 {
    public /* synthetic */ Map w;
    public /* synthetic */ Map x;
    public final /* synthetic */ List y;
    public final /* synthetic */ g38 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s28(List list, g38 g38Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.y = list;
        this.z = g38Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        s28 s28Var = new s28(this.y, this.z, (ja3) obj3);
        s28Var.w = (Map) obj;
        s28Var.x = (Map) obj2;
        return s28Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Map map = this.w;
        Map map2 = this.x;
        d26.N(obj);
        List<pz7> list = this.y;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        for (pz7 pz7Var : list) {
            this.z.getClass();
            arrayList.add(g38.u(pz7Var, map, map2));
        }
        return arrayList;
    }
}
