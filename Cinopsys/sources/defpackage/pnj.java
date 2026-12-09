package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class pnj extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ rnj C;
    public int D;
    public vtg v;
    public Iterator w;
    public tyj x;
    public long y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pnj(rnj rnjVar, la3 la3Var) {
        super(la3Var);
        this.C = rnjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.p(null, 0L, null, this);
    }
}
