package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class dch extends la3 {
    public gw0 v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ z23 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dch(z23 z23Var, la3 la3Var) {
        super(la3Var);
        this.y = z23Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.l(null, this);
    }
}
