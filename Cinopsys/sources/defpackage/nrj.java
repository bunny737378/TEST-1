package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nrj extends la3 {
    public final /* synthetic */ qrj A;
    public int B;
    public List v;
    public stj w;
    public boolean x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nrj(qrj qrjVar, la3 la3Var) {
        super(la3Var);
        this.A = qrjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.b(this);
    }
}
