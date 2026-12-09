package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class b7i extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ f7i B;
    public int C;
    public String v;
    public Set w;
    public Set x;
    public Set y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7i(f7i f7iVar, la3 la3Var) {
        super(la3Var);
        this.B = f7iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.B(null, null, false, this);
    }
}
