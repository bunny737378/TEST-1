package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface wa9 {
    default int a(w67 w67Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new fx3((sa9) list.get(i2), x67.t, b77.q, b));
        }
        return b(new k77(w67Var, w67Var.getLayoutDirection()), arrayList, h63.b(0, 0, 0, i, 7)).b();
    }

    xa9 b(ab9 ab9Var, List list, long j);

    default int c(w67 w67Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new fx3((sa9) list.get(i2), x67.q, b77.q, b));
        }
        return b(new k77(w67Var, w67Var.getLayoutDirection()), arrayList, h63.b(0, 0, 0, i, 7)).b();
    }

    default int d(w67 w67Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new fx3((sa9) list.get(i2), x67.t, b77.t, b));
        }
        return b(new k77(w67Var, w67Var.getLayoutDirection()), arrayList, h63.b(0, i, 0, 0, 13)).a();
    }

    default int e(w67 w67Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new fx3((sa9) list.get(i2), x67.q, b77.t, b));
        }
        return b(new k77(w67Var, w67Var.getLayoutDirection()), arrayList, h63.b(0, i, 0, 0, 13)).a();
    }
}
