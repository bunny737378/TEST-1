package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class hlj extends la3 {
    public ArrayList v;
    public /* synthetic */ Object w;
    public final /* synthetic */ mlj x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hlj(mlj mljVar, la3 la3Var) {
        super(la3Var);
        this.x = mljVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.i(null, this);
    }
}
