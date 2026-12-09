package defpackage;

import com.cinopsys.movieshows.data.worker.DriveBackupWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class k62 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k62(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                long j = ((rma) obj).a;
                return new k62((s3h) this.y, (ja3) obj2, (byte) 1).x(woiVar);
            case 2:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3.q;
            case 7:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((k62) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                return new k62((m62) obj2, ja3Var, (byte) 0);
            case 1:
                return new k62((s3h) obj2, ja3Var, (byte) 1);
            case 2:
                return new k62((DriveBackupWorker) obj2, ja3Var, (byte) 2);
            case 3:
                return new k62((x75) obj2, ja3Var, (byte) 3);
            case 4:
                return new k62((os5) obj2, ja3Var, (byte) 4);
            case 5:
                return new k62((d28) obj2, ja3Var, (byte) 5);
            case 6:
                return new k62((gh8) obj2, ja3Var, (byte) 6);
            case 7:
                return new k62((ui9) obj2, ja3Var, (byte) 7);
            case 8:
                return new k62((rja) obj2, ja3Var, (byte) 8);
            case 9:
                return new k62((fua) obj2, ja3Var, (byte) 9);
            case 10:
                return new k62((thc) obj2, ja3Var, (byte) 10);
            case 11:
                return new k62((hdd) obj2, ja3Var, (byte) 11);
            case 12:
                return new k62((xld) obj2, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new k62((kie) obj2, ja3Var, (byte) 13);
            case 14:
                return new k62((bze) obj2, ja3Var, (byte) 14);
            case 15:
                return new k62((vjg) obj2, ja3Var, (byte) 15);
            default:
                return new k62((dek) obj2, ja3Var, (byte) 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:304:0x088e  */
    /* JADX WARN: Code duplicated, block: B:426:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x0696 -> B:213:0x0688). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:220:0x06a5 -> B:222:0x06a8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:237:0x06eb -> B:232:0x06ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:310:0x08ab -> B:300:0x0876). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:309:0x08a3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r138) {
        /*
            Method dump skipped, instruction units count: 2370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k62.x(java.lang.Object):java.lang.Object");
    }
}
