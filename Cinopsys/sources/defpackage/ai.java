package defpackage;

import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ai implements et5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public ai(qe8 qe8Var, boolean z, Set set) {
        this.u = qe8Var;
        this.t = z;
        this.v = set;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        Object obj = this.v;
        boolean z = this.t;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                if (!z) {
                    li liVar = (li) obj2;
                    pz7 pz7Var = (pz7) obj;
                    LinkedHashMap linkedHashMap = liVar.j;
                    String strH = wj7.H(pz7Var);
                    ei eiVar = (ei) liVar.h.getValue();
                    eiVar.getClass();
                    if (!eiVar.g.contains(strH)) {
                        if (linkedHashMap.remove(strH) == null) {
                            linkedHashMap.put(strH, pz7Var);
                        }
                        liVar.h();
                    }
                }
                return woi.a;
            default:
                StringBuilder sb = new StringBuilder(ql2.R0(((qe8) obj2).a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{ql2.R0((Set) obj, ", ", null, null, null, 62)}, 1, z ? "Could not find ProductDetails for %s \nThere is a problem with your configuration in the RevenueCat dashboard. More info here: https://errors.rev.cat/configuring-products" : "Could not find ProductDetails for %s \nThere is a problem with your configuration in Play Store Developer Console. More info here: https://errors.rev.cat/configuring-products", sb);
        }
    }

    public ai(boolean z, li liVar, pz7 pz7Var) {
        this.t = z;
        this.u = liVar;
        this.v = pz7Var;
    }
}
