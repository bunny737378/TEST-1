package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ogh extends la3 {
    public ut5 v;
    public AtomicInteger w;
    public /* synthetic */ Object x;
    public final /* synthetic */ qgh y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ogh(qgh qghVar, la3 la3Var) {
        super(la3Var);
        this.y = qghVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.d(null, this);
    }
}
