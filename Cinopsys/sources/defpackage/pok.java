package defpackage;

import j$.util.Collection;
import java.util.AbstractList;

/* JADX INFO: loaded from: classes.dex */
public final class pok extends AbstractList implements Collection {
    public final nok q;
    public final ook t;

    public pok(nok nokVar, ook ookVar) {
        this.q = nokVar;
        this.t = ookVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iE = ((hok) this.q).e(i);
        ((gyk) this.t).getClass();
        hnk hnkVarB = hnk.b(iE);
        return hnkVarB == null ? hnk.t : hnkVarB;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((hok) this.q).u;
    }
}
