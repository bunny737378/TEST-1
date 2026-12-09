package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class z6f extends la3 {
    public final /* synthetic */ w7f A;
    public int B;
    public cte v;
    public w7f w;
    public ArrayList x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6f(w7f w7fVar, la3 la3Var) {
        super(la3Var);
        this.A = w7fVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.M(null, this);
    }
}
