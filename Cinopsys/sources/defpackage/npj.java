package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class npj extends la3 {
    public final /* synthetic */ gqj A;
    public int B;
    public boolean v;
    public Object w;
    public j1d x;
    public Serializable y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public npj(gqj gqjVar, la3 la3Var) {
        super(la3Var);
        this.A = gqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.f(false, this);
    }
}
