package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class s0d extends la3 {
    public int A;
    public wv0 v;
    public Collection w;
    public long x;
    public /* synthetic */ Object y;
    public final /* synthetic */ t0d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0d(t0d t0dVar, la3 la3Var) {
        super(la3Var);
        this.z = t0dVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.c(null, null, 0L, this);
    }
}
