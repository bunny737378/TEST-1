package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class fma extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ nma B;
    public int C;
    public LinkedHashMap v;
    public Iterator w;
    public LinkedHashMap x;
    public Object y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fma(nma nmaVar, ja3 ja3Var) {
        super(ja3Var);
        this.B = nmaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.h(null, 0, this);
    }
}
