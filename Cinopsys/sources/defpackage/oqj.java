package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class oqj extends la3 {
    public int A;
    public int B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ xqj E;
    public int F;
    public String v;
    public List w;
    public boolean x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqj(xqj xqjVar, la3 la3Var) {
        super(la3Var);
        this.E = xqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.i(this, null, false);
    }
}
