package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class sva extends la3 {
    public ArrayList A;
    public /* synthetic */ Object B;
    public final /* synthetic */ uva C;
    public int D;
    public ym9 v;
    public Map w;
    public vu9 x;
    public ArrayList y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sva(uva uvaVar, la3 la3Var) {
        super(la3Var);
        this.C = uvaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.i(null, null, null, this);
    }
}
