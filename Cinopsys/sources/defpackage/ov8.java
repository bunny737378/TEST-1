package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ov8 extends la3 {
    public int A;
    public boolean B;
    public /* synthetic */ Object C;
    public final /* synthetic */ gw8 D;
    public int E;
    public List v;
    public rmg w;
    public List x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov8(gw8 gw8Var, la3 la3Var) {
        super(la3Var);
        this.D = gw8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.g(this);
    }
}
