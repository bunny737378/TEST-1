package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class af5 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ bf5 B;
    public int C;
    public LinkedHashMap v;
    public Iterator w;
    public lbe x;
    public LinkedHashMap y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af5(bf5 bf5Var, ja3 ja3Var) {
        super(ja3Var);
        this.B = bf5Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.b(this);
    }
}
