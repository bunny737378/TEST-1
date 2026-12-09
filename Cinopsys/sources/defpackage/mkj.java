package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class mkj extends la3 {
    public final /* synthetic */ rkj A;
    public int B;
    public LinkedHashMap v;
    public ArrayList w;
    public Object x;
    public Iterator y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkj(rkj rkjVar, la3 la3Var) {
        super(la3Var);
        this.A = rkjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.d(null, this);
    }
}
