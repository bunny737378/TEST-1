package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class s59 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ w59 B;
    public int C;
    public List v;
    public LinkedHashMap w;
    public m1d x;
    public Iterator y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s59(w59 w59Var, la3 la3Var) {
        super(la3Var);
        this.B = w59Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.h(null, this);
    }
}
