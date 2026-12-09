package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class tq7 extends la3 {
    public final /* synthetic */ cr7 A;
    public int B;
    public LinkedHashMap v;
    public Iterator w;
    public LinkedHashMap x;
    public Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq7(cr7 cr7Var, la3 la3Var) {
        super(la3Var);
        this.A = cr7Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.b(this);
    }
}
