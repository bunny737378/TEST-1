package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class lof extends la3 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ rof F;
    public int G;
    public phf v;
    public m1d w;
    public m1d x;
    public Iterator y;
    public shf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lof(rof rofVar, la3 la3Var) {
        super(la3Var);
        this.F = rofVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.u(null, false, false, this);
    }
}
