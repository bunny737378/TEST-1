package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f28 extends la3 {
    public int A;
    public List v;
    public List w;
    public Map x;
    public /* synthetic */ Object y;
    public final /* synthetic */ g38 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f28(g38 g38Var, la3 la3Var) {
        super(la3Var);
        this.z = g38Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.a(null, this);
    }
}
