package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nx8 extends la3 {
    public int A;
    public LinkedHashMap v;
    public Iterator w;
    public List x;
    public /* synthetic */ Object y;
    public final /* synthetic */ xx8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx8(xx8 xx8Var, la3 la3Var) {
        super(la3Var);
        this.z = xx8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.g(null, this);
    }
}
