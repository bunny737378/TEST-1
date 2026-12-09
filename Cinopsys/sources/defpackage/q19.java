package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class q19 extends la3 {
    public v09 A;
    public boolean B;
    public /* synthetic */ Object C;
    public final /* synthetic */ e29 D;
    public int E;
    public dlc v;
    public v09 w;
    public Iterator x;
    public List y;
    public e29 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q19(e29 e29Var, la3 la3Var) {
        super(la3Var);
        this.D = e29Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.n(null, null, false, this);
    }
}
