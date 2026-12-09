package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nkj extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ rkj C;
    public int D;
    public List v;
    public Iterator w;
    public String x;
    public List y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nkj(rkj rkjVar, la3 la3Var) {
        super(la3Var);
        this.C = rkjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.e(null, this);
    }
}
