package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ze9 extends la3 {
    public final /* synthetic */ ff9 A;
    public int B;
    public String v;
    public List w;
    public Iterator x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze9(ff9 ff9Var, la3 la3Var) {
        super(la3Var);
        this.A = ff9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.g(0, this, null, null, null);
    }
}
