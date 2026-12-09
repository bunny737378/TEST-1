package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class ix5 extends la3 {
    public final /* synthetic */ p4 A;
    public int B;
    public Context v;
    public hc0 w;
    public Throwable x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix5(p4 p4Var, la3 la3Var) {
        super(la3Var);
        this.A = p4Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.f(null, 0, this);
    }
}
