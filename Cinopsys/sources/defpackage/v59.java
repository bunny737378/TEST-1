package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class v59 extends la3 {
    public xzd A;
    public /* synthetic */ Object B;
    public final /* synthetic */ w59 C;
    public int D;
    public String v;
    public g79 w;
    public ArrayList x;
    public Integer y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v59(w59 w59Var, la3 la3Var) {
        super(la3Var);
        this.C = w59Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.m(null, null, this);
    }
}
