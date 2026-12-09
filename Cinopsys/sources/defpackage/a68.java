package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class a68 extends la3 {
    public Iterator v;
    public /* synthetic */ Object w;
    public final /* synthetic */ u68 x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a68(u68 u68Var, la3 la3Var) {
        super(la3Var);
        this.x = u68Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.e(null, null, this);
    }
}
