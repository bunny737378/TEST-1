package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ji5 extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public Object x;
    public byte y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji5(oqe oqeVar, rg5 rg5Var, n5g n5gVar, Object obj, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = oqeVar;
        this.A = rg5Var;
        this.B = n5gVar;
        this.x = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ji5) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((ji5) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                ((ji5) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 3:
                return ((ji5) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((ji5) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((ji5) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                ((ji5) v((ja3) obj2, (sg5) obj)).x(woiVar);
                return jc3Var;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                return new ji5((oqe) this.z, (rg5) this.A, (n5g) obj2, this.x, ja3Var);
            case 1:
                ji5 ji5Var = new ji5((rk6) obj2, ja3Var);
                ji5Var.A = obj;
                return ji5Var;
            case 2:
                ji5 ji5Var2 = new ji5((e4a) this.A, (o07) obj2, ja3Var);
                ji5Var2.x = obj;
                return ji5Var2;
            case 3:
                ji5 ji5Var3 = new ji5(this.z, this.A, obj2, ja3Var, (byte) 3);
                ji5Var3.x = obj;
                return ji5Var3;
            case 4:
                return new ji5((t4a) obj2, (gt5) this.x, ja3Var, (byte) 4);
            case 5:
                return new ji5((v4a) obj2, (ut5) this.x, ja3Var, (byte) 5);
            default:
                ji5 ji5Var4 = new ji5(this.z, this.A, obj2, ja3Var, (byte) 6);
                ji5Var4.x = obj;
                return ji5Var4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v47, types: [gt5] */
    /* JADX WARN: Type inference failed for: r0v59, types: [ut5] */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:124:0x02ea -> B:125:0x02ec). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x02ef -> B:116:0x0293). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r81) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji5.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji5(e4a e4aVar, o07 o07Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.A = e4aVar;
        this.B = o07Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji5(t4a t4aVar, qt5 qt5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = t4aVar;
        this.x = qt5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji5(rk6 rk6Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.B = rk6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji5(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.B = obj3;
    }
}
