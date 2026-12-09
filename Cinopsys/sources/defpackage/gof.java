package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gof extends la3 {
    public w2f A;
    public v68 B;
    public shf[] C;
    public Object D;
    public Object E;
    public String F;
    public boolean G;
    public byte H;
    public int I;
    public /* synthetic */ Object J;
    public final /* synthetic */ rof K;
    public int L;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gof(rof rofVar, la3 la3Var) {
        super(la3Var);
        this.K = rofVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.J = obj;
        this.L |= Integer.MIN_VALUE;
        return this.K.d(false, this);
    }
}
