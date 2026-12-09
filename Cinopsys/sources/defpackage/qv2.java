package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qv2 implements Comparator {
    public final /* synthetic */ gt5[] q;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        for (gt5 gt5Var : this.q) {
            int iZ = v76.z((Comparable) gt5Var.j(obj), (Comparable) gt5Var.j(obj2));
            if (iZ != 0) {
                return iZ;
            }
        }
        return 0;
    }
}
