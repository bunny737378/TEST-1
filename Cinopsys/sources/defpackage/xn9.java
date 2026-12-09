package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class xn9 extends la3 {
    public final /* synthetic */ ap9 A;
    public int B;
    public vt5 v;
    public ArrayList w;
    public Iterator x;
    public ArrayList y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn9(ap9 ap9Var, la3 la3Var) {
        super(la3Var);
        this.A = ap9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.a(null, null, this);
    }
}
