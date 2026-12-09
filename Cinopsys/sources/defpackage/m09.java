package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class m09 extends la3 {
    public int A;
    public w1 v;
    public Iterator w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ p09 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m09(p09 p09Var, la3 la3Var) {
        super(la3Var);
        this.z = p09Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.k(null, false, this);
    }
}
