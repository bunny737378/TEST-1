package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o8g extends la3 {
    public int A;
    public int v;
    public ea8 w;
    public List x;
    public /* synthetic */ Object y;
    public final /* synthetic */ p8g z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8g(p8g p8gVar, la3 la3Var) {
        super(la3Var);
        this.z = p8gVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.b(0, null, this);
    }
}
