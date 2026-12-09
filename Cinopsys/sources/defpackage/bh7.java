package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class bh7 extends la3 {
    public Context v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ er4 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh7(er4 er4Var, la3 la3Var) {
        super(la3Var);
        this.y = er4Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.n(null, 0, this);
    }
}
