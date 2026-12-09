package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class svc extends la3 {
    public ArrayList v;
    public ArrayList w;
    public /* synthetic */ Object x;
    public final /* synthetic */ lxc y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public svc(lxc lxcVar, la3 la3Var) {
        super(la3Var);
        this.y = lxcVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.j(this);
    }
}
