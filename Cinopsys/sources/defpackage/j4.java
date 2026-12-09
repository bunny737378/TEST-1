package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j4 {
    public static final ArrayList a;
    public static final List b;

    static {
        ws4 ws4Var = wv0.z;
        ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            arrayList.add(new wl2(xw0.a((wv0) g2Var.next()).e << 32));
        }
        a = arrayList;
        b = bn1.O(new wl2(-163367671037952L), new wl2(-340474942455808L), new wl2(-51549898293641216L), new wl2(-48236678917128192L), new wl2(-28330020896243712L), new wl2(-162908109537280L), new wl2(-163367671037952L));
    }
}
