package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pjf extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ jkf B;
    public int C;
    public List v;
    public List w;
    public List x;
    public Object y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pjf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.B = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.i(null, this);
    }
}
