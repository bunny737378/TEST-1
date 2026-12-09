package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class vwj extends la3 {
    public Iterator v;
    public cwj w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ixj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vwj(ixj ixjVar, la3 la3Var) {
        super(la3Var);
        this.y = ixjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.s(null, this);
    }
}
