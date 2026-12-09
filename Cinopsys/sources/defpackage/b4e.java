package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b4e extends la3 {
    public wv0 v;
    public Set w;
    public /* synthetic */ Object x;
    public final /* synthetic */ j4e y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4e(j4e j4eVar, la3 la3Var) {
        super(la3Var);
        this.y = j4eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(null, this);
    }
}
