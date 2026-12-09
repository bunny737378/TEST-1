package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class alj extends la3 {
    public List A;
    public int B;
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ mlj E;
    public int F;
    public ArrayList v;
    public ArrayList w;
    public zkj x;
    public zkj y;
    public Set z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public alj(mlj mljVar, la3 la3Var) {
        super(la3Var);
        this.E = mljVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.a(null, this);
    }
}
