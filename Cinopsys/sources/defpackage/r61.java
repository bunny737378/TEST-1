package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class r61 extends la3 {
    public Iterator A;
    public yi3 B;
    public Serializable C;
    public int D;
    public int E;
    public boolean F;
    public /* synthetic */ Object G;
    public final /* synthetic */ g71 H;
    public int I;
    public gc2 v;
    public ya8 w;
    public ob8 x;
    public Map y;
    public Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r61(g71 g71Var, la3 la3Var) {
        super(la3Var);
        this.H = g71Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.e(null, null, this);
    }
}
