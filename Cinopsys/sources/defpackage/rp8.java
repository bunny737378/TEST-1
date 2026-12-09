package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class rp8 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ sp8 B;
    public int C;
    public ku8 v;
    public String w;
    public Set x;
    public tt8 y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp8(sp8 sp8Var, la3 la3Var) {
        super(la3Var);
        this.B = sp8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.h(null, null, false, this);
    }
}
