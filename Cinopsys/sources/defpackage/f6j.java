package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f6j extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ w6j B;
    public int C;
    public String v;
    public n0a w;
    public List x;
    public Iterator y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6j(w6j w6jVar, la3 la3Var) {
        super(la3Var);
        this.B = w6jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.J(this, null, false);
    }
}
