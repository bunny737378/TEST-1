package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class jy8 extends la3 {
    public ArrayList v;
    public Set w;
    public /* synthetic */ Object x;
    public final /* synthetic */ my8 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy8(my8 my8Var, la3 la3Var) {
        super(la3Var);
        this.y = my8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.e(null, this);
    }
}
