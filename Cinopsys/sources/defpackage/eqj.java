package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class eqj extends la3 {
    public Iterator v;
    public /* synthetic */ Object w;
    public final /* synthetic */ gqj x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqj(gqj gqjVar, la3 la3Var) {
        super(la3Var);
        this.x = gqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.v(null, null, this);
    }
}
