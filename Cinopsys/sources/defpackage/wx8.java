package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class wx8 extends la3 {
    public int A;
    public String v;
    public ArrayList w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ xx8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx8(xx8 xx8Var, la3 la3Var) {
        super(la3Var);
        this.z = xx8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.p(this, null, null);
    }
}
