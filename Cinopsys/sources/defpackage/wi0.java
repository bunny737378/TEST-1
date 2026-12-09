package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class wi0 implements t04 {
    public final char a;

    public wi0(char c) {
        this.a = c;
    }

    @Override // defpackage.t04
    public final int a(s04 s04Var, s04 s04Var2) {
        xba xbaVar;
        ArrayList arrayList = s04Var2.a;
        boolean z = s04Var.e;
        ArrayList arrayList2 = s04Var.a;
        if (z || s04Var2.d) {
            int i = s04Var2.c;
            if (i % 3 != 0 && (s04Var.c + i) % 3 == 0) {
                return 0;
            }
        }
        int size = arrayList2.size();
        char c = this.a;
        int i2 = 2;
        if (size < 2 || arrayList.size() < 2) {
            String strValueOf = String.valueOf(c);
            bp4 bp4Var = new bp4();
            bp4Var.g = strValueOf;
            i2 = 1;
            xbaVar = bp4Var;
        } else {
            String str = String.valueOf(c) + c;
            hdg hdgVar = new hdg();
            hdgVar.g = str;
            xbaVar = hdgVar;
        }
        htb htbVar = new htb();
        htbVar.d(s04Var.b(i2));
        wyg wygVar = (wyg) arrayList2.get(arrayList2.size() - 1);
        mca mcaVar = new mca(wygVar.e, (wyg) arrayList.get(0));
        while (mcaVar.hasNext()) {
            xba xbaVar2 = (xba) mcaVar.next();
            xbaVar.c(xbaVar2);
            htbVar.c(xbaVar2.d());
        }
        htbVar.d(s04Var2.a(i2));
        List list = htbVar.b;
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        xbaVar.g(list);
        wygVar.e(xbaVar);
        return i2;
    }

    @Override // defpackage.t04
    public final char b() {
        return this.a;
    }

    @Override // defpackage.t04
    public final int c() {
        return 1;
    }

    @Override // defpackage.t04
    public final char d() {
        return this.a;
    }
}
