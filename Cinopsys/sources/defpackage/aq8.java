package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class aq8 extends la3 {
    public int A;
    public ArrayList v;
    public Iterator w;
    public ArrayList x;
    public /* synthetic */ Object y;
    public final /* synthetic */ eq8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq8(eq8 eq8Var, la3 la3Var) {
        super(la3Var);
        this.z = eq8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.b(this);
    }
}
