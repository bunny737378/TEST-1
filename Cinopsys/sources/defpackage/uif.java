package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class uif extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ gjf B;
    public int C;
    public de6 v;
    public wh9 w;
    public Set x;
    public List y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.B = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.r(null, null, null, this);
    }
}
