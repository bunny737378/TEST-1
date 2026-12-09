package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class z4j extends la3 {
    public int A;
    public String v;
    public List w;
    public Object x;
    public /* synthetic */ Object y;
    public final /* synthetic */ w6j z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4j(w6j w6jVar, la3 la3Var) {
        super(la3Var);
        this.z = w6jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.s(this, null, null, null);
    }
}
