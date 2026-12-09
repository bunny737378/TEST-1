package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wq7 extends ojg implements gt5 {
    public final /* synthetic */ cr7 A;
    public List B;
    public final /* synthetic */ List C;
    public final /* synthetic */ byte w;
    public cr7 x;
    public Iterator y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wq7(cr7 cr7Var, List list, List list2, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.A = cr7Var;
        this.B = list;
        this.C = list2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((wq7) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        List list = this.C;
        cr7 cr7Var = this.A;
        switch (b) {
            case 0:
                return new wq7(this.A, this.B, this.C, ja3Var, (byte) 0);
            case 1:
                return new wq7(this.A, this.B, this.C, ja3Var, (byte) 1);
            case 2:
                return new wq7(cr7Var, list, ja3Var, (byte) 2);
            default:
                return new wq7(cr7Var, list, ja3Var, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:125:0x0303  */
    /* JADX WARN: Code duplicated, block: B:126:0x0304 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00cd -> B:24:0x0080). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x019d -> B:56:0x0133). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq7.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wq7(cr7 cr7Var, List list, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.A = cr7Var;
        this.C = list;
    }
}
