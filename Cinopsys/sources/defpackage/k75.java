package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class k75 extends la3 {
    public List v;
    public Map w;
    public /* synthetic */ Object x;
    public final /* synthetic */ x75 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k75(x75 x75Var, la3 la3Var) {
        super(la3Var);
        this.y = x75Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.f(null, null, this);
    }
}
