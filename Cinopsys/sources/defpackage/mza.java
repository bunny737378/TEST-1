package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class mza extends la3 {
    public String A;
    public Object B;
    public ArrayList C;
    public /* synthetic */ Object D;
    public final /* synthetic */ qza E;
    public int F;
    public wxa v;
    public v2 w;
    public ArrayList x;
    public Iterator y;
    public wv0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mza(qza qzaVar, la3 la3Var) {
        super(la3Var);
        this.E = qzaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.t(null, null, null, this);
    }
}
