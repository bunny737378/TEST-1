package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class d7i extends la3 {
    public final /* synthetic */ f7i A;
    public int B;
    public Set v;
    public Set w;
    public ArrayList x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7i(f7i f7iVar, la3 la3Var) {
        super(la3Var);
        this.A = f7iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.C(null, false, this);
    }
}
