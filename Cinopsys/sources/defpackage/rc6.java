package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rc6 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public Object B;
    public Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte w = 0;
    public List x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc6(String str, List list, int i, sc6 sc6Var, wh9 wh9Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = str;
        this.x = list;
        this.A = i;
        this.D = sc6Var;
        this.E = wh9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((rc6) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((rc6) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.E;
        Object obj3 = this.D;
        switch (b) {
            case 0:
                rc6 rc6Var = new rc6((String) this.C, this.x, this.A, (sc6) obj3, (wh9) obj2, ja3Var);
                rc6Var.z = obj;
                return rc6Var;
            default:
                rc6 rc6Var2 = new rc6((List) obj3, (obi) obj2, this.A, ja3Var);
                rc6Var2.z = obj;
                return rc6Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00db  */
    /* JADX WARN: Code duplicated, block: B:36:0x010e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0117  */
    /* JADX WARN: Code duplicated, block: B:42:0x0121  */
    /* JADX WARN: Code duplicated, block: B:46:0x015b A[Catch: all -> 0x016d, TryCatch #5 {all -> 0x016d, blocks: (B:44:0x0141, B:46:0x015b, B:47:0x0162), top: B:108:0x0141 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0179  */
    /* JADX WARN: Code duplicated, block: B:56:0x017e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0191  */
    /* JADX WARN: Code duplicated, block: B:61:0x019c  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b5 -> B:102:0x00b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc6.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc6(List list, obi obiVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.D = list;
        this.E = obiVar;
        this.A = i;
    }
}
