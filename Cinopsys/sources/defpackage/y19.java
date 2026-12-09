package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class y19 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ e29 B;
    public int C;
    public vtg v;
    public ArrayList w;
    public Object x;
    public Iterator y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y19(e29 e29Var, la3 la3Var) {
        super(la3Var);
        this.B = e29Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.w(null, this);
    }
}
