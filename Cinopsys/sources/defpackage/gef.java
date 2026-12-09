package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class gef extends la3 {
    public m1d A;
    public Iterator B;
    public /* synthetic */ Object C;
    public final /* synthetic */ qef D;
    public int E;
    public vtg v;
    public d7d w;
    public za8 x;
    public Long y;
    public HashSet z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gef(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.D = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.v(null, this);
    }
}
