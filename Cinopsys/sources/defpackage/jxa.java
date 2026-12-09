package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class jxa extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ float y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jxa(do7 do7Var, float f, List list, List list2, e4a e4aVar, e4a e4aVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = do7Var;
        this.y = f;
        this.A = list;
        this.B = list2;
        this.C = e4aVar;
        this.D = e4aVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((jxa) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.C;
        switch (b) {
            case 0:
                return new jxa((do7) this.z, this.y, (List) this.A, (List) this.B, (e4a) obj3, (e4a) obj2, ja3Var);
            default:
                float f = this.y;
                jxa jxaVar = new jxa(this.A, this.B, (o5e) obj3, (qgi) obj2, f, ja3Var);
                jxaVar.z = obj;
                return jxaVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        if (defpackage.e77.i(r5.u.getValue(), r6) != false) goto L14;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jxa.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jxa(Object obj, Object obj2, o5e o5eVar, qgi qgiVar, float f, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = obj;
        this.B = obj2;
        this.C = o5eVar;
        this.D = qgiVar;
        this.y = f;
    }
}
