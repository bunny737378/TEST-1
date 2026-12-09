package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class fth extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ hth C;
    public int D;
    public String v;
    public m1d w;
    public Iterator x;
    public p8i y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fth(hth hthVar, la3 la3Var) {
        super(la3Var);
        this.C = hthVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.b(0, this, null);
    }
}
