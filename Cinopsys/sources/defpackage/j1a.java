package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface j1a {
    default int a(w67 w67Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new fx3((sa9) list2.get(i3), x67.t, b77.q, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new k77(w67Var, w67Var.getLayoutDirection()), arrayList2, h63.b(0, 0, 0, i, 7)).b();
    }

    xa9 b(ab9 ab9Var, List list, long j);

    default int c(w67 w67Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new fx3((sa9) list2.get(i3), x67.q, b77.q, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new k77(w67Var, w67Var.getLayoutDirection()), arrayList2, h63.b(0, 0, 0, i, 7)).b();
    }

    default int d(w67 w67Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new fx3((sa9) list2.get(i3), x67.t, b77.t, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new k77(w67Var, w67Var.getLayoutDirection()), arrayList2, h63.b(0, i, 0, 0, 13)).a();
    }

    default int e(w67 w67Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new fx3((sa9) list2.get(i3), x67.q, b77.t, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return b(new k77(w67Var, w67Var.getLayoutDirection()), arrayList2, h63.b(0, i, 0, 0, 13)).a();
    }
}
