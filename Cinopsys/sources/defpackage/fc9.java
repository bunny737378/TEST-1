package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class fc9 extends la3 {
    public int A;
    public long B;
    public /* synthetic */ Object C;
    public final /* synthetic */ cd9 D;
    public int E;
    public List v;
    public Map w;
    public LinkedHashMap x;
    public List y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc9(cd9 cd9Var, la3 la3Var) {
        super(la3Var);
        this.D = cd9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.g(null, null, this);
    }
}
