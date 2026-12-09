package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yq4 extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ Object B;
    public Object C;
    public /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq4(br4 br4Var, kv6 kv6Var, Object obj, yra yraVar, pp6 pp6Var, hj9 hj9Var, ezc ezcVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = br4Var;
        this.z = kv6Var;
        this.A = obj;
        this.C = yraVar;
        this.B = pp6Var;
        this.D = hj9Var;
        this.E = ezcVar;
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
        }
        return ((yq4) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        Object obj3 = this.z;
        Object obj4 = this.E;
        switch (b) {
            case 0:
                return new yq4((br4) this.y, (o1d) this.C, (o1d) this.D, (kv6) obj3, this.A, (o1d) obj4, (pp6) obj2, ja3Var);
            case 1:
                return new yq4((br4) this.y, (kv6) obj3, this.A, (yra) this.C, (pp6) obj2, (hj9) this.D, (ezc) obj4, ja3Var);
            default:
                yq4 yq4Var = new yq4((List) obj4, (g4d) obj3, (l4d) obj2, ja3Var);
                yq4Var.D = obj;
                return yq4Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0099  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:22:0x00bb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00bb -> B:23:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq4.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq4(br4 br4Var, o1d o1dVar, o1d o1dVar2, kv6 kv6Var, Object obj, o1d o1dVar3, pp6 pp6Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = br4Var;
        this.C = o1dVar;
        this.D = o1dVar2;
        this.z = kv6Var;
        this.A = obj;
        this.E = o1dVar3;
        this.B = pp6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq4(List list, g4d g4dVar, l4d l4dVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.E = list;
        this.z = g4dVar;
        this.B = l4dVar;
    }
}
