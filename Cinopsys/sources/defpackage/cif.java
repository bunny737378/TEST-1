package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class cif extends la3 {
    public int A;
    public de6 v;
    public wh9 w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ gjf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.z = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.a(null, null, null, null, null, this);
    }
}
