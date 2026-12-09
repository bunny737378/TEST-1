package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class y5j extends la3 {
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public /* synthetic */ Object E;
    public final /* synthetic */ w6j F;
    public int G;
    public String v;
    public lv4 w;
    public String x;
    public List y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5j(w6j w6jVar, la3 la3Var) {
        super(la3Var);
        this.F = w6jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.G(null, 0, 0, false, this);
    }
}
