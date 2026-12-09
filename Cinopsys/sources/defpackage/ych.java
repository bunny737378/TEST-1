package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ych {
    public static final List a;
    public static final Set b;
    public static final LinkedHashSet c;

    static {
        g85 g85Var = g85.q;
        ech echVar = ech.q;
        ybh ybhVar = new ybh(g85Var, echVar, fch.q, 2, 0, null, 48);
        ybh ybhVar2 = new ybh(g85.C, echVar, fch.t, 4, 3, c85.z);
        c85 c85Var = c85.E;
        g85 g85Var2 = g85.U;
        fch fchVar = fch.u;
        ybh ybhVar3 = new ybh(g85Var2, echVar, fchVar, 3, 2, c85Var);
        ybh ybhVar4 = new ybh(g85.z, echVar, fchVar, 5, 5, c85.A);
        ybh ybhVar5 = new ybh(g85.A, echVar, fchVar, 6, 7, c85.B);
        c85 c85Var2 = c85.w;
        g85 g85Var3 = g85.M;
        ech echVar2 = ech.t;
        fch fchVar2 = fch.v;
        ybh ybhVar6 = new ybh(g85Var3, echVar2, fchVar2, 3, 0, c85Var2, 16);
        g85 g85Var4 = g85.N;
        ybh ybhVar7 = new ybh(g85Var4, echVar2, fchVar2, 4, 3, null, 32);
        g85 g85Var5 = g85.P;
        fch fchVar3 = fch.w;
        c85 c85Var3 = c85.t;
        ybh ybhVar8 = new ybh(g85Var5, echVar2, fchVar3, 2, 3, c85Var3);
        ybh ybhVar9 = new ybh(g85.Q, echVar2, fchVar3, 2, 1, null, 32);
        ybh ybhVar10 = new ybh(g85.R, echVar2, fchVar3, 2, 2, c85.v);
        ybh ybhVar11 = new ybh(g85.S, echVar2, fchVar2, 3, 3, c85Var3);
        g85 g85Var6 = g85.h0;
        ech echVar3 = ech.u;
        ybh ybhVar12 = new ybh(g85Var6, echVar3, fch.y, 4, 4, null, 32);
        g85 g85Var7 = g85.u;
        a = bn1.O(ybhVar, ybhVar2, ybhVar3, ybhVar4, ybhVar5, ybhVar6, ybhVar7, ybhVar8, ybhVar9, ybhVar10, ybhVar11, ybhVar12, new ybh(g85Var7, echVar3, fch.x, 3, 2, null, 32), new ybh(g85.w, ech.v, fch.z, 2, 2, null, 32), new ybh(g85.g0, ech.w, fch.A, 2, 3, null, 32), new ybh(g85.I, ech.x, fch.B, 2, 2, null, 32), new ybh(g85.O, ech.y, fchVar3, 2, 0, c85.u, 16));
        Set setF1 = ze0.f1(new g85[]{g85Var, g85Var3, g85Var4, g85Var7});
        b = setF1;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = setF1.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((g85) it.next()).name());
        }
        c = linkedHashSet;
    }

    public static Set a() {
        return b;
    }
}
