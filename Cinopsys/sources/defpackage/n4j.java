package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class n4j extends la3 {
    public final /* synthetic */ w6j A;
    public int B;
    public String v;
    public String w;
    public Integer x;
    public ArrayList y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4j(w6j w6jVar, la3 la3Var) {
        super(la3Var);
        this.A = w6jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.g(null, null, null, null, this);
    }
}
