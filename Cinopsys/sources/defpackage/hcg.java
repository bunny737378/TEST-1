package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class hcg implements t04 {
    @Override // defpackage.t04
    public final int a(s04 s04Var, s04 s04Var2) {
        String strD;
        ArrayList arrayList = s04Var.a;
        int size = arrayList.size();
        ArrayList arrayList2 = s04Var2.a;
        if (size != arrayList2.size() || arrayList.size() > 2) {
            return 0;
        }
        wyg wygVar = (wyg) lra.m(1, s04Var.a);
        if (arrayList.size() == 1) {
            strD = wygVar.g;
        } else {
            String str = wygVar.g;
            strD = bjb.D(str, str);
        }
        gcg gcgVar = new gcg();
        gcgVar.g = strD;
        htb htbVar = new htb();
        htbVar.d(s04Var.b(arrayList.size()));
        mca mcaVar = new mca(wygVar.e, (wyg) arrayList2.get(0));
        while (mcaVar.hasNext()) {
            xba xbaVar = (xba) mcaVar.next();
            gcgVar.c(xbaVar);
            htbVar.c(xbaVar.d());
        }
        htbVar.d(s04Var2.a(arrayList2.size()));
        List list = htbVar.b;
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        gcgVar.g(list);
        wygVar.e(gcgVar);
        return arrayList.size();
    }

    @Override // defpackage.t04
    public final char b() {
        return '~';
    }

    @Override // defpackage.t04
    public final int c() {
        return 1;
    }

    @Override // defpackage.t04
    public final char d() {
        return '~';
    }
}
