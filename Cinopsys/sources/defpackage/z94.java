package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z94 extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ ea8 B;
    public final /* synthetic */ ea4 C;
    public final /* synthetic */ tv1 D;
    public final /* synthetic */ byte w;
    public o1d x;
    public int y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z94(ea8 ea8Var, ea4 ea4Var, tv1 tv1Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = ea8Var;
        this.C = ea4Var;
        this.D = tv1Var;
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
        return ((z94) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                z94 z94Var = new z94(this.B, this.C, this.D, ja3Var, (byte) 0);
                z94Var.A = obj;
                return z94Var;
            default:
                z94 z94Var2 = new z94(this.B, this.C, this.D, ja3Var, (byte) 1);
                z94Var2.A = obj;
                return z94Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0388  */
    /* JADX WARN: Code duplicated, block: B:104:0x038b  */
    /* JADX WARN: Code duplicated, block: B:106:0x038e  */
    /* JADX WARN: Code duplicated, block: B:108:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:109:0x0435  */
    /* JADX WARN: Code duplicated, block: B:129:0x04d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:133:0x04e0 A[LOOP:9: B:131:0x04da->B:133:0x04e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:136:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:156:0x03e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x02cf A[Catch: all -> 0x02e7, TRY_ENTER, TryCatch #1 {all -> 0x02e7, blocks: (B:86:0x02e4, B:84:0x02cf), top: B:143:0x02e4 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:98:0x0354  */
    /* JADX WARN: Code duplicated, block: B:99:0x0355  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0055 -> B:16:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02e2 -> B:143:0x02e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r52) {
        /*
            Method dump skipped, instruction units count: 1310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z94.x(java.lang.Object):java.lang.Object");
    }
}
