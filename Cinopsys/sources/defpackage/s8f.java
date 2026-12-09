package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class s8f extends la3 {
    public List A;
    public byte B;
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ x8f E;
    public int F;
    public bx1 v;
    public rc5 w;
    public String x;
    public ea8 y;
    public ea8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8f(x8f x8fVar, la3 la3Var) {
        super(la3Var);
        this.E = x8fVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.k(null, null, null, 0, null, this);
    }
}
