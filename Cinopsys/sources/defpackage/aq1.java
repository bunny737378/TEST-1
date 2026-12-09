package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class aq1 {
    public static i48 a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k3b k3bVar = (k3b) obj;
            wh9 wh9Var = (wh9) k3bVar.q;
            vyh vyhVar = new vyh(ul8.c0((String) k3bVar.t));
            int iOrdinal = wh9Var.ordinal();
            if (iOrdinal == 0) {
                arrayList2.add(new q48(vyhVar));
            } else if (iOrdinal == 1) {
                arrayList3.add(new q48(vyhVar));
            } else if (iOrdinal == 2) {
                arrayList4.add(new q58(vyhVar));
            } else if (iOrdinal == 3) {
                arrayList5.add(new m38(vyhVar));
            } else if (iOrdinal != 6) {
                arrayList2.add(new q48(vyhVar));
            } else {
                arrayList6.add(new e58(vyhVar));
            }
        }
        return new i48(!arrayList2.isEmpty() ? arrayList2 : null, !arrayList3.isEmpty() ? arrayList3 : null, !arrayList4.isEmpty() ? arrayList4 : null, !arrayList5.isEmpty() ? arrayList5 : null, !arrayList6.isEmpty() ? arrayList6 : null);
    }
}
