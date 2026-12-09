package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e8e {
    public final w7e a;
    public final b3a b;

    public e8e(d8e d8eVar, p47 p47Var) {
        this.a = d8eVar.d;
        List listI = d8eVar.i((4 & 1) != 0 ? !d8eVar.b : false, (4 & 2) == 0);
        this.b = new b3a(listI.size());
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            d8e d8eVar2 = (d8e) listI.get(i);
            if (p47Var.a(d8eVar2.f)) {
                this.b.a(d8eVar2.f);
            }
        }
    }
}
