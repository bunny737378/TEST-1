package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class cec extends la3 {
    public final /* synthetic */ gdc A;
    public int B;
    public ucc v;
    public v4c w;
    public Map x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cec(gdc gdcVar, ja3 ja3Var) {
        super(ja3Var);
        this.A = gdcVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.a(null, this);
    }
}
