package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d9c extends ojg implements ut5 {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public Object G;
    public /* synthetic */ Object H;
    public final /* synthetic */ Object I;
    public final /* synthetic */ byte w = 0;
    public List x;
    public byte y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9c(e4a e4aVar, yj2 yj2Var, List list, qx3 qx3Var, do7 do7Var, do7 do7Var2, do7 do7Var3, do7 do7Var4, e4a e4aVar2, e4a e4aVar3, e4a e4aVar4, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = e4aVar;
        this.D = yj2Var;
        this.x = list;
        this.E = qx3Var;
        this.F = do7Var;
        this.G = do7Var2;
        this.H = do7Var3;
        this.I = do7Var4;
        this.A = e4aVar2;
        this.B = e4aVar3;
        this.C = e4aVar4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((d9c) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((d9c) v((ja3) obj2, (List) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.I;
        switch (b) {
            case 0:
                return new d9c((e4a) this.z, (yj2) this.D, this.x, (qx3) this.E, (do7) this.F, (do7) this.G, (do7) this.H, (do7) obj2, (e4a) this.A, (e4a) this.B, (e4a) this.C, ja3Var);
            default:
                d9c d9cVar = new d9c((yec) obj2, ja3Var);
                d9cVar.H = obj;
                return d9cVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009c  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007e -> B:46:0x0248). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0080 -> B:19:0x0096). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00c3 -> B:25:0x00cb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r142) {
        /*
            Method dump skipped, instruction units count: 818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d9c.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9c(yec yecVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.I = yecVar;
    }
}
