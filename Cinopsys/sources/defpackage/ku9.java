package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ku9 extends la3 {
    public final /* synthetic */ mv9 A;
    public int B;
    public mv9 v;
    public List w;
    public Iterator x;
    public n0a y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku9(mv9 mv9Var, la3 la3Var) {
        super(la3Var);
        this.A = mv9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return mv9.a(this.A, null, this);
    }
}
