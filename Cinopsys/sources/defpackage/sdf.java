package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class sdf extends la3 {
    public Iterator v;
    public /* synthetic */ Object w;
    public final /* synthetic */ qef x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdf(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.x = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.e(null, this);
    }
}
