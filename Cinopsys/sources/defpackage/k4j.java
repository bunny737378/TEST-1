package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k4j extends la3 {
    public ojg v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ w6j y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4j(w6j w6jVar, la3 la3Var) {
        super(la3Var);
        this.y = w6jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.d(null, null, this);
    }
}
