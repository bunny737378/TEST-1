package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c40 {
    public static final b40 a = new b40("");

    public static final List a(b40 b40Var, int i, int i2, n3 n3Var) {
        List list;
        if (i == i2 || (list = b40Var.q) == null) {
            return null;
        }
        int i3 = 0;
        if (i == 0 && i2 >= b40Var.t.length()) {
            if (n3Var == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            while (i3 < size) {
                Object obj = list.get(i3);
                if (((Boolean) n3Var.j(((a40) obj).a)).booleanValue()) {
                    arrayList.add(obj);
                }
                i3++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        while (i3 < size2) {
            a40 a40Var = (a40) list.get(i3);
            if (n3Var != null ? ((Boolean) n3Var.j(a40Var.a)).booleanValue() : true) {
                int i4 = a40Var.b;
                int i5 = a40Var.c;
                if (b(i, i2, i4, i5)) {
                    arrayList2.add(new a40(zsk.u(a40Var.b, i, i2) - i, zsk.u(i5, i, i2) - i, (x30) a40Var.a, a40Var.d));
                }
            }
            i3++;
        }
        return arrayList2;
    }

    public static final boolean b(int i, int i2, int i3, int i4) {
        return (((i == i2) | (i3 == i4)) & (i == i3)) | ((i < i4) & (i3 < i2));
    }
}
