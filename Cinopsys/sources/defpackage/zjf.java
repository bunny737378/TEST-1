package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zjf extends la3 {
    public final /* synthetic */ jkf A;
    public int B;
    public Iterator v;
    public ArrayList w;
    public Iterator x;
    public Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zjf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.A = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.t(null, this);
    }
}
