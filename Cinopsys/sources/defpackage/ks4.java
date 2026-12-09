package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ks4 extends la3 {
    public Iterator A;
    public List B;
    public /* synthetic */ Object C;
    public final /* synthetic */ s06 D;
    public int E;
    public bjd v;
    public pw7 w;
    public List x;
    public jjd y;
    public jjd z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks4(s06 s06Var, la3 la3Var) {
        super(la3Var);
        this.D = s06Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.X(null, null, this);
    }
}
