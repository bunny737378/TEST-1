package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ach extends ojg implements ut5 {
    public List A;
    public Object B;
    public Object C;
    public Object D;
    public long E;
    public byte F;
    public final /* synthetic */ bch G;
    public final /* synthetic */ ech H;
    public final /* synthetic */ Set I;
    public t4a w;
    public bch x;
    public ech y;
    public Set z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ach(bch bchVar, ech echVar, Set set, ja3 ja3Var) {
        super(2, ja3Var);
        this.G = bchVar;
        this.H = echVar;
        this.I = set;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ach) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new ach(this.G, this.H, this.I, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x01a2 A[Catch: all -> 0x025b, TRY_LEAVE, TryCatch #1 {all -> 0x025b, blocks: (B:7:0x0026, B:56:0x019c, B:58:0x01a2, B:65:0x01df, B:13:0x0067, B:42:0x013e, B:44:0x0148, B:46:0x0150, B:47:0x015b, B:49:0x0161, B:51:0x016c, B:52:0x0170, B:54:0x0182, B:55:0x0190, B:16:0x0078, B:33:0x0105, B:35:0x010f, B:38:0x0117, B:40:0x011f, B:30:0x00e1), top: B:97:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d7 A[Catch: all -> 0x0253, TRY_LEAVE, TryCatch #0 {all -> 0x0253, blocks: (B:69:0x020c, B:71:0x0215, B:73:0x021f, B:76:0x0227, B:78:0x0231, B:81:0x023f, B:82:0x0241, B:84:0x0249, B:10:0x0051, B:61:0x01cf, B:63:0x01d7), top: B:95:0x0051 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01c9 -> B:61:0x01cf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ach.x(java.lang.Object):java.lang.Object");
    }
}
