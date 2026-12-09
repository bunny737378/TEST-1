package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yjf extends la3 {
    public List A;
    public Object B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ jkf E;
    public int F;
    public List v;
    public List w;
    public ArrayList x;
    public Iterator y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yjf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.E = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.s(null, this);
    }
}
