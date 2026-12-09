package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class llj extends la3 {
    public final /* synthetic */ mlj A;
    public int B;
    public ArrayList v;
    public Map w;
    public Object x;
    public Iterator y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llj(mlj mljVar, la3 la3Var) {
        super(la3Var);
        this.A = mljVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.l(null, this);
    }
}
