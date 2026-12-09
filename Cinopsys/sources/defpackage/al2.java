package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class al2 extends l0 {
    public final id7 a;

    public al2(id7 id7Var) {
        this.a = id7Var;
    }

    @Override // defpackage.id7
    public void d(yp4 yp4Var, Object obj) {
        int i = i(obj);
        i9e i9eVarE = e();
        i9eVarE.getClass();
        i13 i13VarC = yp4Var.c(i9eVarE);
        Iterator itH = h(obj);
        for (int i2 = 0; i2 < i; i2++) {
            i13VarC.o(e(), i2, this.a, itH.next());
        }
        i13VarC.a(i9eVarE);
    }

    @Override // defpackage.l0
    public void k(h13 h13Var, int i, Object obj) {
        m(i, obj, h13Var.s(e(), i, this.a, null));
    }

    public void m(int i, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        arrayList.add(i, obj2);
    }
}
