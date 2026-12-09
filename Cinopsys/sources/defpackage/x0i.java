package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class x0i extends la3 {
    public u38 v;
    public AtomicInteger w;
    public /* synthetic */ Object x;
    public final /* synthetic */ f1i y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0i(f1i f1iVar, la3 la3Var) {
        super(la3Var);
        this.y = f1iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.c(null, null, this);
    }
}
