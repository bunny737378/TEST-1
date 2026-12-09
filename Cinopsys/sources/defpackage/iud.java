package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class iud extends la3 {
    public int A;
    public rud v;
    public ArrayList w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rud z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iud(rud rudVar, la3 la3Var) {
        super(la3Var);
        this.z = rudVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return rud.n(this.z, null, this);
    }
}
