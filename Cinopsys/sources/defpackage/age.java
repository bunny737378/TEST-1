package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class age {
    public static final ArrayList a;
    public static final Map b;
    public static final LinkedHashSet c;

    static {
        ArrayList arrayList = ege.k;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vl2.x0(arrayList2, ((fce) obj).c);
        }
        a = arrayList2;
        ArrayList arrayList3 = ege.k;
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            fce fceVar = (fce) obj2;
            List list = fceVar.c;
            ArrayList arrayList5 = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList5.add(new k3b(((ece) it.next()).a, fceVar));
            }
            vl2.x0(arrayList4, arrayList5);
        }
        b = jk8.b0(arrayList4);
        ws4 ws4Var = fge.E;
        ArrayList arrayList6 = new ArrayList(rl2.t0(ws4Var, 10));
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            arrayList6.add(((fge) g2Var.next()).t);
        }
        c = cce.o0(ql2.D1(arrayList6), gce.N);
    }
}
