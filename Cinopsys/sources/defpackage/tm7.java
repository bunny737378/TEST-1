package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tm7 extends ybd implements ut5 {
    public final /* synthetic */ byte u = 2;
    public Object v;
    public byte w;
    public /* synthetic */ Object x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm7(iv ivVar, jt9 jt9Var, o0h o0hVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.v = ivVar;
        this.y = jt9Var;
        this.z = o0hVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.u;
        woi woiVar = woi.a;
        ujg ujgVar = (ujg) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((tm7) v(ja3Var, ujgVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.u;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                tm7 tm7Var = new tm7((u2b) obj2, ja3Var);
                tm7Var.x = obj;
                return tm7Var;
            case 1:
                tm7 tm7Var2 = new tm7((lbb) this.y, (we1) obj2, ja3Var);
                tm7Var2.x = obj;
                return tm7Var2;
            default:
                tm7 tm7Var3 = new tm7((iv) this.v, (jt9) this.y, (o0h) obj2, ja3Var);
                tm7Var3.x = obj;
                return tm7Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01e1 A[Catch: all -> 0x01fb, TryCatch #0 {all -> 0x01fb, blocks: (B:84:0x0198, B:95:0x01d6, B:97:0x01e1, B:92:0x01c5, B:99:0x01ed, B:100:0x01f0), top: B:107:0x0198 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01ed A[Catch: all -> 0x01fb, LOOP:2: B:96:0x01df->B:99:0x01ed, LOOP_END, TryCatch #0 {all -> 0x01fb, blocks: (B:84:0x0198, B:95:0x01d6, B:97:0x01e1, B:92:0x01c5, B:99:0x01ed, B:100:0x01f0), top: B:107:0x0198 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0155 -> B:69:0x0159). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x01d2 -> B:95:0x01d6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm7.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm7(u2b u2bVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = u2bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm7(lbb lbbVar, we1 we1Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = lbbVar;
        this.z = we1Var;
    }
}
