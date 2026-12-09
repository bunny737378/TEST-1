package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qqi extends la3 {
    public int A;
    public List v;
    public nqi w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ uqi z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qqi(uqi uqiVar, la3 la3Var) {
        super(la3Var);
        this.z = uqiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.f(null, null, this);
    }
}
