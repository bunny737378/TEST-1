package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r8 extends la3 {
    public String A;
    public List B;
    public k3b[] C;
    public k3b[] D;
    public s6 E;
    public /* synthetic */ Object F;
    public final /* synthetic */ t8 G;
    public int H;
    public int v;
    public int w;
    public int x;
    public int y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(t8 t8Var, la3 la3Var) {
        super(la3Var);
        this.G = t8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.c(0, this, null);
    }
}
