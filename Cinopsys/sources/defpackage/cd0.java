package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cd0 extends t {
    public final int v;

    public cd0(c5d c5dVar) {
        super(c5dVar);
        this.v = c5dVar.a;
    }

    @Override // defpackage.dd0
    public final void a(int i, Object obj) {
    }

    @Override // defpackage.dd0
    public final void g(int i, int i2, int i3) {
        ArrayList arrayListL = l();
        int i4 = i > i2 ? i2 : i2 - i3;
        if (i3 != 1) {
            List listSubList = arrayListL.subList(i, i3 + i);
            ArrayList arrayListA1 = ql2.A1(listSubList);
            listSubList.clear();
            arrayListL.addAll(i4, arrayListA1);
            return;
        }
        if (i == i2 + 1 || i == i2 - 1) {
            arrayListL.set(i, arrayListL.set(i2, arrayListL.get(i)));
        } else {
            arrayListL.add(i4, arrayListL.remove(i));
        }
    }

    @Override // defpackage.dd0
    public final void h(int i, int i2) {
        ArrayList arrayListL = l();
        if (i2 == 1) {
            arrayListL.remove(i);
        } else {
            arrayListL.subList(i, i2 + i).clear();
        }
    }

    public final ArrayList l() {
        on4 on4Var = (on4) this.t;
        if (on4Var instanceof bo4) {
            return ((bo4) on4Var).c;
        }
        ds.r("Current node cannot accept children");
        return null;
    }

    @Override // defpackage.dd0
    public final void v(int i, Object obj) {
        on4 on4Var = (on4) obj;
        Object obj2 = this.t;
        obj2.getClass();
        int i2 = ((bo4) obj2).a;
        if (i2 > 0) {
            if (on4Var instanceof bo4) {
                bo4 bo4Var = (bo4) on4Var;
                bo4Var.a = bo4Var.b ? this.v : i2 - 1;
            }
            l().add(i, on4Var);
            return;
        }
        Object obj3 = this.q;
        obj3.getClass();
        throw new IllegalArgumentException(("Too many embedded views for the current surface. The maximum depth is: " + ((bo4) obj3).a).toString());
    }
}
