package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class dya extends la3 {
    public wv0 A;
    public Object B;
    public Object C;
    public Object D;
    public Object E;
    public boolean F;
    public /* synthetic */ Object G;
    public final /* synthetic */ qza H;
    public int I;
    public wxa v;
    public Collection w;
    public Collection x;
    public LinkedHashMap y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dya(qza qzaVar, la3 la3Var) {
        super(la3Var);
        this.H = qzaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.g(null, null, this);
    }
}
