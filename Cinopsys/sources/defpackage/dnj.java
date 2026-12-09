package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dnj extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ rnj B;
    public int C;
    public anj v;
    public List w;
    public List x;
    public stj y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnj(rnj rnjVar, la3 la3Var) {
        super(la3Var);
        this.B = rnjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.a(null, this);
    }
}
