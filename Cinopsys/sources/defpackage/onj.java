package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class onj extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ rnj B;
    public int C;
    public List v;
    public anj w;
    public String x;
    public o6k y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public onj(rnj rnjVar, la3 la3Var) {
        super(la3Var);
        this.B = rnjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.o(null, null, false, this);
    }
}
