package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class afc implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;

    public /* synthetic */ afc(gt5 gt5Var, byte b) {
        this.q = b;
        this.t = gt5Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.q;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                break;
        }
        return v76.z((Comparable) gt5Var.j(obj), (Comparable) gt5Var.j(obj2));
    }
}
