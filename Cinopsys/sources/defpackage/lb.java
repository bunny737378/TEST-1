package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lb {
    public static final List a = bn1.O(new jb(-122.0f, 14.0f, 46.0f), new jb(-70.0f, 0.0f, 62.0f), new jb(0.0f, -10.0f, 92.0f), new jb(70.0f, 0.0f, 62.0f), new jb(122.0f, 14.0f, 46.0f));
    public static final ArrayList b;
    public static final hb c;
    public static final hb d;

    static {
        List<List> listO = bn1.O(bn1.O(new k3b(s6.K, 1), new k3b(s6.y, 5), new k3b(s6.L, 3), new k3b(s6.B, 4), new k3b(s6.N, 2)), bn1.O(new k3b(s6.z, 2), new k3b(s6.M, 6), new k3b(s6.w, 4), new k3b(s6.F, 7), new k3b(s6.G, 1)));
        ArrayList arrayList = new ArrayList(rl2.t0(listO, 10));
        for (List<k3b> list : listO) {
            ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
            for (k3b k3bVar : list) {
                s6 s6Var = (s6) k3bVar.q;
                arrayList2.add(g9.a(s6Var, ((Number) s6Var.q.get(((Number) k3bVar.t).intValue() - 1)).intValue()));
            }
            arrayList.add(arrayList2);
        }
        b = arrayList;
        c = new hb(0.4f, 0.2f);
        d = new hb(0.65f, 0.35f);
    }

    public static float a(float f, float f2, float f3) {
        return ee6.b(f, f2, f3, 0.0f, 1.0f);
    }
}
