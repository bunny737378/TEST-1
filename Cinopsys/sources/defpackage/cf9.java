package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cf9 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ ff9 B;
    public int C;
    public String v;
    public List w;
    public Iterator x;
    public p8i y;
    public Integer z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf9(ff9 ff9Var, la3 la3Var) {
        super(la3Var);
        this.B = ff9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.j(null, null, null, null, null, this);
    }
}
