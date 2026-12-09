package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class v5i extends la3 {
    public int A;
    public ArrayList v;
    public Map w;
    public Set x;
    public /* synthetic */ Object y;
    public final /* synthetic */ f7i z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5i(f7i f7iVar, la3 la3Var) {
        super(la3Var);
        this.z = f7iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.b(null, null, this);
    }
}
