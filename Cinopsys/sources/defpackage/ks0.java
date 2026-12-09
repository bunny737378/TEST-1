package defpackage;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ks0 extends la3 {
    public Context v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ms0 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks0(ms0 ms0Var, la3 la3Var) {
        super(la3Var);
        this.y = ms0Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.c(null, this);
    }
}
