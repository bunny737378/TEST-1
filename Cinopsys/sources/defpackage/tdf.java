package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tdf extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ qef C;
    public int D;
    public List v;
    public rmg w;
    public List x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdf(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.C = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.f(this);
    }
}
