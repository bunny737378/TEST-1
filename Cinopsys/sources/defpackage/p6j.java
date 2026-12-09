package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class p6j extends la3 {
    public int A;
    public boolean B;
    public /* synthetic */ Object C;
    public final /* synthetic */ w6j D;
    public int E;
    public String v;
    public List w;
    public List x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6j(w6j w6jVar, la3 la3Var) {
        super(la3Var);
        this.D = w6jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.U(null, 0, false, this);
    }
}
