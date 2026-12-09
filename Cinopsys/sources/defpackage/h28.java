package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class h28 extends la3 {
    public final /* synthetic */ g38 A;
    public int B;
    public wh9 v;
    public zi8 w;
    public zi8 x;
    public Iterator y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h28(g38 g38Var, la3 la3Var) {
        super(la3Var);
        this.A = g38Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.c(null, null, this);
    }
}
