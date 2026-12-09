package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d2a extends la3 {
    public byte v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ e2a y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2a(e2a e2aVar, la3 la3Var) {
        super(la3Var);
        this.y = e2aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.b(0, this);
    }
}
