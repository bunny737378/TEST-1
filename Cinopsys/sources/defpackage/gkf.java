package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class gkf extends la3 {
    public Object A;
    public Object B;
    public /* synthetic */ Object C;
    public final /* synthetic */ jkf D;
    public int E;
    public Map v;
    public LinkedHashMap w;
    public Iterator x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gkf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.D = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.B(null, null, this);
    }
}
