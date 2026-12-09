package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class xdf extends la3 {
    public Integer A;
    public /* synthetic */ Object B;
    public final /* synthetic */ qef C;
    public int D;
    public long v;
    public int w;
    public boolean x;
    public ArrayList y;
    public m1d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xdf(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.C = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.j(0L, 0, this);
    }
}
