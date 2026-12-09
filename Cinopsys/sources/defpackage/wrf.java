package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wrf implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ wrf(gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = gt5Var2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        gt5 gt5Var2 = this.t;
        switch (b) {
            case 0:
                w8j w8jVar = (w8j) obj;
                w8jVar.getClass();
                try {
                    List list = w8jVar.a;
                    ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(bgd.o((t8j) it.next()));
                    }
                    gt5Var2.j(arrayList);
                    break;
                } catch (yjc e) {
                    gt5Var.j(e.q);
                }
                return woiVar;
            default:
                hj0 hj0Var = (hj0) obj;
                if (hj0Var instanceof fj0) {
                    return woiVar;
                }
                if (hj0Var instanceof gj0) {
                    if (gt5Var2 == null) {
                        return woiVar;
                    }
                    gt5Var2.j(hj0Var);
                    return woiVar;
                }
                if (hj0Var instanceof ej0) {
                    if (gt5Var == null) {
                        return woiVar;
                    }
                    gt5Var.j(hj0Var);
                    return woiVar;
                }
                if (hj0Var instanceof dj0) {
                    return woiVar;
                }
                qp3.c();
                return null;
        }
    }
}
