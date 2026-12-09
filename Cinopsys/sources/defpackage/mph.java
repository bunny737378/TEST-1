package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class mph extends la3 {
    public Iterator v;
    public a25 w;
    public /* synthetic */ Object x;
    public final /* synthetic */ nph y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mph(nph nphVar, la3 la3Var) {
        super(la3Var);
        this.y = nphVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(this);
    }
}
