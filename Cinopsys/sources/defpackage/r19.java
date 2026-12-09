package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r19 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ e29 B;
    public int C;
    public List v;
    public ArrayList w;
    public ArrayList x;
    public Iterator y;
    public u09 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r19(e29 e29Var, la3 la3Var) {
        super(la3Var);
        this.B = e29Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.o(null, this);
    }
}
