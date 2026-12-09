package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class af9 extends la3 {
    public int A;
    public String v;
    public ArrayList w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ff9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af9(ff9 ff9Var, la3 la3Var) {
        super(la3Var);
        this.z = ff9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.h(null, 0, null, null, null, this);
    }
}
