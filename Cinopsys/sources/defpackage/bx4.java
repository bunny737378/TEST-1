package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class bx4 extends la3 {
    public Map A;
    public Map B;
    public Map C;
    public int D;
    public int E;
    public int F;
    public /* synthetic */ Object G;
    public final /* synthetic */ fx4 H;
    public int I;
    public hx4 v;
    public Integer w;
    public String x;
    public ArrayList y;
    public Map z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx4(fx4 fx4Var, la3 la3Var) {
        super(la3Var);
        this.H = fx4Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.o(null, null, 0, this);
    }
}
