package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ip6 {
    public final nli a = new nli();
    public qo6 b = qo6.b;
    public final ra6 c = new ra6(0);
    public Object d = gp4.a;
    public ufg e = jn4.q();
    public final j23 f = new j23();

    public final void a(aki akiVar) {
        j23 j23Var = this.f;
        if (akiVar != null) {
            j23Var.e(fad.a, akiVar);
            return;
        }
        al0 al0Var = fad.a;
        al0Var.getClass();
        j23Var.c().remove(al0Var);
    }

    public final void b(ip6 ip6Var) {
        ip6Var.getClass();
        this.b = ip6Var.b;
        this.d = ip6Var.d;
        j23 j23Var = ip6Var.f;
        a((aki) j23Var.d(fad.a));
        nli nliVar = ip6Var.a;
        pli pliVar = nliVar.d;
        nli nliVar2 = this.a;
        nliVar2.d = pliVar;
        nliVar2.a = nliVar.a;
        nliVar2.e(nliVar.c);
        List list = nliVar.h;
        list.getClass();
        nliVar2.h = list;
        nliVar2.e = nliVar.e;
        nliVar2.f = nliVar.f;
        ra6 ra6Var = new ra6((byte) 1);
        bn1.g(ra6Var, nliVar.i);
        nliVar2.i = ra6Var;
        nliVar2.j = new p26((Object) ra6Var, (byte) 29);
        nliVar2.g = nliVar.g;
        nliVar2.b = nliVar.b;
        List list2 = nliVar2.h;
        list2.getClass();
        nliVar2.h = list2;
        bn1.g(this.c, ip6Var.c);
        for (al0 al0Var : ql2.y1(j23Var.c().keySet())) {
            al0Var.getClass();
            this.f.e(al0Var, j23Var.b(al0Var));
        }
    }
}
