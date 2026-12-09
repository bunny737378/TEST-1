package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class bw8 extends la3 {
    public boolean v;
    public ArrayList w;
    public /* synthetic */ Object x;
    public final /* synthetic */ gw8 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw8(gw8 gw8Var, la3 la3Var) {
        super(la3Var);
        this.y = gw8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.u(false, this);
    }
}
