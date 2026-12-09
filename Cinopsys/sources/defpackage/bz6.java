package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bz6 extends la3 {
    public tp4 A;
    public tp4 B;
    public boolean C;
    public boolean D;
    public boolean E;
    public /* synthetic */ Object F;
    public final /* synthetic */ fz6 G;
    public int H;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz6(fz6 fz6Var, la3 la3Var) {
        super(la3Var);
        this.G = fz6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.c(false, false, null, false, false, this);
    }
}
