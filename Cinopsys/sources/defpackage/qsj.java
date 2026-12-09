package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class qsj extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ etj C;
    public int D;
    public Iterator v;
    public gt5 w;
    public int x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsj(etj etjVar, la3 la3Var) {
        super(la3Var);
        this.C = etjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.l(null, this);
    }
}
