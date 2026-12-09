package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class yn3 extends la3 {
    public int A;
    public ArrayList v;
    public o1d w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ xw2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn3(xw2 xw2Var, la3 la3Var) {
        super(la3Var);
        this.z = xw2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.y(null, null, this);
    }
}
