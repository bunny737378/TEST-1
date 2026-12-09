package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dg4 extends ybd implements ut5 {
    public final /* synthetic */ o1d A;
    public bmb u;
    public boolean v;
    public byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ j1d y;
    public final /* synthetic */ o1d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg4(j1d j1dVar, o1d o1dVar, o1d o1dVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = j1dVar;
        this.z = o1dVar;
        this.A = o1dVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((dg4) v((ja3) obj2, (ujg) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        dg4 dg4Var = new dg4(this.y, this.z, this.A, ja3Var);
        dg4Var.x = obj;
        return dg4Var;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0058 A[LOOP:2: B:15:0x004a->B:18:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x005c A[EDGE_INSN: B:67:0x005c->B:20:0x005c BREAK  A[LOOP:2: B:15:0x004a->B:18:0x0058], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x005b A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x009d -> B:35:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg4.x(java.lang.Object):java.lang.Object");
    }
}
