package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yv8 extends la3 {
    public List A;
    public Iterator B;
    public List C;
    public boolean D;
    public int E;
    public int F;
    public /* synthetic */ Object G;
    public final /* synthetic */ gw8 H;
    public int I;
    public List v;
    public String w;
    public String x;
    public za8 y;
    public Long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv8(gw8 gw8Var, la3 la3Var) {
        super(la3Var);
        this.H = gw8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.r(null, false, this);
    }
}
