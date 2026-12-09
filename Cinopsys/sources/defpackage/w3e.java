package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class w3e implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rv2 t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ w3e(rv2 rv2Var, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = rv2Var;
        this.u = gt5Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.q;
        gt5 gt5Var = this.u;
        rv2 rv2Var = this.t;
        switch (b) {
            case 0:
                break;
        }
        return rv2Var.compare((Comparable) gt5Var.j(obj), (Comparable) gt5Var.j(obj2));
    }
}
