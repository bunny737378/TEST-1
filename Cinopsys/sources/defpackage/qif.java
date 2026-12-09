package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class qif extends la3 {
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public boolean F;
    public /* synthetic */ Object G;
    public final /* synthetic */ gjf H;
    public int I;
    public cof v;
    public Iterator w;
    public String x;
    public String y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.H = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.n(null, null, false, false, this);
    }
}
