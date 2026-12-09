package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class u59 extends la3 {
    public final /* synthetic */ w59 A;
    public int B;
    public String v;
    public List w;
    public List x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u59(w59 w59Var, la3 la3Var) {
        super(la3Var);
        this.A = w59Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.l(null, 0, null, null, this);
    }
}
