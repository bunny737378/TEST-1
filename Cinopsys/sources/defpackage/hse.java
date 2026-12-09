package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class hse extends la3 {
    public final /* synthetic */ ate A;
    public int B;
    public ate v;
    public ArrayList w;
    public Iterator x;
    public cze y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hse(ate ateVar, la3 la3Var) {
        super(la3Var);
        this.A = ateVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return ate.b(this.A, null, this);
    }
}
