package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class t2e {
    public final pe6 a;
    public final List b;
    public final int c;

    public t2e(pe6 pe6Var, List list, int i) {
        pe6Var.getClass();
        list.getClass();
        this.a = pe6Var;
        this.b = list;
        this.c = i;
    }

    public final List a(String str) {
        str.getClass();
        int length = str.length();
        List list = this.b;
        if (length == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ne6 ne6Var = (ne6) obj;
            ArrayList arrayList2 = (ArrayList) ze0.M0(new String[]{ne6Var.k, ne6Var.g, ne6Var.l});
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (xcg.K0(lowerCase, str, false)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        return arrayList;
    }
}
