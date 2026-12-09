package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vv8 extends la3 {
    public boolean A;
    public int B;
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ gw8 E;
    public int F;
    public vtg v;
    public z48 w;
    public za8 x;
    public List y;
    public Long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv8(gw8 gw8Var, la3 la3Var) {
        super(la3Var);
        this.E = gw8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.o(null, false, this);
    }
}
