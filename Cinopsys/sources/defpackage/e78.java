package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e78 extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ f78 C;
    public int D;
    public Context v;
    public l7k w;
    public List x;
    public l7k y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e78(f78 f78Var, la3 la3Var) {
        super(la3Var);
        this.C = f78Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.o(null, 0, this);
    }
}
