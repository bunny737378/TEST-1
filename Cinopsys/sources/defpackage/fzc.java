package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class fzc {
    public final mzc a;
    public final xv2 b;
    public final Object c = new Object();

    public fzc(mzc mzcVar, xv2 xv2Var) {
        this.a = mzcVar;
        this.b = xv2Var;
    }

    public final void a() {
        synchronized (this.c) {
            this.a.c.m(-1L);
            xv2 xv2Var = this.b;
            xv2Var.t = 0;
            ((LinkedHashMap) xv2Var.u).clear();
        }
    }

    public final ij9 b(hj9 hj9Var) {
        ij9 ij9Var;
        ij9 ij9Var2;
        synchronized (this.c) {
            kzc kzcVar = (kzc) ((LinkedHashMap) this.a.c.u).get(hj9Var);
            ij9Var = kzcVar != null ? new ij9(kzcVar.a, kzcVar.b) : null;
            if (ij9Var == null) {
                xv2 xv2Var = this.b;
                ArrayList arrayList = (ArrayList) ((LinkedHashMap) xv2Var.u).get(hj9Var);
                if (arrayList == null) {
                    ij9Var = null;
                } else {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            ij9Var2 = null;
                            break;
                        }
                        ozc ozcVar = (ozc) arrayList.get(i);
                        qt6 qt6Var = (qt6) ozcVar.a.get();
                        ij9Var2 = qt6Var != null ? new ij9(qt6Var, ozcVar.b) : null;
                        if (ij9Var2 != null) {
                            break;
                        }
                        i++;
                    }
                    xv2Var.a();
                    ij9Var = ij9Var2;
                }
            }
            if (ij9Var != null && !ij9Var.a.c()) {
                synchronized (this.c) {
                    lzc lzcVar = this.a.c;
                    Object objRemove = ((LinkedHashMap) lzcVar.u).remove(hj9Var);
                    if (objRemove != null) {
                        lzcVar.t = lzcVar.c() - lzcVar.g(hj9Var, objRemove);
                        lzcVar.a(hj9Var, objRemove, null);
                    }
                    ((LinkedHashMap) this.b.u).remove(hj9Var);
                }
            }
        }
        return ij9Var;
    }

    public final void c(long j) {
        synchronized (this.c) {
            lzc lzcVar = this.a.c;
            lzcVar.q = j;
            lzcVar.m(j);
        }
    }
}
