package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class fwj extends la3 {
    public cwj A;
    public boolean B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ ixj E;
    public int F;
    public String v;
    public gt5 w;
    public ut5 x;
    public vt5 y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fwj(ixj ixjVar, la3 la3Var) {
        super(la3Var);
        this.E = ixjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.b(null, null, null, false, null, null, this);
    }
}
