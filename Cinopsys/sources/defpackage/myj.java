package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class myj extends la3 {
    public int A;
    public String v;
    public Set w;
    public ArrayList x;
    public /* synthetic */ Object y;
    public final /* synthetic */ qyj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public myj(qyj qyjVar, la3 la3Var) {
        super(la3Var);
        this.z = qyjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.a(null, null, this);
    }
}
