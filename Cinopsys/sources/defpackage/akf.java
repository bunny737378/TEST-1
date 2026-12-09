package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class akf extends la3 {
    public int A;
    public Map v;
    public Iterator w;
    public String x;
    public /* synthetic */ Object y;
    public final /* synthetic */ jkf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.z = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.v(null, null, this);
    }
}
