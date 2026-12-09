package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class okj extends la3 {
    public boolean A;
    public /* synthetic */ Object B;
    public final /* synthetic */ rkj C;
    public int D;
    public a5k v;
    public m1d w;
    public m1d x;
    public HashSet y;
    public f5k z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public okj(rkj rkjVar, la3 la3Var) {
        super(la3Var);
        this.C = rkjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.f(null, false, this);
    }
}
