package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sw4 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 1;
    public byte x;
    public final /* synthetic */ boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw4(uw4 uw4Var, boolean z, Integer num, String str, String str2, List list, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = uw4Var;
        this.y = z;
        this.A = num;
        this.B = str;
        this.C = str2;
        this.D = list;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((sw4) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.C;
        Object obj4 = this.B;
        Object obj5 = this.A;
        switch (b) {
            case 0:
                return new sw4((uw4) this.z, this.y, (Integer) obj5, (String) obj4, (String) obj3, (List) obj2, ja3Var);
            case 1:
                sw4 sw4Var = new sw4((c4b) obj5, (qx3) obj4, (yz) obj3, this.y, (hc3) obj2, ja3Var);
                sw4Var.z = obj;
                return sw4Var;
            case 2:
                return new sw4((yec) this.z, (cbb) obj5, (String) obj4, (qk8) obj3, (sv2) obj2, this.y, ja3Var);
            default:
                return new sw4((xuf) this.z, (s8h) obj5, this.y, (e4a) obj4, (e4a) obj3, (e4a) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0285  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c8  */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x027e, code lost:
    
        if (r0 == r6) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0150, code lost:
    
        if (r1.f.k(r8.a, r8.b, r8.c, r0, (java.lang.String) r25, r5.y, r7, (1024 & 128) != 0 ? null : null, r9, (1024 & 512) != 0 ? null : null, null, (1024 & 2048) != 0 ? null : null, (1024 & 4096) != 0 ? null : null, r31) == r15) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019e, code lost:
    
        if (r0.f(r5, r4) != r6) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01f6, code lost:
    
        if (defpackage.yz.a((defpackage.yz) r9, r3, r2, null, null, r5, 12) == r6) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x026d, code lost:
    
        if (r0 != r6) goto L98;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r32) {
        /*
            Method dump skipped, instruction units count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw4.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw4(c4b c4bVar, qx3 qx3Var, yz yzVar, boolean z, hc3 hc3Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = c4bVar;
        this.B = qx3Var;
        this.C = yzVar;
        this.y = z;
        this.D = hc3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw4(yec yecVar, cbb cbbVar, String str, qk8 qk8Var, sv2 sv2Var, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = yecVar;
        this.A = cbbVar;
        this.B = str;
        this.C = qk8Var;
        this.D = sv2Var;
        this.y = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw4(xuf xufVar, s8h s8hVar, boolean z, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = xufVar;
        this.A = s8hVar;
        this.y = z;
        this.B = e4aVar;
        this.C = e4aVar2;
        this.D = e4aVar3;
    }
}
